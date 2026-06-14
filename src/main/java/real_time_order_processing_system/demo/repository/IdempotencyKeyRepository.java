package real_time_order_processing_system.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import real_time_order_processing_system.demo.entity.IdempotencyKey;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface IdempotencyKeyRepository extends JpaRepository<IdempotencyKey, UUID> {
    Optional<IdempotencyKey> findByIdempotencyKey(String idempotencyKey);
}
