
package com.stayease.paymentservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stayease.paymentservice.entity.MainEntity;

public interface MainRepository extends JpaRepository<MainEntity,Long> {
}
