package pl.wsb.foodloop.reservation.application;

import org.springframework.stereotype.Service;
import pl.wsb.foodloop.reservation.repository.ReservationRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservations;

    public ReservationService(ReservationRepository reservations) {
        this.reservations = reservations;
    }
}