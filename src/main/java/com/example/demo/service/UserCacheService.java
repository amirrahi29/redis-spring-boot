package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class UserCacheService {

    private static final String USER_KEY_SET = "user:keys";

    private final RedisTemplate<String, Object> redis;

    @Autowired
    public UserCacheService(RedisTemplate<String, Object> redis) {
        this.redis = redis;
    }

    public void saveUser(String key, User user) {
        redis.opsForValue().set(key, user);
        redis.opsForSet().add(USER_KEY_SET, key);     // store key reference
    }

    public User getUser(String key) {
        Object obj = redis.opsForValue().get(key);
        return (User) obj;
    }

    public void deleteUser(String key) {
        redis.delete(key);
        redis.opsForSet().remove(USER_KEY_SET, key);  // remove from tracking set
    }

    public List<User> getAllUsers() {
        Set<Object> keys = redis.opsForSet().members(USER_KEY_SET);
        List<User> users = new ArrayList<>();

        if (keys != null) {
            for (Object keyObj : keys) {
                String key = (String) keyObj;
                Object obj = redis.opsForValue().get(key);
                if (obj instanceof User user) {
                    users.add(user);
                }
            }
        }

        return users;
    }
}
