package com.api.infousersjob.query_jpa.repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.api.infousersjob.models.UsersModel;

public interface IUsersRepository extends JpaRepository<UsersModel, Long> {

    // Retorna todo los usuarios
    @Query("SELECT u FROM UsersModel u INNER JOIN FETCH u.salary")
    ArrayList<UsersModel> getUsers();

    // Retorna usuario por el id
    @Query("SELECT u FROM UsersModel u INNER JOIN FETCH u.salary WHERE u.id = :id")
    ArrayList<UsersModel> getUserById(@Param("id") Long id);

    // Retorna los usuarios por coincidencia del nombre
    @Query("SELECT u FROM UsersModel u INNER JOIN FETCH u.salary WHERE u.first_name LIKE %:name%")
    ArrayList<UsersModel> getUsersByName(@Param("name") String name);

    // Elimina el usuario por id
    @Modifying
    @Transactional
    @Query("DELETE FROM UsersModel WHERE id = :id")
    int deleteUserById(@Param("id") Long id);
}
