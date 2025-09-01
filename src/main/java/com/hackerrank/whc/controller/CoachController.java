package com.hackerrank.whc.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hackerrank.whc.model.Coach;
import com.hackerrank.whc.repository.CoachRepository;

@RestController
@RequestMapping("/api/coach")
public class CoachController {

    final CoachRepository coachRepository;

    public CoachController(CoachRepository coachRepository) {
        this.coachRepository = coachRepository;
    }


    @PostMapping
    public ResponseEntity<Coach>createCoach(@RequestBody Coach coach){

           return ResponseEntity.status(HttpStatus.CREATED).body(coachRepository.save(coach));
    }


    @GetMapping
    public ResponseEntity<List<Coach>>getCoach (){

        List<Coach>coaches=coachRepository.findAll(Sort.by(Sort.Direction.ASC,"id"));

  
        return ResponseEntity.status(HttpStatus.OK).body(coaches);
    }


   @GetMapping("/{id}")
    public ResponseEntity<?>getCoachById(@PathVariable ("id") Integer id){

        Optional<Coach>coach=coachRepository.findById(id);

        return ResponseEntity.status(HttpStatus.OK).body(coach);
          
    }














}
