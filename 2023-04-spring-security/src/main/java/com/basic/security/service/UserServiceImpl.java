package com.basic.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.basic.security.dao.UserDao;
import com.basic.security.entity.User;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDao userDao;

    // @Override
    // public User login(String email, String password) {
    //     // TODO Auto-generated method stub
    //     User temp = userDao.getUserByEmail(email);
    //     return temp;
        
    // }

    @Override
    public User signup(User user) {
        // TODO Auto-generated method stub
        // return null;
        return userDao.addUser(user);
    }
    
}
