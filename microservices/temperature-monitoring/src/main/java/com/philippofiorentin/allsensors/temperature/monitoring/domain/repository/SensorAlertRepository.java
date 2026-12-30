package com.philippofiorentin.allsensors.temperature.monitoring.domain.repository;

import com.philippofiorentin.allsensors.temperature.monitoring.domain.model.SensorAlert;
import com.philippofiorentin.allsensors.temperature.monitoring.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorAlertRepository extends JpaRepository<SensorAlert, SensorId> {
}
