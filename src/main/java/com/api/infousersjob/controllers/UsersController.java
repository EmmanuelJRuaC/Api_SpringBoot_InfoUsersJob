package com.api.infousersjob.controllers;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.infousersjob.models.UsersModel;
import com.api.infousersjob.query_dao.dao.UsersDAO;
import com.api.infousersjob.query_jpa.services.UsersService;

@RestController
@RequestMapping("/users")
public class UsersController {
    
    @Autowired
    private UsersDAO usersDAO;

    @Autowired
    private UsersService usersService;

    // =================
    // Metodos: GET
    // =================

    // Metodo para obtener toda la lista de usuarios (DAO)
    @GetMapping("/getusers/dao")
    public ResponseEntity<?> getUsers_dao() throws SQLException {
        ArrayList<UsersModel> users = usersDAO.getUsers();

        if (users.isEmpty()) {
            return ResponseEntity.
                status(HttpStatus.NOT_FOUND).
                body(Map.of("Mensaje", "¡No se encontraron usuarios!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.ok(users); // Retornamos todos los usuarios
    }

    // Metodo para obtener toda la lista de usuarios (JPA)
    @GetMapping("/getusers/jpa")
    public ResponseEntity<?> getUsers_jpa() throws SQLException {
        ArrayList<UsersModel> users = usersService.getUsers();

        if (users.isEmpty()) {
            return ResponseEntity.
                status(HttpStatus.NOT_FOUND).
                body(Map.of("Mensaje", "¡No se encontraron usuarios!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.ok(users); // Retornamos todos los usuarios
    }

    // Metodo para obtener un solo usuario por su id (DAO)
    @GetMapping("/getuserbyid/dao/{id}")
    public ResponseEntity<?> getUserById_dao(@PathVariable Long id) throws SQLException {
        ArrayList<UsersModel> user = new ArrayList<>();
        user.addAll(usersDAO.getUserById(id));

        if (user.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("Mensaje", "¡Usuario no encontrado!")); // Mostramos el mensaje en formato JSON
        }
        
        return ResponseEntity.ok(user); // Retornamos el usuario
    }

    // Metodo para obtener un solo usuario por su id (JPA)
    @GetMapping("/getuserbyid/jpa/{id}")
    public ResponseEntity<?> getUserById_jpa(@PathVariable Long id) throws SQLException {
        ArrayList<UsersModel> user = new ArrayList<>();
        user.addAll(usersDAO.getUserById(id));

        if (user.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("Mensaje", "¡Usuario no encontrado!")); // Mostramos el mensaje en formato JSON
        }
        
        return ResponseEntity.ok(user); // Retornamos el usuario
    }

    // Metodo para obtener los usuarios que coincidan los caracteres en su nombre (DAO)
    @GetMapping("/getusersbyname/dao/{name}")
    public ResponseEntity<?> getUsersByName_dao(@PathVariable String name) throws SQLException {
        ArrayList<UsersModel> users = usersDAO.getUsersByName(name);

        if (users.isEmpty()) {
            return ResponseEntity.
                status(HttpStatus.NOT_FOUND).
                body(Map.of("Mensaje", "¡No se encontraron usuarios!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.ok(users); // Retornamos todos los usuarios o usuario
    }

    // Metodo para obtener los usuarios que coincidan los caracteres en su nombre (JPA)
    @GetMapping("/getusersbyname/jpa/{name}")
    public ResponseEntity<?> getUsersByName_jpa(@PathVariable String name) throws SQLException {
        ArrayList<UsersModel> users = usersService.getUsersByName(name);

        if (users.isEmpty()) {
            return ResponseEntity.
                status(HttpStatus.NOT_FOUND).
                body(Map.of("Mensaje", "¡No se encontraron usuarios!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.ok(users);  // Retornamos todos los usuarios o usuario
    }


    // =================
    // Metodos: POST
    // =================

    // Metodo para guardar un nuevo usuario (Formato URL) (DAO)
    @PostMapping("/saveuserurl/dao")
    public ResponseEntity<?> saveUser_dao(
        @RequestParam String first_name,
        @RequestParam String last_name,
        @RequestParam String gender,
        @RequestParam String address,
        @RequestParam String city,
        @RequestParam Long phone,
        @RequestParam Long salary) throws SQLException {

        int row = usersDAO.saveUser(first_name, last_name, gender, address, city, phone, salary);

        if (row > 1) {
            return ResponseEntity.
            status(HttpStatus.CREATED).
            body(Map.of("Mensaje:", "¡Usuario creado con exito!")); // Mostramos el mensaje en formato JSON
        }   
        return null;        
    }


    // =================
    // Metodos: PUT
    // =================

    // Metodo para actualizar un usuario (Formato URL) (DAO)
    @PutMapping("/updateuserurl/dao")
    public ResponseEntity<?> updateUser_dao(
        @RequestParam Long id, 
        @RequestParam String first_name,
        @RequestParam String last_name,
        @RequestParam String gender,
        @RequestParam String address,
        @RequestParam String city,
        @RequestParam Long phone,
        @RequestParam Long salary) throws SQLException {
        
        int row = usersDAO.updateUser(
                id,
                first_name,
                last_name,
                gender,
                address,
                city,
                phone,
                salary
            );

        if (row > 0) {
            return ResponseEntity.
            ok().
            body(Map.of("Mensaje:", "¡Usuario actualizado con exito!")); // Mostramos el mensaje en formato JSON
        }

        return null;
    }

    // =================
    // Metodos: DELETE
    // =================

    // Metodo para eliminar usuarios por id (DAO)
    @DeleteMapping("/deleteuserbyid/dao/{id}")
    public ResponseEntity<?> deleteUserById_dao(@PathVariable Long id) throws SQLException {
        int row = usersDAO.deleteUserById(id);

        if (row > 0) {
            return ResponseEntity.
            ok().
            body(Map.of("Mensaje:", "¡Usuario eliminado con exito!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.
            status(HttpStatus.NOT_FOUND).
            body(Map.of("Error:", "¡Usuario no encontrado!")); // Mostramos el mensaje en formato JSON
    }

    // Metodo para eliminar usuarios por id (JPA)
    @DeleteMapping("/deleteuserbyid/jpa/{id}")
    public ResponseEntity<?> deleteUserById_jpa(@PathVariable Long id) throws SQLException {
        int row = usersService.deleteUserById(id);

        if (row > 0) {
            return ResponseEntity.
            ok().
            body(Map.of("Mensaje:", "¡Usuario eliminado con exito!")); // Mostramos el mensaje en formato JSON
        }

        return ResponseEntity.
            status(HttpStatus.NOT_FOUND).
            body(Map.of("Error:", "¡Usuario no encontrado!")); // Mostramos el mensaje en formato JSON
    }
}