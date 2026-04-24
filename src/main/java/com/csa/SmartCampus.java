package com.csa;

import com.csa.exception.DataNotFoundExceptionMapper;
import com.csa.exception.GenericExceptionMapper;
import com.csa.exception.LinkedResourceNotFoundExceptionMapper;
import com.csa.exception.RoomNotEmptyExceptionMapper;
import com.csa.exception.SensorUnavailableExceptionMapper;
import com.csa.filter.LoggingFilter;
import com.csa.resources.DiscoveryResource;
import com.csa.resources.RoomResource;
import com.csa.resources.SensorResource;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

// Entry point
@ApplicationPath("/api/v1")
public class SmartCampus extends Application {

    // Locates all resource classes, exceptions and logging filter 
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(DiscoveryResource.class);
        classes.add(RoomResource.class);
        classes.add(SensorResource.class);
        classes.add(DataNotFoundExceptionMapper.class);
        classes.add(RoomNotEmptyExceptionMapper.class);
        classes.add(LinkedResourceNotFoundExceptionMapper.class);
        classes.add(SensorUnavailableExceptionMapper.class);
        classes.add(GenericExceptionMapper.class);
        classes.add(LoggingFilter.class);
        return classes;
    }
}
