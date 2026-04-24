package com.csa.dao;

import com.csa.model.Room;
import com.csa.model.Sensor;
import com.csa.model.SensorReading;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// DAO database
public class MockDatabase {
    public static final Map<String, Room> rooms = new HashMap<>();
    public static final Map<String, Sensor> sensors = new HashMap<>();
    public static final Map<String, List<SensorReading>> readings = new HashMap<>();

    static {
        Room r1 = new Room("1", "5LA", 5);
        Room r2 = new Room("2", "4LA", 5);
        Room r3 = new Room("3", "Library", 10);
        rooms.put(r1.getId(), r1);
        rooms.put(r2.getId(), r2);
        rooms.put(r3.getId(), r3);

        Sensor s1 = new Sensor("1", "Temperature", "Active", 30, "1");
        Sensor s2 = new Sensor("2", "CO2", "Active", 30, "3");
        Sensor s3 = new Sensor("3", "CO2", "Active", 28, "2");
        Sensor s8 = new Sensor("8", "Temperature", "Maintenance", 0, "3");
        sensors.put(s1.getId(), s1);
        sensors.put(s2.getId(), s2);
        sensors.put(s3.getId(), s3);
        sensors.put(s8.getId(), s8);
        r1.getSensorIds().add(s1.getId());
        r2.getSensorIds().add(s3.getId());
        r3.getSensorIds().add(s2.getId());
        r3.getSensorIds().add(s8.getId());

        readings.put("1", new ArrayList<>());
        ArrayList<SensorReading> readingList = new ArrayList<>();
        SensorReading info = new SensorReading("001",04202026, 20.5);
        readingList.add(info);
        readings.put("2", readingList);
    }
}
