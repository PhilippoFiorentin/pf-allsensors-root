package com.philippofiorentin.allsensors.device.management.domain.repository;

import com.philippofiorentin.allsensors.device.management.domain.model.Sensor;
import com.philippofiorentin.allsensors.device.management.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorRepository extends JpaRepository<Sensor, SensorId> {


}
