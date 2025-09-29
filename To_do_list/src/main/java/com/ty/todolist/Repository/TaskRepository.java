package com.ty.todolist.Repository; // <-- CORRECTED PACKAGE

import com.ty.todolist.Entity.Task; // <-- CORRECTED IMPORT
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}