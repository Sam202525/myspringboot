
package com.stayease.hotelservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stayease.hotelservice.entity.MainEntity;

public interface MainRepository extends JpaRepository<MainEntity,Long> {
}
