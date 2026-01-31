
package com.stayease.roomservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stayease.roomservice.entity.MainEntity;

public interface MainRepository extends JpaRepository<MainEntity,Long> {
}
