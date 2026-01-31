
package com.stayease.bookingservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stayease.bookingservice.entity.MainEntity;

public interface MainRepository extends JpaRepository<MainEntity,Long> {
}
