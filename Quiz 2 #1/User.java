// Abstract class demonstrating ABSTRACTION
public abstract class User {
    private String username;
    private String userId;
    private String email;
    
    public User(String username, String userId, String email) {
        this.username = username;
        this.userId = userId;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public abstract void viewDashboard();
    
    public String getUserInfo() {
        return "User: " + username + " (ID: " + userId + ")";
    }
}
