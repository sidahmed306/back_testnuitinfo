package test_nuitinfo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import test_nuitinfo.Entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}