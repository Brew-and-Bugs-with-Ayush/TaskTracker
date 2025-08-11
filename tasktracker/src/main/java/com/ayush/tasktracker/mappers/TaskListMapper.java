package com.ayush.tasktracker.mappers;

import com.ayush.tasktracker.dto.TaskListDto;
import com.ayush.tasktracker.entity.TaskList;
import com.ayush.tasktracker.entity.Tasks;
import com.ayush.tasktracker.entity.User;
import com.ayush.tasktracker.enums.TaskStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapper{

    private final TaskMapper taskMapper;

    @Autowired
    public TaskListMapper(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public TaskList convertToEntity(TaskListDto taskListDto , User user) {
        List<Tasks> task = Optional.ofNullable(taskListDto.tasks())
                .map(tasks -> tasks.stream()
                        .map(taskMapper::convertToEntity).toList()).orElse(null);

        TaskList entity =  new TaskList();
        entity.setId(taskListDto.id());
        entity.setTitle(taskListDto.title());
        entity.setDescription(taskListDto.description());
        entity.setTasks(task);
        entity.setUser(user);

        return entity;

    }
    public TaskListDto convertToDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),

                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),

                calculateTaskListProgress(taskList.getTasks()),

                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks
                                .stream().map(taskMapper::convertToDto)
                                .toList()).orElse(null),

                taskList.getUser().getId()
        );
    }

    private Double calculateTaskListProgress(List<Tasks> tasks){
        if(null == tasks){
            return null;
        }

        long count = tasks.stream()
                .filter(task -> TaskStatus.CLOSED == task.getStatus()).count();

        return (double) count / tasks.size();
    }
}
