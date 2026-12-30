package com.msn.hotel_room_management.controller;

import com.msn.hotel_room_management.entity.HotelRoomEntity;
import com.msn.hotel_room_management.service.HotelRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// BASE : http://localhost:8431/hotelRooms
@RequestMapping("/hotelRooms")
public class HotelRoomController {

    @Autowired
    HotelRoomService hotelRoomService;

    // POST : http://localhost:8431/hotelRooms
    @PostMapping
    HotelRoomEntity addRoom(@RequestBody HotelRoomEntity hotelRoomEntity) {
        return hotelRoomService.addRoom(hotelRoomEntity);
    }

    // GET : http://localhost:8431/hotelRooms
    @GetMapping
    List<HotelRoomEntity> getAllRooms() {
        return hotelRoomService.getAllRooms();
    }

    // GET : http://localhost:8431/hotelRooms/getRoomById/{id}
    @GetMapping("/getRoomById/{id}")
    HotelRoomEntity getRoomById(@PathVariable("id") Long id) {
        return hotelRoomService.getRoomById(id);
    }

    // PUT : http://localhost:8431/hotelRooms/updateRoomById/{id}
    @PutMapping("/updateRoomById/{id}")
    HotelRoomEntity updateRoomById(@PathVariable("id") Long id, @RequestBody HotelRoomEntity hotelRoomEntity) {
        return hotelRoomService.updateRoomById(hotelRoomEntity, id);
    }

    // DELETE : http://localhost:8431/hotelRooms/deleteRoomById/{id}
    @DeleteMapping("/deleteRoomById/{id}")
    String deleteRoomById(@PathVariable("id") Long id) {
        hotelRoomService.deleteRoomById(id);
        return "Room with ID " + id + " is no longer available";
    }
}
