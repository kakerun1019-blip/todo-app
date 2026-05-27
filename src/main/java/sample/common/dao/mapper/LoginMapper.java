package sample.common.dao.mapper;

import org.apache.ibatis.annotations.Mapper;
import sample.common.dao.entity.User;

@Mapper
public interface LoginMapper {

    User findByUsername(String username);
    
    void insert(User user);
}