package test_nuitinfo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import test_nuitinfo.Entity.Task;
import test_nuitinfo.Service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET /api/tasks : toutes les tâches
    @GetMapping
    public List<Task> getAll() {
        return taskService.getAll();
    }

    // GET /api/tasks/1 : une tâche
    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskService.getById(id);
    }

    // POST /api/tasks : créer une tâche
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@RequestBody Task task) {
        return taskService.create(task);
    }

    // PUT /api/tasks/1 : modifier une tâche
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return taskService.update(id, task);
    }

    // DELETE /api/tasks/1 : supprimer une tâche
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}