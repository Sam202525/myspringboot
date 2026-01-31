
package com.stayease.paymentservice.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.stayease.paymentservice.entity.MainEntity;
import com.stayease.paymentservice.repo.MainRepository;

@Service
public class MainService {

 private final MainRepository repo;

 public MainService(MainRepository repo){
  this.repo=repo;
 }

 public MainEntity save(MainEntity e){
  return repo.save(e);
 }

 public List<MainEntity> getAll(){
  return repo.findAll();
 }

 public MainEntity get(Long id){
  return repo.findById(id).orElse(null);
 }
}
