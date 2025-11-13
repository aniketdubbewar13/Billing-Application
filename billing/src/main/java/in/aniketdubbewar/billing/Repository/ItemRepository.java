package in.aniketdubbewar.billing.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.aniketdubbewar.billing.entity.ItemEntity;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {
	
   Optional<ItemEntity>	findByItemId(String id);
   
   Integer countByCategoryId(Long id);

}
