package koperasi.sekolah.service;

import koperasi.sekolah.dao.UserDAO;
import koperasi.sekolah.model.User;
import koperasi.sekolah.util.PasswordUtil;
import java.sql.SQLException;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    public User login(String username, String password, String role) throws SQLException {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username wajib diisi.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password wajib diisi.");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Role wajib dipilih.");
        }

        String hashedPassword = PasswordUtil.hash(password);
        User user = userDAO.login(username, hashedPassword, role);

        if (user == null) {
            throw new IllegalArgumentException("Username, password, atau role tidak sesuai.");
        }

        return user;
    }

    public boolean resetPassword(int idUser, String newPassword) throws SQLException {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new IllegalArgumentException("Password baru wajib diisi.");
        }
        return userDAO.resetPassword(idUser, PasswordUtil.hash(newPassword));
    }
}
