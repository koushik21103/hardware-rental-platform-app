package com.hardwarerental.hardware.repository;


import com.hardwarerental.hardware.model.Hardware;
import com.hardwarerental.hardware.model.HardwareCategory;
import com.hardwarerental.hardware.model.HardwareStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HardwareRepository extends JpaRepository<Hardware, Long> {
    List<Hardware> findByOwnerId(Long ownerId);
    List<Hardware> findByCategory(HardwareCategory category);
    List<Hardware> findByStatus(HardwareStatus status);
    List<Hardware> findByCityAndStatus(String city, HardwareStatus status);
    List<Hardware> findByTitleContainingIgnoreCase(String title);
}
