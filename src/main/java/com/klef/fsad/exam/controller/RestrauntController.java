package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Restraunt;
import com.klef.fsad.exam.service.RestrauntService;
@RestController
@RequestMapping("/res")
public class RestrauntController {
      @Autowired
      private RestrauntService restrauntService;
      
      @PostMapping("/saveres")
      public ResponseEntity<Restraunt> saveEmployee(@RequestBody Restraunt r) {
        Restraunt res = restrauntService.saveEmployee(r);
        return new ResponseEntity<>(res,HttpStatus.CREATED);
      }
      
      @GetMapping("/getAllres")
      public ResponseEntity<List<Restraunt>> getRestraunt(){
        return ResponseEntity.ok(restrauntService.getRestraunts());
      }
      
}
