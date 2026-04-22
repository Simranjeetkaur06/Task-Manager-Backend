package backend.taskmanagerbackend.controller;


import backend.taskmanagerbackend.dto.TaskRequest;
import backend.taskmanagerbackend.model.Task;
import backend.taskmanagerbackend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(
            @RequestBody TaskRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(
                taskService.createTask(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getMyTasks(
            Authentication authentication) {
        return ResponseEntity.ok(
                taskService.getMyTasks(authentication.getName()));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody TaskRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(
                taskService.updateTask(id, request, authentication.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted!");
    }
}
