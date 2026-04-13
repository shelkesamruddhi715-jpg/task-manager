package com.firstprogram.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstprogram.entity.Task;


public interface Taskrepository extends JpaRepository<Task,Long>{

}
