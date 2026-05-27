package sample.common.dao.mapper;

import org.apache.ibatis.annotations.Mapper;
import sample.common.dao.entity.Task;
import java.util.List;

@Mapper
public interface TaskMapper {

    List<Task> findAll();
    
    List<Task> findByUsername(String username, int limit, int offset);
    
    int countByUsername(String username);
    
    Task findById(Integer id);
    
    void insert(Task task);
    
    void update(Task task);
    
    void delete(Integer id);
}