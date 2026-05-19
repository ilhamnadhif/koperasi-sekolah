package koperasi.sekolah.model;

public class User {
    private int idUser;
    private String username;
    private String password;
    private String role;
    private String statusUser;

    public User() {}

    public User(int idUser, String username, String password, String role, String statusUser) {
        this.idUser = idUser;
        this.username = username;
        this.password = password;
        this.role = role;
        this.statusUser = statusUser;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStatusUser() { return statusUser; }
    public void setStatusUser(String statusUser) { this.statusUser = statusUser; }

    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}
