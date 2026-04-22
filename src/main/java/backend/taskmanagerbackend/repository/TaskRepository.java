package backend.taskmanagerbackend.repository;

import backend.taskmanagerbackend.model.Task;
import backend.taskmanagerbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
}
