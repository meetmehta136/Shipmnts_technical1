package com.interview.api.service;

import com.interview.api.model.Users;
import com.interview.api.repository.Userrepo;
import org.springframework.stereotype.Service;

@Service
public class UserServices {

    private final Userrepo userrepo;

    public UserServices(Userrepo userrepo) {
        this.userrepo = userrepo;
    }

    public Users connect(Long id){
        return userrepo.getReferenceById(id);

    }
    public Users createUser(Users user){
        return userrepo.save(user);
    }

    public Users getUserById(Long id) {
        return userrepo.getById(id);
    }

    public Users updateUser(Users user,Long id){
        return userrepo.save(user);
    }
}
