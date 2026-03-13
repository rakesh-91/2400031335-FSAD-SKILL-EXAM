package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Restraunt;
import com.klef.fsad.exam.repo.RestrauntRepo;


@Service
public class RestrauntService {
	@Autowired
	private RestrauntRepo restrauntrepo;
	public Restraunt saveEmployee(Restraunt  r) {
	 
	    return restrauntrepo.save(r);
	  }
	public List<Restraunt> getRestraunts() {
	   
	    return restrauntrepo.findAll();
	  }


}
