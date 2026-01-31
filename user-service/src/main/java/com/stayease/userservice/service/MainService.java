
package com.stayease.userservice.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.stayease.userservice.entity.MainEntity;
import com.stayease.userservice.repo.MainRepository;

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
