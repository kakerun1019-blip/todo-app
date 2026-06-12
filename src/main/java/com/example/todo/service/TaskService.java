package com.example.todo.service;

import com.example.todo.entity.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sample.common.dao.mapper.TaskMapper;

import java.util.List;

@Service
@Transactional
public class TaskService {

    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Transactional(readOnly = true)
    public List<Task> findAll() {
        return taskMapper.findAll(0, 10);  
    }

    @Transactional(readOnly = true)
    public List<Task> findAll(int page, int size) {
        int offset = page * size;
        return taskMapper.findAll(offset, size);
    }

    @Transactional(readOnly = true)
    public Task findByIdAndUsername(Integer id, String username) {
        return taskMapper.findByIdAndUsername(id, username);
    }

    public void save(Task task) {
        if (task.getId() == null) {
            taskMapper.insert(task);
        } else {
            taskMapper.update(task);
        }
    }

    public void deleteByIdAndUsername(Integer id, String username) {
        taskMapper.deleteByIdAndUsername(id, username);
    }

    @Transactional(readOnly = true)
    public long count() {
        return taskMapper.count();
    }
}