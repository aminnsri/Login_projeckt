package org.example.login.controller;

import lombok.RequiredArgsConstructor;
import org.example.login.model.User;
import org.example.login.repository.LoginRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class book
{
    private final LoginRepository loginrep;
@GetMapping("/showall")
public List<User> showAll()
{
    return loginrep.findAll();

}
}
