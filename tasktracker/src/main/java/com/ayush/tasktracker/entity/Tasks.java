package com.ayush.tasktracker.entity;

import com.ayush.tasktracker.enums.TaskPriority;
import com.ayush.tasktracker.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tasks")
public class Tasks {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id" , updatable = false , nullable = false)
   private  UUID id;

    @Column(name = "title" , nullable = false)
   private  String title;

    @Column(name = "description")
   private  String description;

    @Column(name = "due_date" , nullable = false)
   private  LocalDateTime dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority" , nullable = false)
   private  TaskPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "status" , nullable = false)
   private  TaskStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_list_id")
    private TaskList taskList;

    @CreationTimestamp
    @Column(name = "created_date" , nullable = false)
   private  LocalDateTime createdDate;

    @UpdateTimestamp
    @Column(name = "updated_date" , nullable = false)
   private  LocalDateTime updateDate;
}
