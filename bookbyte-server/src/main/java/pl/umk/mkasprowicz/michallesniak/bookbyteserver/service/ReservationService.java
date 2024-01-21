package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.ReservationRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final CopyRepository copyRepository;

    public ReservationService(final ReservationRepository reservationRepository,
            final UserRepository userRepository, final CopyRepository copyRepository) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.copyRepository = copyRepository;
    }

    public List<Reservation> findAll() {
        final List<Reservation> reservations = reservationRepository.findAll(Sort.by("id"));
        return reservations.stream()
                .toList();
    }

    public Reservation get(final Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final Reservation reservation) {
        //copyRepository.findById(reservation.getCopy().getId()).ifPresent(reservation::setCopy);
        //userRepository.findById(reservation.getUser().getId()).ifPresent(reservation::setUser);
        return reservationRepository.save(reservation).getId();
    }

    public void update(final Long id, final Reservation reservation) {
        final Reservation reservation1 = reservationRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        reservationRepository.save(reservation);
    }

    public void delete(final Long id) {
        reservationRepository.deleteById(id);
    }
}
