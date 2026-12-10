package org.example.login.service;
import org.example.login.dto.RegisterRequest;
import org.example.login.model.User;

public interface LoginServiceInterface {

    User RegisterUser(RegisterRequest Request);

}
