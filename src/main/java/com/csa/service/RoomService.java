package com.csa.service;

import com.csa.dao.GenericDAO;
import com.csa.dao.MockDatabase;
import com.csa.exception.DataNotFoundException;
import com.csa.exception.RoomNotEmptyException;
import com.csa.model.Room;
import java.util.Collection;

public class RoomService {

    private final GenericDAO<Room> roomDao = new GenericDAO<>(MockDatabase.rooms);

    public Collection<Room> getAllRooms() {
        return roomDao.findAll();
    }

    public Room getRoomById(String roomId) {
        Room room = roomDao.findById(roomId);
        if (room == null) {
            throw new DataNotFoundException("Room with ID " + roomId + " not found.");
        }
        return room;
    }

    public Room createRoom(Room room) {
        roomDao.save(room);
        return room;
    }

    public void deleteRoom(String roomId) {
        Room room = roomDao.findById(roomId);
        if (room == null) {
            throw new DataNotFoundException("Room with ID " + roomId + " not found.");
        }
        if (!room.getSensorIds().isEmpty()) {
            throw new RoomNotEmptyException(
                "Room " + roomId + " cannot be deleted: it still has active sensors assigned to it."
            );
        }
        roomDao.delete(roomId);
    }
}
