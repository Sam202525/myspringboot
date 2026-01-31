
package com.stayease.paymentservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.stayease.paymentservice.entity.MainEntity;
import com.stayease.paymentservice.service.MainService;

@RestController
@RequestMapping("/api/paymentservice")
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

 @GetMapping("/<built-in function id>")
 public MainEntity get(@PathVariable Long id){
  return service.get(id);
 }
}
