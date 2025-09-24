
package com.api.infousersjob.query_jpa.services;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.api.infousersjob.models.UsersModel;
import com.api.infousersjob.query_jpa.repository.IUsersRepository;

@Service
public class UsersService {
    
    private final IUsersRepository usersRepository;

    public UsersService(IUsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    // Retorna todo los usuarios
    public ArrayList<UsersModel> getUsers() {
        return usersRepository.getUsers();
    }

    // Retorna usuario por el id
    public ArrayList<UsersModel> getUserById(Long id) { 
        return usersRepository.getUserById(id);
    }

    // Retorna los usuarios por coincidencia del nombre
    public ArrayList<UsersModel> getUsersByName(String name) {
        return usersRepository.getUsersByName(name);
    }

    // Elimina el usuario por id
    public int deleteUserById(Long id) {
        return usersRepository.deleteUserById(id);
    }
}