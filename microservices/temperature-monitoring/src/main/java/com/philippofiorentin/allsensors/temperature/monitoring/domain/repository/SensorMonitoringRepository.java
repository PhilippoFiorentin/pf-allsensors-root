package com.philippofiorentin.allsensors.temperature.monitoring.domain.repository;

import com.philippofiorentin.allsensors.temperature.monitoring.domain.model.SensorId;
import com.philippofiorentin.allsensors.temperature.monitoring.domain.model.SensorMonitoring;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorMonitoringRepository extends JpaRepository<SensorMonitoring, SensorId> {
}
