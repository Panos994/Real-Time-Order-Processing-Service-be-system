package real_time_order_processing_system.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import real_time_order_processing_system.demo.entity.Order;
import real_time_order_processing_system.demo.entity.OrderStatus;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByUser_Id(UUID userId);
    List<Order> findByStatus(OrderStatus status);


}
