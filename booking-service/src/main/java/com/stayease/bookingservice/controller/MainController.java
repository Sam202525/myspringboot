
package com.stayease.bookingservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.stayease.bookingservice.entity.MainEntity;
import com.stayease.bookingservice.service.MainService;

@RestController
@RequestMapping("/api/bookingservice")
public class MainController {

 private final MainService service;

 public MainController(MainService service){
  this.service=service;
 }

 @PostMapping
 public MainEntity create(@RequestBody MainEntity e){
  return service.save(e);
 }

 @GetMapping
 public List<MainEntity> getAll(){
  return service.getAll();
 }

 @GetMapping("/{id}")
 public MainEntity get(@PathVariable Long id){
  return service.get(id);
 }
}
