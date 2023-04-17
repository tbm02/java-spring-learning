package com.basic.security.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.basic.security.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class UserDaoImpl implements UserDao{

    @Autowired
    private EntityManager entityManager;

    @Override
    public User addUser(User user) {
        // TODO Auto-generated method stub
        entityManager.persist(user);
        return user;
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        // TODO Auto-generated method stub
        System.out.println(email);
        // TypedQuery<User> queryql = entityManager.createQuery("select from User",User.class);
        // // query.setParameter("email",email);
        // System.out.println(queryql.getFirstResult());

        TypedQuery<User> query = entityManager.createQuery("select u from User u where u.email =:email",User.class);
        query.setParameter("email",email);
        System.out.println(query.getResultList()+"===============================");
        return Optional.of( query.getSingleResult());

        // return null;
    }
    
}
