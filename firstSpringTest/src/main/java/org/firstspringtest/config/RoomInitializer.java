package org.firstspringtest.config;

import org.firstspringtest.domain.Room;
import org.firstspringtest.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoomInitializer {

    @Bean
    CommandLineRunner initRooms(RoomRepository roomRepository) {
        return args -> {
            if (roomRepository.count() == 0) {
                roomRepository.save(new Room("Room A", 40));
                roomRepository.save(new Room("Room B", 30));
                roomRepository.save(new Room("Room C", 20));
                System.out.println("✅ Default rooms initialized");
            }
        };
    }
}
