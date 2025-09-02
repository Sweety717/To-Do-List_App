package msd.javaprogram.To_Do_List.Repositories;

import msd.javaprogram.To_Do_List.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepo extends JpaRepository<Task, Long> {
}
