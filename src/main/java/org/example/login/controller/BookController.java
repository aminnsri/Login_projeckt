package org.example.login.controller;
import lombok.RequiredArgsConstructor;
import org.example.login.model.User;
import org.example.login.repository.LoginRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class BookController
{
    private final LoginRepository loginrep;
@GetMapping("/showall")
public List<User> showAll()
{
    return loginrep.findAll();

}
 @GetMapping("/search_by_id/{id}")
    public User show_by_id(@PathVariable Long id){
    return loginrep.findById(id).orElseThrow(()->new RuntimeException("user not found"));

}


}

