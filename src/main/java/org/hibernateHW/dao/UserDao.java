package org.hibernateHW.dao;

import org.hibernateHW.entity.User;
import java.util.List;

public interface UserDao {
    public void create(User user);
    public User findById(int id);
    public List<User> findAll();
    public void update(User user);
    public void delete(User user);
}
