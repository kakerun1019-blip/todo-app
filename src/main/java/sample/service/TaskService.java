package sample.service;

import org.springframework.stereotype.Service;
import sample.common.dao.entity.Task;
import sample.common.dao.mapper.TaskMapper;
import java.util.List;

@Service
public class TaskService {

    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public List<Task> findByUsername(String username, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return taskMapper.findByUsername(username, pageSize, offset);
    }

    public int countByUsername(String username) {
        return taskMapper.countByUsername(username);
    }

    public List<Task> findAll() {
        return taskMapper.findAll();
    }

    public Task findById(Integer id) {
        return taskMapper.findById(id);
    }

    public void save(Task task) {
        if (task.getId() == null) {
            taskMapper.insert(task);
        } else {
            taskMapper.update(task);
        }
    }

    public void delete(Integer id) {
        taskMapper.delete(id);
    }
}