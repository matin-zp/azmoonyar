package org.firstspringtest.service;

import org.firstspringtest.domain.Room;
import org.firstspringtest.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // -----------------------------
    // مدیریت اتاق‌ها
    // -----------------------------
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    public Optional<Room> getRoomByName(String name) {
        return roomRepository.findByName(name);
    }

    // -----------------------------
    // رزرو و بررسی ظرفیت
    // -----------------------------
    public boolean isRoomAvailable(Room room /*, LocalDateTime start, LocalDateTime end*/) {
        // اینجا می‌تونیم بعداً با ExamService بررسی کنیم
        return true; // موقت
    }

    public Room suggestRoomForCapacity(int requiredCapacity) {
        return roomRepository.findAll().stream()
                .filter(r -> r.getCapacity() >= requiredCapacity)
                .findFirst()
                .orElse(null);
    }
}
