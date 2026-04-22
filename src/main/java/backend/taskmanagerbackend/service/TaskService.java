package backend.taskmanagerbackend.service;

import backend.taskmanagerbackend.dto.TaskRequest;
import backend.taskmanagerbackend.model.Task;
import backend.taskmanagerbackend.model.User;
import backend.taskmanagerbackend.repository.TaskRepository;
import backend.taskmanagerbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
    @RequiredArgsConstructor
    public class TaskService {

        private final TaskRepository taskRepository;
        private final UserRepository userRepository;

        public Task createTask(TaskRequest request, String email) {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found!"));

            Task task = new Task();
            task.setTitle(request.getTitle());
            task.setDescription(request.getDescription());
            task.setStatus(request.getStatus() != null ?
                    request.getStatus() : "PENDING");
            task.setUser(user);
            return taskRepository.save(task);
        }

        public List<Task> getMyTasks(String email) {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found!"));
            return taskRepository.findByUser(user);
        }

        public List<Task> getAllTasks() {
            return taskRepository.findAll();
        }

        public Task updateTask(Long id, TaskRequest request, String email) {
            Task task = taskRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found!"));
            task.setTitle(request.getTitle());
            task.setDescription(request.getDescription());
            task.setStatus(request.getStatus());
            return taskRepository.save(task);
        }

        public void deleteTask(Long id) {
            taskRepository.deleteById(id);
        }
    }

