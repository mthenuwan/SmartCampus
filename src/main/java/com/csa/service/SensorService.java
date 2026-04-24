package com.csa.service;

import com.csa.dao.GenericDAO;
import com.csa.dao.MockDatabase;
import com.csa.exception.DataNotFoundException;
import com.csa.exception.LinkedResourceNotFoundException;
import com.csa.exception.SensorUnavailableException;
import com.csa.model.Room;
import com.csa.model.Sensor;
import com.csa.model.SensorReading;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class SensorService {

    private final GenericDAO<Sensor> sensorDao = new GenericDAO<>(MockDatabase.sensors);
    private final GenericDAO<Room> roomDao = new GenericDAO<>(MockDatabase.rooms);

    public List<Sensor> getAllSensors(String type) {
        Collection<Sensor> all = sensorDao.findAll();
        if (type == null || type.isEmpty()) {
            return new ArrayList<>(all);
        }
        List<Sensor> filtered = new ArrayList<>();
        for (Sensor s : all) {
            if (type.equalsIgnoreCase(s.getType())) {
                filtered.add(s);
            }
        }
        return filtered;
    }

    public Sensor getSensorById(String sensorId) {
        Sensor sensor = sensorDao.findById(sensorId);
        if (sensor == null) {
            throw new DataNotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        return sensor;
    }

    public Sensor registerSensor(Sensor sensor) {
        Room room = roomDao.findById(sensor.getRoomId());
        if (room == null) {
            throw new LinkedResourceNotFoundException(
                "Room with ID " + sensor.getRoomId() + " does not exist. Cannot register sensor."
            );
        }
        sensorDao.save(sensor);
        room.getSensorIds().add(sensor.getId());
        if (!MockDatabase.readings.containsKey(sensor.getId())) {
            MockDatabase.readings.put(sensor.getId(), new ArrayList<>());
        }
        return sensor;
    }

    public List<SensorReading> getReadings(String sensorId) {
        if (!sensorDao.exists(sensorId)) {
            throw new DataNotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        List<SensorReading> list = MockDatabase.readings.get(sensorId);
        if (list != null) {
            return list;
        } else {
            return new ArrayList<>();
        }
    }

    public SensorReading processNewReading(String sensorId, SensorReading reading) {
        Sensor sensor = sensorDao.findById(sensorId);
        if (sensor == null) {
            throw new DataNotFoundException("Sensor with ID " + sensorId + " not found.");
        }
        if ("Maintenance".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(
                "Sensor " + sensorId + " is currently under Maintenance and cannot accept new readings."
            );
        }
        reading.setId(UUID.randomUUID().toString());
        reading.setTimestamp(System.currentTimeMillis());
        MockDatabase.readings.computeIfAbsent(sensorId, k -> new ArrayList<>()).add(reading);
        sensor.setCurrentValue(reading.getValue());
        return reading;
    }
}
