package ticket_booking.services;

import ticket_booking.entities.User;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserBookingService {

    private User user;
    private List<User> userList;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final String USERS_PATH = "../localDb/users.json";

    public UserBookingService(User user1) {
        this.user = user1;

        File users = new File(USERS_PATH);

        try {
            if (users.exists()) {
                userList = OBJECT_MAPPER.readValue(
                        users,
                        new TypeReference<List<User>>() {}
                );
            } else {
                userList = new ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
            userList = new ArrayList<>();
        }
    }

    // ✅ SIGN UP
    public Boolean signUp(User user) {

        // check if user already exists (by email)
        for (User u : userList) {
            if (u.getEmail().equals(user.getEmail())) {
                return Boolean.FALSE;
            }
        }

        try {
            userList.add(user);
            saveUserListToFile();
            return Boolean.TRUE;

        } catch (Exception e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    // ✅ SAVE USERS TO JSON
    private void saveUserListToFile() throws Exception {
        File users = new File(USERS_PATH);
        OBJECT_MAPPER.writeValue(users, userList);
    }
}