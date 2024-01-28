package pl.umk.mkasprowicz.michallesniak.bookbyteserver.service;

import org.springframework.security.oauth2.jwt.Jwt;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Copy;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.Reservation;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.domain.User;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.CopyRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.ReservationRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.repository.UserRepository;
import pl.umk.mkasprowicz.michallesniak.bookbyteserver.util.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final CopyRepository copyRepository;
    private final CopyService copyService;

    public ReservationService(final ReservationRepository reservationRepository,
                              final UserRepository userRepository, final CopyRepository copyRepository, CopyService copyService) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.copyRepository = copyRepository;
        this.copyService = copyService;
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll(Sort.by("id"));
    }

    public Reservation get(final Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(NotFoundException::new);
    }

    public List<Reservation> getReservationsByCopy(final Long id) {
        Copy copy = copyRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        return reservationRepository.findByCopy(copy, Sort.by(Sort.Direction.ASC, "createdAt"));
    }

    public List<Reservation> getReservationsByUser(final Jwt principal) {
        User user = userRepository.findById(principal.getClaims().get("sub").toString())
                .orElseThrow(NotFoundException::new);
        return reservationRepository.findByUser(user, Sort.by(Sort.Direction.ASC, "createdAt"));
    }

    public Long create(final Reservation reservation, Jwt principal) {
        reservation.setCreatedAt(LocalDateTime.now());
        User user = userRepository.findById(principal.getClaims().get("sub").toString())
                .orElseThrow(NotFoundException::new);
        reservation.setUser(user);
        copyService.changeAccessible(reservation.getCopy().getId(), false);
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
