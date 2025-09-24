package com.api.infousersjob.query_dao.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.infousersjob.models.SalariesModel;
import com.api.infousersjob.models.UsersModel;
import com.api.infousersjob.query_dao.factory.ConnectionFactory;

@Service
public class UsersDAO {

    // Retorna todo los usuarios
    @Transactional(readOnly = true)
    public ArrayList<UsersModel> getUsers() throws SQLException {
        ArrayList<UsersModel> users = new ArrayList<>();
        try (Connection connection = new ConnectionFactory().getConnection()) {
            final String QUERY = 
                   "SELECT u.id AS user_id, u.first_name, u.last_name, u.gender, u.address, u.city, u.phone, "
                 + "s.id AS salary_id, s.salary "
                 + "FROM users u "
                 + "INNER JOIN salaries s ON u.id = s.user_id ";
            PreparedStatement statement = connection.prepareStatement(QUERY);
            try (statement) {
                statement.executeQuery();
                final ResultSet resultSet = statement.getResultSet();
                try (resultSet) {
                    while (resultSet.next()) {
                        UsersModel user = new UsersModel();
                        user.setId(resultSet.getLong("user_id"));
                        user.setFirst_name(resultSet.getString("first_name"));
                        user.setLast_name(resultSet.getString("last_name"));
                        user.setGender(resultSet.getString("gender"));
                        user.setAddress(resultSet.getString("address"));
                        user.setCity(resultSet.getString("city"));
                        user.setPhone(resultSet.getLong("phone"));

                        SalariesModel salary = new SalariesModel();
                        salary.setId(resultSet.getLong("salary_id"));
                        salary.setSalary(resultSet.getDouble("salary"));
                        
                        user.setSalary(salary);

                        users.add(user);
                    }
                }
            }
            return users;
        }
    }

    // Retorna usuario por el id
    @Transactional(readOnly = true)
    public ArrayList<UsersModel> getUserById(long id) throws SQLException {
        ArrayList<UsersModel> users = new ArrayList<>();
        try (Connection connection = new ConnectionFactory().getConnection()) {
            final String QUERY = "SELECT * FROM users u INNER JOIN salaries s ON u.id = s.id WHERE u.id = ?";
            PreparedStatement statement = connection.prepareStatement(QUERY);
            try (statement) {
                statement.setLong(1, id);
                statement.execute();
                final ResultSet resultSet = statement.getResultSet();
                try (resultSet) {
                    while (resultSet.next()) {
                        UsersModel user = new UsersModel();

                        user.setId(resultSet.getLong("u.id"));
                        user.setFirst_name(resultSet.getString("first_name"));
                        user.setLast_name(resultSet.getString("last_name"));
                        user.setGender(resultSet.getString("gender"));
                        user.setAddress(resultSet.getString("address"));
                        user.setCity(resultSet.getString("city"));
                        user.setPhone(resultSet.getLong("phone"));

                        SalariesModel salary = new SalariesModel();
                        salary.setId(resultSet.getLong("s.id"));
                        salary.setSalary(resultSet.getDouble("salary"));
                        
                        user.setSalary(salary);

                        users.add(user);
                    }
                }
            }
            return users;
        }
    }

    // Retorna los usuarios por coincidencia del nombre
    @Transactional(readOnly = true)
    public ArrayList<UsersModel> getUsersByName(String name) throws SQLException {
        ArrayList<UsersModel> users = new ArrayList<>();
        try (Connection connection = new ConnectionFactory().getConnection()) {
            final String QUERY = "SELECT * FROM users u INNER JOIN salaries s ON u.id = s.id WHERE u.first_name LIKE ?";
            PreparedStatement statement = connection.prepareStatement(QUERY);
            try (statement) {
                statement.setString(1, "%" + name + "%");
                statement.execute();
                final ResultSet resultSet = statement.getResultSet();
                try (resultSet) {
                    while (resultSet.next()) {
                        UsersModel user = new UsersModel();

                        user.setId(resultSet.getLong("u.id"));
                        user.setFirst_name(resultSet.getString("first_name"));
                        user.setLast_name(resultSet.getString("last_name"));
                        user.setGender(resultSet.getString("gender"));
                        user.setAddress(resultSet.getString("address"));
                        user.setCity(resultSet.getString("city"));
                        user.setPhone(resultSet.getLong("phone"));

                        SalariesModel salary = new SalariesModel();
                        salary.setId(resultSet.getLong("s.id"));
                        salary.setSalary(resultSet.getDouble("salary"));
                        
                        user.setSalary(salary);

                        users.add(user);
                    }
                }
            }
            return users;
        }
    }

    // Guarda un nuevo usuario en ambas tablas
    @Transactional
    public int saveUser(
        String first_name, String last_name, String gender, String address, String city, Long phone, Long salary)
            throws SQLException {
        int row = 0;
        Long idGen = null;
        try (Connection connection = new ConnectionFactory().getConnection()) {
            connection.setAutoCommit(false);
            final String QUERY1 = "INSERT INTO users (first_name, last_name, gender, address, city, phone) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement1 = connection.prepareStatement(QUERY1 ,PreparedStatement.RETURN_GENERATED_KEYS);
            try (statement1) {
                statement1.setString(1, first_name);
                statement1.setString(2, last_name);
                statement1.setString(3, gender);
                statement1.setString(4, address);
                statement1.setString(5, city);
                statement1.setLong(6, phone);
                row = statement1.executeUpdate();

                final ResultSet resultSet = statement1.getGeneratedKeys();
                
                try (resultSet) {
                    if(resultSet.next()) {
                        idGen = resultSet.getLong(1);
                    }
                }
            }

            final String QUERY2 = "INSERT INTO salaries (salary, user_id) VALUES (?, ?)";
            PreparedStatement statement2 = connection.prepareStatement(QUERY2);
            try(statement2) {
                statement2.setLong(1, salary);
                statement2.setLong(2, idGen);
                row += statement2.executeUpdate();
            }
            connection.commit();
            return row;
        }
    }

    // Actualiza los datos del usuario en ambas tablas
    @Transactional
    public int updateUser(
        Long id, String first_name, String last_name, String gender, String address, String city, Long phone, Long salary) 
        throws SQLException {
        try (Connection connection = new ConnectionFactory().getConnection()) {
            final String QUERY = "UPDATE users u JOIN salaries s ON u.id = s.id SET u.first_name = ?, u.last_name = ?, u.gender = ?, u.address = ?, u.city = ?, u.phone = ?, s.salary = ? WHERE u.id = ?";

            PreparedStatement statement = connection.prepareStatement(QUERY);
            try (statement) {
                statement.setString(1, first_name);
                statement.setString(2, last_name);
                statement.setString(3, gender);
                statement.setString(4, address);
                statement.setString(5, city);
                statement.setLong(6, phone);
                statement.setLong(7, salary);
                statement.setLong(8, id);

                int row = statement.executeUpdate();

                return row;
            }
        }
    }

    // Elimina el usuario por id
    @Transactional
    public int deleteUserById(Long id) throws SQLException {
        try (Connection connection = new ConnectionFactory().getConnection()) {
            final String QUERY = "DELETE FROM users WHERE id = ?";

            PreparedStatement statement = connection.prepareStatement(QUERY);
            try (statement) {
                statement.setLong(1, id);

                int row = statement.executeUpdate();

                return row;
            }
        }
    }
}