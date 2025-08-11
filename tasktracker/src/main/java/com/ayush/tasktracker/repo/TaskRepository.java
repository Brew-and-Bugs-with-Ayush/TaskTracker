package com.ayush.tasktracker.repo;

import com.ayush.tasktracker.entity.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Tasks, UUID> {

    List<Tasks> findByTaskListId(UUID taskListId);
    Optional<Tasks> findByTaskListIdAndId(UUID taskListId , UUID id);
}
