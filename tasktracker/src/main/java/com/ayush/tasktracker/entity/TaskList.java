package com.ayush.tasktracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "task_list")
public class TaskList {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id" , updatable = false , nullable = false)
   private UUID id;

    @Column(name = "title" , nullable = false)
   private String title;

    @Column(name = "description")
   private String description;

    @OneToMany(mappedBy = "taskList" ,
            cascade = {CascadeType.REMOVE , CascadeType.PERSIST})
    private List<Tasks> tasks;

    @Column(name = "createdDate")
   private LocalDateTime createdDate;

    @Column(name = "updatedDate")
   private LocalDateTime updatedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;
}
