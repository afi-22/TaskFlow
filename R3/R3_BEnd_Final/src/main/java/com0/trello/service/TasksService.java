package com0.trello.service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com0.trello.dto.TaskRequestPayload;
import com0.trello.exception.NotFoundException;
import com0.trello.model.Board;
import com0.trello.model.Tasks;
import com0.trello.model.User;
import com0.trello.model.Workspace;
import com0.trello.repository.BoardRepository;
import com0.trello.repository.TasksRepository;
import com0.trello.repository.UserRepository;
import com0.trello.repository.WorkspaceRepository;

@Service
public class TasksService {
	
	@Autowired
	BoardRepository boardsRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	WorkspaceRepository workSpaceRepository;
	
    @Autowired
    TasksRepository taskRepository;
    public Tasks createTasks(TaskRequestPayload requestBody){
//		Board board = boardsRepository.findById(requestBody.getBoard()).orElseThrow(() -> new NotFoundException("BoardsId Not Found"));
//		Workspace workspace = workSpaceRepository.findById(requestBody.getWorkspace()).orElseThrow(() -> new NotFoundException("Workspace Not Found"));
//		User assignedTo = userRepository.findById(requestBody.getAssignedTo()).orElseThrow(() -> new NotFoundException("userId Not Found"));
//		User assignedBy = userRepository.findById(requestBody.getCreatedBy()).orElseThrow(() -> new NotFoundException("userId Not Found"));
//		Tasks taskNameAlreadyExist = taskRepository.findByName(requestBody.getName());
//		if(taskNameAlreadyExist != null) {
//			throw new NotFoundException("Task name should be unique");
//		}
		Tasks task = new Tasks();
		task.setDescription(requestBody.getDescription());
		task.setName(requestBody.getName());
		task.setDateCreated(LocalDateTime.now());
		task.setDateDue(requestBody.getDueDate());
//		task.setWorkspace(workspace);
//		task.setAssignee(assignedTo);
//		task.setCreatedBy(assignedBy);
//		task.setBoard(board);
		task.setStatus(requestBody.getStatus());
		return taskRepository.save(task);
    }
    
    public Tasks changeTaskStatus(int taskId, String status) {
		Optional<Tasks> taskOptional = taskRepository.findById(taskId);
		if(!taskOptional.isPresent()) {
			throw new NotFoundException("Task id not found");
		}
		Tasks task = taskOptional.get();
		task.setStatus(status);
		return taskRepository.save(task);
	}
	public Tasks taskAssignTo(int taskId, long assigneeId) {
		Optional<Tasks> taskOptional = taskRepository.findById(taskId);
		//User assignedTo = userRepository.findById(assigneeId).orElseThrow(() -> new NotFoundException("AssigneeId Not Found"));
		Optional<User> userOptional = userRepository.findById(assigneeId);

		User assignedTo = userOptional.orElseThrow(() -> new NotFoundException("AssigneeId Not Found"));
		if(!taskOptional.isPresent()) {
			throw new NotFoundException("Task id not found");
		}
		Tasks task = taskOptional.get();
		task.setAssignee(assignedTo);
		return taskRepository.save(task);
	}

	public Tasks taskUpdateDate(int taskId, LocalDate date) {
		Optional<Tasks> taskOptional = taskRepository.findById(taskId);
		if(!taskOptional.isPresent()) {
			throw new NotFoundException("Task id not found");
		}
		Tasks task = taskOptional.get();
		task.setDateDue(date);
		return taskRepository.save(task);
	}
}
