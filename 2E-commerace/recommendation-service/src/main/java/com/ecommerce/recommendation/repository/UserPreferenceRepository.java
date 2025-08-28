package com.ecommerce.recommendation.repository;

import com.ecommerce.recommendation.entity.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {

    List<UserPreference> findByUserId(String userId);
    
    List<UserPreference> findByUserIdAndCategory(String userId, String category);
    
    @Query("SELECT up FROM UserPreference up WHERE up.userId = :userId ORDER BY up.searchCount DESC, up.wishlistCount DESC")
    List<UserPreference> findTopPreferencesByUserId(@Param("userId") String userId);
    
    @Query("SELECT up.category, SUM(up.searchCount + up.wishlistCount) as total FROM UserPreference up " +
           "WHERE up.userId = :userId GROUP BY up.category ORDER BY total DESC")
    List<Object[]> findTopCategoriesByUserId(@Param("userId") String userId);
}
