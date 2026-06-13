package com.yufiz.service;

import com.yufiz.entity.Product;
import com.yufiz.entity.Shop;
import com.yufiz.repository.ProductRepository;
import com.yufiz.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ShopRepository shopRepository;

    public Map<String, Object> calculateAndParseLink(String url) {
        Map<String, Object> result = new HashMap<>();
        double tyGia = 3500.0; // Tỷ giá cố định của Yufiz giai đoạn MVP

        // 1. Kiểm tra xem sản phẩm này đã từng được cào và lưu trong DB chưa (Tối ưu hiệu năng)
        Optional<Product> cachedProduct = productRepository.findBySourceUrl(url);

        Product product;
        if (cachedProduct.isPresent()) {
            product = cachedProduct.get();
            result.put("cacheStatus", "HIT (Lấy từ Database)");
        } else {
            // 2. Nếu chưa có, giả lập cơ chế Crawler (Sau này ông kết hợp Playwright ở đây)
            result.put("cacheStatus", "MISS (Cào dữ liệu mới)");

            // Tạo shop giả lập
            Shop mockShop = new Shop();
            mockShop.setSourcePlatform("xianyu");
            mockShop.setSourceShopId("shop_9999");
            mockShop.setShopName("Shop Điện Tử Cũ Bắc Kinh");
            mockShop.setTrustLevel("L6"); // Uy tín cao chuẩn Proposal
            mockShop.setIsThirdPartyInspected(true);
            shopRepository.save(mockShop);

            // Tạo sản phẩm giả lập cào được
            product = new Product();
            product.setSourcePlatform("xianyu");
            product.setSourceProductId("prod_12345");
            product.setSourceUrl(url);
            product.setShop(mockShop);
            product.setTitleOriginal("Redmi K80 Pro 99% 12GB/256GB");
            product.setTitleTranslated("[Dịch] Điện thoại Redmi K80 Pro Cũ 99%");
            product.setPriceCny(2500.0); // 2500 Tệ
            productRepository.save(product);
        }

        // 3. Áp dụng công thức tính toán tài chính chuẩn theo Proposal Yufiz
        double priceVnd = product.getPriceCny() * tyGia;

        // Phí dịch vụ mua hộ 3%, tối thiểu 100k VND nếu đơn hàng nhỏ
        double serviceFee = (product.getPriceCny() < 1000) ? 100000.0 : (priceVnd * 0.03);

        // Tính toán số tiền cọc đợt 1 (70% giá trị máy + phí dịch vụ)
        double totalInitial = priceVnd + serviceFee;
        double deposit70 = totalInitial * 0.7;
        double remaining30 = totalInitial * 0.3;

        // 4. Đóng gói dữ liệu trả về cho Frontend hiển thị
        result.put("title", product.getTitleTranslated());
        result.put("priceCny", product.getPriceCny());
        result.put("priceVnd", priceVnd);
        result.put("shopName", product.getShop().getShopName());
        result.put("trustLevel", product.getShop().getTrustLevel());
        result.put("isInspected", product.getShop().getIsThirdPartyInspected());
        result.put("serviceFeeVnd", serviceFee);
        result.put("depositAmount70", deposit70);
        result.put("remainingAmount30", remaining30);

        return result;
    }
}