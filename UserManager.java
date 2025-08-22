import java.util.ArrayList;

public class UserManager {
    private ArrayList<User> users;

    public UserManager() {
        users = new ArrayList<>();
    }

    public boolean registerUser(String username, String password) {
        if (getUser(username) != null) {
            return false;
        }
        users.add(new User(username, password));
        return true;
    }

    public User loginUser(String username, String password) {
        User user = getUser(username);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

    private User getUser(String username) {
        for (User u : users) {
            if (u.username.equals(username)) {
                return u;
            }
        }
        return null;
    }

    public void saveUsers() {
        // Optional persistence
    }
}
