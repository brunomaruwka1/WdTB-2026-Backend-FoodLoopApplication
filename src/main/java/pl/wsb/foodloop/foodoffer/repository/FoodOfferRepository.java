package pl.wsb.foodloop.foodoffer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;

import java.util.List;

public interface FoodOfferRepository extends JpaRepository<FoodOffer, Long> {

    List<FoodOffer> findByBakery_CityOrderByPickupDeadlineAsc(String city);

}