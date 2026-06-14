package real_time_order_processing_system.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import real_time_order_processing_system.demo.entity.OrderItem;

import java.util.List;
import java.util.UUID;
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {
    List<OrderItem> findByOrder_Id(UUID orderId);
    List<OrderItem> findByProduct_Id(UUID productId);


}
