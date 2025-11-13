 package in.aniketdubbewar.billing.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.aniketdubbewar.billing.entity.OrderItemEntity;

public interface OrderItemEntityRepository extends JpaRepository<OrderItemEntity, Long> {
	
	
}
