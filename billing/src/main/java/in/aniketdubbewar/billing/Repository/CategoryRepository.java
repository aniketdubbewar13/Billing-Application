package in.aniketdubbewar.billing.Repository;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import in.aniketdubbewar.billing.entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    Optional<CategoryEntity> findByCategoryId(String categoryId);
}