package com.msn.hotel_room_management.service;

import com.msn.hotel_room_management.entity.HotelRoomEntity;
import com.msn.hotel_room_management.repository.HotelRoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class HotelRoomServiceImpl implements HotelRoomService{
    @Autowired
    HotelRoomRepo hotelRoomRepo;
    @Override
    public HotelRoomEntity addRoom(HotelRoomEntity roomEntity) {
        return hotelRoomRepo.save(roomEntity);
    }

    @Override
    public List<HotelRoomEntity> getAllRooms() {
        return hotelRoomRepo.findAll();
    }

    @Override
    public HotelRoomEntity getRoomById(Long id) {
        return hotelRoomRepo.findById(id).get();
    }

    @Override
    public HotelRoomEntity updateRoomById(HotelRoomEntity roomEntity, Long id) {
        HotelRoomEntity hotelRoomEntity=getRoomById(id);
        hotelRoomEntity.setRoomNumber(roomEntity.getRoomNumber());
        hotelRoomEntity.setRoomType(roomEntity.getRoomType());
        hotelRoomEntity.setPricePerNight(roomEntity.getPricePerNight());
        hotelRoomEntity.setCapacity(roomEntity.getCapacity());
        hotelRoomEntity.setFloorNumber(roomEntity.getFloorNumber());
        hotelRoomEntity.setAvailabilityStatus(roomEntity.getAvailabilityStatus());
        hotelRoomEntity.setDescription(roomEntity.getDescription());
        return hotelRoomRepo.save(hotelRoomEntity);
    }

    @Override
    public void deleteRoomById(Long id) {
        hotelRoomRepo.deleteById(id);
    }
}
