package org.asserts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class Repository {

    private List<User> users = new ArrayList<>();

    public Repository() {
        users.add(new User("Alice", "alice@example.com"));
        users.add(new User("Bob", "bob@example.com"));
    }

    public Optional<User> findUserByEmail(String email) {
        Iterator<User> it = users.iterator();

        while (it.hasNext()) {
            User u = it.next();
            if (u.getEmail().equals(email)) {
                return Optional.of(u);
            }
        }

        return Optional.empty();
    }
}