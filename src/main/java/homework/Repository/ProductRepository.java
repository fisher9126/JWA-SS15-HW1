package homework.Repository;

import homework.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Tìm kiếm sản phẩm theo danh mục và giá
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}
//Trong phương thức truy vấn hiện tại, có hai điểm chưa phù hợp với yêu cầu nghiệp vụ đã đề ra.
//
//Thứ nhất, điều kiện so sánh giá đang sử dụng LessThan, tức là chỉ lấy các sản phẩm có giá nhỏ hơn mức giá tối đa mà người dùng nhập vào. Tuy nhiên, theo yêu cầu hệ thống, cần lấy cả những sản phẩm có giá bằng mức giá đó. Điều này dẫn đến việc các sản phẩm có giá đúng bằng giá người dùng nhập sẽ không được hiển thị. Ví dụ, nếu người dùng lọc “Điện thoại” với mức giá 10.000.000 VNĐ, thì một sản phẩm có giá đúng 10.000.000 VNĐ sẽ bị loại khỏi kết quả, mặc dù đáng lẽ phải được hiển thị.
//
//Thứ hai, phương thức truy vấn chưa kiểm tra điều kiện về số lượng tồn kho. Theo nghiệp vụ, chỉ những sản phẩm còn hàng (tức là stockQuantity > 0) mới được phép hiển thị. Tuy nhiên, do thiếu điều kiện này, hệ thống vẫn trả về cả những sản phẩm đã hết hàng. Điều này gây ra trải nghiệm không tốt cho người dùng khi họ thấy sản phẩm nhưng không thể mua.
//
//Tóm lại, method hiện tại vừa bỏ sót các sản phẩm có giá đúng bằng mức tối đa, vừa hiển thị cả sản phẩm hết hàng, dẫn đến kết quả không đúng với yêu cầu nghiệp vụ.