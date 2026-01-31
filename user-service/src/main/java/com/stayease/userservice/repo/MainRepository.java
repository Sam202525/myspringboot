
package com.stayease.userservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stayease.userservice.entity.MainEntity;

public interface MainRepository extends JpaRepository<MainEntity,Long> {
}
