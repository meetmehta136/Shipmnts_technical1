package com.interview.api.controller;

import com.interview.api.model.Users;
import com.interview.api.repository.Userrepo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController

public class Usercontroller {
    private final Userrepo repo;

    public Usercontroller(Userrepo repo) {
        this.repo = repo;
    }

    @PostMapping("/users")
    public Users createUser(@Valid @RequestBody  Users user){
        return repo.save(user);
    }

    @GetMapping("/connect/{id}")
    public Users getUserById(@PathVariable Long id){
        return repo.getById(id);
    }

    @PutMapping("/connect/respond")
    public Users updateUser(@Valid @RequestBody Users superheated, @PathVariable Long id){
        Users existinguser = repo.getReferenceById(id);

        existinguser.setEmail(superheated.getEmail());
        existinguser.setName(superheated.getName());

        return repo.save(existinguser);

    }







}
