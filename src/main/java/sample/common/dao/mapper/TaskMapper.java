package sample.common.dao.mapper;

import com.example.todo.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TaskMapper {

    List<Task> findAll(int offset, int limit);

    Task findByIdAndUsername(Integer id, String username);

    void insert(Task task);

    void update(Task task);

    void deleteByIdAndUsername(Integer id, String username);

    long count();
}