package com0.trello.service;
import com0.trello.model.Status;
import com0.trello.repository.StatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatusService {
    @Autowired
    StatusRepository statusRepository;
    public String createStatus(Status statuss){
        String status;
        statusRepository.save(statuss);
        return "Data for the Status has been successfully created!";


    }
}
