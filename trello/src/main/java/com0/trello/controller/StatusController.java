package com0.trello.controller;
import com0.trello.model.Status;
import com0.trello.service.StatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/status")
public class StatusController {
    @Autowired
    StatusService statusService;

    @PostMapping("/save")
    public String createStatus(@RequestBody Status status){
        return statusService.createStatus(status);
    }
}
