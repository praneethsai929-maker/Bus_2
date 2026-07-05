package com.project.bus_2.services;

import com.project.bus_2.models.ReservationApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
public class SeatLockService {

    private static final Duration LOCK_TTL = Duration.ofMinutes(5);
    private static final String KEY_PREFIX = "seat:lock:";

    @Autowired
    private StringRedisTemplate redisTemplate;

    private String key(Long scheduleId, String departureDate, int seatNumber) {
        return KEY_PREFIX + scheduleId + ":" + departureDate + ":" + seatNumber;
    }

    /** Locks every seat in the list; rolls back any partial locks if one seat in the batch fails. */
    public void lockSeats(Long scheduleId, String departureDate, List<Integer> seatNumbers, String email) {
        List<Integer> locked = new ArrayList<>();
        try {
            for (int seat : seatNumbers) {
                String redisKey = key(scheduleId, departureDate, seat);
                String owner = redisTemplate.opsForValue().get(redisKey);
                if (owner != null && !owner.equals(email)) {
                    throw new ReservationApiException(HttpStatus.CONFLICT,
                            "Seat " + seat + " is temporarily held by another user.");
                }
                redisTemplate.opsForValue().set(redisKey, email, LOCK_TTL);
                locked.add(seat);
            }
        } catch (ReservationApiException e) {
            locked.forEach(s -> releaseLock(scheduleId, departureDate, s, email));
            throw e;
        }
    }

    public void releaseLock(Long scheduleId, String departureDate, int seatNumber, String email) {
        String redisKey = key(scheduleId, departureDate, seatNumber);
        String owner = redisTemplate.opsForValue().get(redisKey);
        if (email.equals(owner)) redisTemplate.delete(redisKey);
    }

    public void assertLocksHeld(Long scheduleId, String departureDate, List<Integer> seatNumbers, String email) {
        for (int seat : seatNumbers) {
            String owner = redisTemplate.opsForValue().get(key(scheduleId, departureDate, seat));
            if (!email.equals(owner)) {
                throw new ReservationApiException(HttpStatus.BAD_REQUEST,
                        "You must lock seat " + seat + " before booking. Call POST /api/reservation/lock first.");
            }
        }
    }
}