package controller;

import dao.UserDAO;
import dao.UserDAOImpl;
import model.User;

public class AuthController {

    private UserDAO dao = new UserDAOImpl();

    public boolean register(String username, String password) {

        if (dao.exists(username)) {
            return false; // utilisateur existe déjà
        }

        dao.register(new User(username, password));
        return true;
    }

    public User login(String username, String password) {
        return dao.login(username, password);
    }
}