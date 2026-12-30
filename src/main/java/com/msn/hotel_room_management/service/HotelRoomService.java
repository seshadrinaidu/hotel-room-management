package com.msn.hotel_room_management.service;

import com.msn.hotel_room_management.entity.HotelRoomEntity;
import java.util.List;
public interface HotelRoomService {
    HotelRoomEntity addRoom(HotelRoomEntity roomEntity);
    List<HotelRoomEntity> getAllRooms();
    HotelRoomEntity getRoomById(Long id);
    HotelRoomEntity updateRoomById(HotelRoomEntity roomEntity, Long id);
    void deleteRoomById(Long id);
}
