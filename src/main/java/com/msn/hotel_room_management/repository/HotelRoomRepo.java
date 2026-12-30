package com.msn.hotel_room_management.repository;

import com.msn.hotel_room_management.entity.HotelRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRoomRepo extends JpaRepository<HotelRoomEntity,Long> {
}
