package test_nuitinfo.Service;

import org.springframework.stereotype.Service;
import test_nuitinfo.Entity.Task;
import test_nuitinfo.Repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Spring injecte automatiquement le repository ici
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Récupérer toutes les tâches
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    // Récupérer une tâche par son id
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche introuvable avec l'id " + id));
    }

    // Créer une tâche
    public Task create(Task task) {
        return taskRepository.save(task);
    }

    // Modifier une tâche
    public Task update(Long id, Task newData) {
        Task task = getById(id);
        task.setTitle(newData.getTitle());
        task.setDescription(newData.getDescription());
        task.setDone(newData.isDone());
        return taskRepository.save(task);
    }

    // Supprimer une tâche
    public void delete(Long id) {
        Task task = getById(id);
        taskRepository.delete(task);
    }
}