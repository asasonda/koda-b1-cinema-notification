package com.kodaticketing.koda_ticket.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kodaticketing.koda_ticket.models.ShowtimeSeat;
import com.kodaticketing.koda_ticket.models.ShowtimeSeatStatus;

public interface ShowtimeSeatRepository extends JpaRepository<ShowtimeSeat, Long> {
    @Modifying
    @Query("""
        update ShowtimeSeat ss
        set ss.status = :newStatus
        where ss.id = :seatId
        and ss.showtime.id = :showtimeId
        and ss.status = :currentStatus
        """)
    int updateStatusIfAvailable(
        @Param("seatId") Long seatId,
        @Param("showtimeId") Long showtimeId,
        @Param("currentStatus") ShowtimeSeatStatus currentStatus,
        @Param("newStatus") ShowtimeSeatStatus newStatus
    );
}
