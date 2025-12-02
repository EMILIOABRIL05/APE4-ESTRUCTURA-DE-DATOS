import java.util.*;

public class SocialGraph {
    private Map<Integer, User> users;

    public SocialGraph() {
        this.users = new HashMap<>();
    }

    // PARTE A: REPRESENTACIÓN DEL GRAFO

    public Map<Integer, User> getUsers() {
        return new HashMap<>(users);
    }

    public User getUserById(int userId) {
        return users.get(userId);
    }

    public boolean userExists(int userId) {
        return users.containsKey(userId);
    }

    // PARTE B: OPERACIONES BÁSICAS

    public void addUser(User user) {
        if (user != null && !users.containsKey(user.getId())) {
            users.put(user.getId(), user);
        }
    }

    public void removeUser(int userId) {
        if (users.containsKey(userId)) {
            User userToRemove = users.get(userId);

            for (User otherUser : users.values()) {
                otherUser.removeFriend(userToRemove);
            }

            users.remove(userId);
        }
    }

    public void addFriendship(int user1Id, int user2Id) {
        User user1 = users.get(user1Id);
        User user2 = users.get(user2Id);

        if (user1 != null && user2 != null) {
            user1.addFriend(user2);
            user2.addFriend(user1);
        }
    }

    public void removeFriendship(int user1Id, int user2Id) {
        User user1 = users.get(user1Id);
        User user2 = users.get(user2Id);

        if (user1 != null && user2 != null) {
            user1.removeFriend(user2);
            user2.removeFriend(user1);
        }
    }

    //PARTE C: RECORRIDOS DEL GRAFO

    public void BFS(int startUserId) {
        User startUser = users.get(startUserId);
        if (startUser == null) {
            System.out.println("Usuario no encontrado");
            return;
        }

        Set<User> visited = new HashSet<>();
        Queue<User> queue = new LinkedList<>();
        Map<User, Integer> levels = new HashMap<>();

        queue.add(startUser);
        visited.add(startUser);
        levels.put(startUser, 0);

        System.out.println("=== RECORRIDO BFS desde " + startUser.getName() + " ===");

        while (!queue.isEmpty()) {
            User current = queue.poll();
            int currentLevel = levels.get(current);

            System.out.println("Nivel " + currentLevel + ": " + current.getName());

            for (User friend : current.getFriends()) {
                if (!visited.contains(friend)) {
                    visited.add(friend);
                    levels.put(friend, currentLevel + 1);
                    queue.add(friend);
                }
            }
        }
        System.out.println("Total de usuarios alcanzados: " + visited.size());
    }

    public void DFS(int startUserId) {
        User startUser = users.get(startUserId);
        if (startUser == null) {
            System.out.println("Usuario no encontrado");
            return;
        }

        Set<User> visited = new HashSet<>();
        System.out.println("=== RECORRIDO DFS desde " + startUser.getName() + " ===");
        DFSRecursive(startUser, visited, 0);
        System.out.println("Total de usuarios explorados: " + visited.size());
    }

    private void DFSRecursive(User current, Set<User> visited, int depth) {
        visited.add(current);

        // Sangría
        String indent = "  ".repeat(depth);
        System.out.println(indent + "Profundidad " + depth + ": " + current.getName());

        for (User friend : current.getFriends()) {
            if (!visited.contains(friend)) {
                DFSRecursive(friend, visited, depth + 1);
            }
        }
    }

    private void DFSRecursive(User current, Set<User> visited) {
        visited.add(current);
        System.out.println(current);

        for (User friend : current.getFriends()) {
            if (!visited.contains(friend)) {
                DFSRecursive(friend, visited);
            }
        }
    }

    public List<Integer> shortestPath(int user1Id, int user2Id) {
        User start = users.get(user1Id);
        User end = users.get(user2Id);

        if (start == null || end == null) return new ArrayList<>();

        Map<User, User> previous = new HashMap<>();
        Queue<User> queue = new LinkedList<>();
        Set<User> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);
        previous.put(start, null);

        while (!queue.isEmpty()) {
            User current = queue.poll();

            if (current.equals(end)) {
                return reconstructPath(previous, end);
            }

            for (User friend : current.getFriends()) {
                if (!visited.contains(friend)) {
                    visited.add(friend);
                    previous.put(friend, current);
                    queue.add(friend);
                }
            }
        }

        return new ArrayList<>();
    }

    private List<Integer> reconstructPath(Map<User, User> previous, User end) {
        List<Integer> path = new ArrayList<>();
        User current = end;

        while (current != null) {
            path.add(0, current.getId());
            current = previous.get(current);
        }

        return path;
    }

    //PARTE D: ANÁLISIS SOCIAL

    public List<User> findMutualFriends(int user1Id, int user2Id) {
        User user1 = users.get(user1Id);
        User user2 = users.get(user2Id);

        if (user1 == null || user2 == null) return new ArrayList<>();

        List<User> mutualFriends = new ArrayList<>();
        Set<User> user1Friends = new HashSet<>(user1.getFriends());

        for (User friend : user2.getFriends()) {
            if (user1Friends.contains(friend) && !friend.equals(user1) && !friend.equals(user2)) {
                mutualFriends.add(friend);
            }
        }

        return mutualFriends;
    }

    public List<User> suggestFriends(int userId) {
        User user = users.get(userId);
        if (user == null) return new ArrayList<>();

        Map<User, Integer> suggestionScores = new HashMap<>();
        Set<User> currentFriends = new HashSet<>(user.getFriends());

        // Analizar amigos de amigos
        for (User friend : user.getFriends()) {
            for (User friendOfFriend : friend.getFriends()) {
                if (!friendOfFriend.equals(user) && !currentFriends.contains(friendOfFriend)) {
                    suggestionScores.put(friendOfFriend,
                            suggestionScores.getOrDefault(friendOfFriend, 0) + 1);
                }
            }
        }

        // Ordenar por más amigos en común primero
        List<User> suggestions = new ArrayList<>(suggestionScores.keySet());
        suggestions.sort((u1, u2) ->
                suggestionScores.get(u2) - suggestionScores.get(u1));

        return suggestions;
    }

    public List<List<User>> detectCommunities() {
        List<List<User>> communities = new ArrayList<>();
        Set<User> visited = new HashSet<>();

        for (User user : users.values()) {
            if (!visited.contains(user)) {
                List<User> community = new ArrayList<>();
                DFSCommunity(user, visited, community);
                communities.add(community);
            }
        }

        return communities;
    }

    private void DFSCommunity(User current, Set<User> visited, List<User> community) {
        visited.add(current);
        community.add(current);

        for (User friend : current.getFriends()) {
            if (!visited.contains(friend)) {
                DFSCommunity(friend, visited, community);
            }
        }
    }

    //PARTE E: AVANZADOS

    public User mostInfluentialUser() {
        User mostInfluential = null;
        int maxFriends = -1;

        for (User user : users.values()) {
            if (user.getFriendCount() > maxFriends) {
                maxFriends = user.getFriendCount();
                mostInfluential = user;
            }
        }

        return mostInfluential;
    }

    public int getUserCount() {
        return users.size();
    }

    public int getTotalFriendships() {
        int total = 0;
        for (User user : users.values()) {
            total += user.getFriendCount();
        }
        return total / 2;
    }
}