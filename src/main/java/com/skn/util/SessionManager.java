package com.skn.util;

import com.skn.model.Pengguna;

public class SessionManager {
    private static Pengguna currentUser;

    private SessionManager() {
    }

    public static void setCurrentUser(Pengguna user) {
        currentUser = user;
    }

    public static Pengguna getCurrentUser() {
        return currentUser;
    }

    public static void clear() {
        currentUser = null;
    }
}
