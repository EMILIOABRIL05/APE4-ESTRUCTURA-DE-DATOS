import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private int id;
    private String name;
    private List<User> friends;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.friends = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<User> getFriends() {
        return new ArrayList<>(friends);
    }

    public void addFriend(User friend) {
        if (friend != null && !friends.contains(friend) && !this.equals(friend)) {
            friends.add(friend);
        }
    }

    public void removeFriend(User friend) {
        if (friend != null) {
            friends.remove(friend);
        }
    }

    public boolean isFriendWith(User user) {
        return friends.contains(user);
    }

    public int getFriendCount() {
        return friends.size();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return id == user.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', friends=" + getFriendCount() + "}";
    }
}