package com0.trello.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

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

@RunWith(SpringRunner.class)
@SpringBootTest
public class TasksServiceTest {

	@InjectMocks
	private TasksService tasksService;

	@Mock
	BoardRepository boardsRepository;

	@Mock
	TasksRepository tasksRepository;

	@Mock
	UserRepository userRepository;

	@Mock
	WorkspaceRepository workspaceRepository;

	@Mock
	UserService userService;

	@Test
	void addTasks() throws Exception {
		Mockito.when(boardsRepository.findById(any(Integer.class))).thenReturn(Optional.of(getBoardObject()));
		Mockito.when(workspaceRepository.findById(any(Integer.class))).thenReturn(Optional.of(getWorkspaceObject()));
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		Tasks dto = tasksService.createTasks(getTaskRequestPayload());
		assertThat(dto.getName()).isEqualTo("task");
	}

	@Test
	void addTasksFailException() throws Exception {
		Mockito.when(boardsRepository.findById(any(Integer.class))).thenReturn(Optional.of(getBoardObject()));
		Mockito.when(workspaceRepository.findById(any(Integer.class))).thenReturn(Optional.of(getWorkspaceObject()));
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(getTasksObject());
//		assertThrows(NotFoundException.class,
//				()->{
//					tasksService.createTasks(getTaskRequestPayload());
//				});
	}

	@Test
	void taskAssignToTest() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.of(getTasksObject()));
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		Tasks dto = tasksService.taskAssignTo(1, 1l);
		assertThat(dto.getName()).isEqualTo("task");
	}

	@Test
	void taskAssignToTestNotFound() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.empty());
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		assertThrows(NotFoundException.class,
				()->{
					tasksService.taskAssignTo(1, 1l);
				});
	}

	@Test
	void changeTaskStatusTest() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.of(getTasksObject()));
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		Tasks dto = tasksService.changeTaskStatus(1, "done");
		assertThat(dto.getName()).isEqualTo("task");
	}

	@Test
	void changeTaskStatusNotFound() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.empty());
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		assertThrows(NotFoundException.class,
				()->{
					tasksService.changeTaskStatus(1, "done");
				});
	}

	@Test
	void taskUpdateDateTest() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.of(getTasksObject()));
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		Tasks dto = tasksService.taskUpdateDate(1, LocalDate.now());
		assertThat(dto.getName()).isEqualTo("task");
	}

	@Test
	void taskUpdateDateNotFound() throws Exception {
		Mockito.when(tasksRepository.findById(any(Integer.class))).thenReturn(Optional.empty());
		Mockito.when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(getUserObject()));
		Mockito.when(tasksRepository.save(any(Tasks.class))).thenReturn(getTasksObject());
		Mockito.when(tasksRepository.findByName(any(String.class))).thenReturn(null);
		assertThrows(NotFoundException.class,
				()->{
					tasksService.taskUpdateDate(1, LocalDate.now());
				});
	}

	private Board getBoardObject() {
		Board board = new Board();
		board.setId(1);
		board.setName("board");
		return board;
	}
	private Workspace getWorkspaceObject() {
		Workspace workspace = new Workspace();
		workspace.setId(1);
		workspace.setName("board");
		return workspace;
	}

	private User getUserObject() {
		User user = new User();
		user.setId(1L);
		user.setFirst_name("board");
		return user;
	}

	private Tasks getTasksObject() {
		Tasks task = new Tasks();
		task.setId(1);
		task.setName("task");
		return task;
	}

	private TaskRequestPayload getTaskRequestPayload() {
		TaskRequestPayload payload = new TaskRequestPayload();
		payload.setDescription("desc");
		payload.setName("name");
		payload.setDueDate(LocalDate.now());
		payload.setWorkspace(1);
		payload.setAssignedTo(1);
		payload.setCreatedBy(1);
		payload.setBoard(1);
		payload.setStatus("todo");
		return payload;
	}
}
