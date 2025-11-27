//package com0.trello;
//import com0.trello.model.Tasks;
//import com0.trello.repository.TasksRepository;
//import com0.trello.service.TasksService;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.crossstore.ChangeSetPersister;
//
//
//@SpringBootTest
//public class TrelloBackendApplicationTests {
//
//	@Mock
//	private TasksRepository taskRepository;
//
//	@InjectMocks
//	private TasksService taskService;
//
//	@BeforeEach
//	public void setup() {
//		MockitoAnnotations.openMocks(this);
//	}
//
//	//to assign task to user
//	/* First test case to assign task to user
//	Initial assignment is null, and we assign task to valid user
//	Result: should do it
//	 */
//	@Test
//	public void testAssignTaskToUser() {
//		// Given
//		int taskId = 1;
//		String taskName = "Sample Task";
//		String taskDescription = "This is a sample task.";
//		String dateCreated = "2023-07-22";
//		String dateDue = "2023-07-29";
//		String initialAssignee = null;
//		String status = "To do";
//		int projectId = 123;
//		String completionDate = null;
//		int boardWorkspaceId = 456;
//		int statusId = 789;
//		int userId = 101;
//
//		Tasks task = new Tasks(taskId, taskName, taskDescription, dateCreated, dateDue, initialAssignee, status,
//				projectId, completionDate, boardWorkspaceId, statusId, userId);
//
//		// Mocking the behavior of the taskRepository.save() method
//		when(taskRepository.save(any(Tasks.class))).thenReturn(task);
//
//		// When
//		Tasks assignedTask = taskService.assignTaskToUser(task, "John Doe");
//
//		// Verify that the taskRepository.save() method was called once
//		verify(taskRepository, times(1)).save(any(Tasks.class));
//
//		// Verify that the task returned by the service has the correct assignee name
//		assertEquals("John Doe", assignedTask.getAssignee());
//	}
//
//	/* Second test case Assign task method
//	Change the assignment of task from one user to another
//	Result: Should change the assignment
//	 */
//	@Test
//	public void testReassignTaskToUser() {
//		// Given
//		int taskId = 1;
//		String taskName = "Sample Task";
//		String taskDescription = "This is a sample task.";
//		String dateCreated = "2023-07-22"; // Use String representation of date
//		String dateDue = "2023-07-29"; // Use String representation of date
//		String initialAssignee = null;
//		String status = "To do";
//		int projectId = 123;
//		String completionDate = null; // Use String representation of date
//		int boardWorkspaceId = 456;
//		int statusId = 789;
//		int userId = 101;
//
//		Tasks task = new Tasks(taskId, taskName, taskDescription, dateCreated, dateDue, initialAssignee, status,
//				projectId, completionDate, boardWorkspaceId, statusId, userId);
//
//		// Mocking the behavior of the taskRepository.save() method
//		when(taskRepository.save(any(Tasks.class))).thenReturn(task);
//
//		// When
//		Tasks reassignedTask = taskService.assignTaskToUser(task, "New Assignee");
//
//		// Then
//		// Verify that the taskRepository.save() method was called once
//		verify(taskRepository, times(1)).save(any(Tasks.class));
//
//		// Verify that the task returned by the service has the new assignee name
//		assertEquals("New Assignee", reassignedTask.getAssignee());
//	}
//
//	/* First test case of task status
//	Initial status of task is provided, and we try to change it
//	Result: Should change the status provided task ID is valid
//	 */
//	@Test
//	public void testChangeTaskStatus() {
//		// Given
//		int taskId = 1;
//		String taskName = "Sample Task";
//		String taskDescription = "This is a sample task.";
//		String dateCreated = "2023-07-22";
//		String dateDue = "2023-07-29";
//		String assignee = "John Doe";
//		String initialStatus = "To do";
//		int projectId = 123;
//		String completionDate = null;
//		int boardWorkspaceId = 456;
//		int statusId = 789;
//		int userId = 101;
//
//		Tasks task = new Tasks(taskId, taskName, taskDescription, dateCreated, dateDue, assignee, initialStatus,
//				projectId, completionDate, boardWorkspaceId, statusId, userId);
//
//		// Mocking the behavior of the taskRepository.findById() method
//		when(taskRepository.findById(taskId)).thenReturn(java.util.Optional.of(task));
//
//
//		String newStatus = "In Progress"; // New status to be set
//		Tasks updatedTask = taskService.changeTaskStatus(taskId, newStatus);
//
//		// Verify that the taskRepository.findById() method was called once with the correct task ID
//		verify(taskRepository, times(1)).findById(taskId);
//
//		// Verify that the status of the updated task matches the newStatus
//		assertEquals(newStatus, updatedTask.getStatus());
//	}
//
//	/* Second test case for task status
//	try to change the status of the task that does not exist
//	Result: should not update the status, throw error
//	 */
//	@Test
//	public void testChangeTaskStatus_InvalidTaskId() {
//		// Given
//		int nonExistentTaskId = 1000; // Task ID that doesn't exist
//		String newStatus = "In Progress"; // New status to be set
//
//		// Mocking the behavior of the taskRepository.findById() method to return null (non-existent task)
//		when(taskRepository.findById(nonExistentTaskId)).thenReturn(null);
//
//		// When and Then
//		// Verify that the taskRepository.findById() method is called once with the correct task ID
//		assertThrows(ChangeSetPersister.NotFoundException.class, () -> {
//			taskService.changeTaskStatus(nonExistentTaskId, newStatus);
//		});
//	}
//
//	/* This test case for date field
//	Initial completion date is already set ,and we try to update the date
//	Result: it should update
//	 */
//	@Test
//	public void testUpdateCompletionDate() {
//		// Given
//		int taskId = 1;
//		String taskName = "Sample Task";
//		String taskDescription = "This is a sample task.";
//		String dateCreated = "2023-07-22";
//		String dateDue = "2023-07-29";
//		String assignee = "John Doe";
//		String status = "In Progress";
//		int projectId = 123;
//		String initialCompletionDate = "2023-07-27";
//		int boardWorkspaceId = 456;
//		int statusId = 789;
//		int userId = 101;
//
//		Tasks task = new Tasks(taskId, taskName, taskDescription, dateCreated, dateDue, assignee, status,
//				projectId, initialCompletionDate, boardWorkspaceId, statusId, userId);
//
//		// Mocking the behavior of the taskRepository.findById() and taskRepository.save() methods
//		when(taskRepository.findById(taskId)).thenReturn(java.util.Optional.of(task));
//		when(taskRepository.save(any(Tasks.class))).thenReturn(task);
//
//		// When
//		// Call the method to update the completion date
//		taskService.updateCompletionDate(taskId);
//
//		// Then
//		// Verify that the taskRepository.findById() method was called once with the correct task ID
//		verify(taskRepository, times(1)).findById(taskId);
//
//		// Verify that the completion date is updated based on the business logic
//		// In this example, let's say the business logic adds 3 days to the initial completion date
//		String expectedUpdatedCompletionDate = "2023-07-30"; // Use String representation of date
//		assertEquals(expectedUpdatedCompletionDate, task.getCompletion_date());
//	}
//
//
//	/* This is second test case for date field
//	This test case sets up initial completion date to complete.
//	Then the test sees if the code updates the completion date or not
//	Result: it should not update the date.
//	 */
//	@Test
//	public void testUpdateCompletionDate_TaskAlreadyCompleted() {
//		// Given
//		int taskId = 1;
//		String taskName = "Sample Task";
//		String taskDescription = "This is a sample task.";
//		String dateCreated = "2023-07-22";
//		String dateDue = "2023-07-29";
//		String assignee = "John Doe";
//		String status = "Completed"; // Task status is already "Completed"
//		int projectId = 123;
//		String initialCompletionDate = "2023-07-25"; // Use String representation of date
//		int boardWorkspaceId = 456;
//		int statusId = 789;
//		int userId = 101;
//
//		Tasks task = new Tasks(taskId, taskName, taskDescription, dateCreated, dateDue, assignee, status,
//				projectId, initialCompletionDate, boardWorkspaceId, statusId, userId);
//
//		// Mocking the behavior of the taskRepository.findById() and taskRepository.save() methods
//		when(taskRepository.findById(taskId)).thenReturn(java.util.Optional.of(task));
//		when(taskRepository.save(any(Tasks.class))).thenReturn(task);
//
//		// When
//		// Call the method to update the completion date
//		taskService.updateCompletionDate(taskId);
//
//		// Then
//		// Verify that the taskRepository.findById() method was called once with the correct task ID
//		verify(taskRepository, times(1)).findById(taskId);
//
//		// Verify that the completion date remains the same since the task is already completed
//		assertEquals(initialCompletionDate, task.getCompletion_date());
//	}
//}
