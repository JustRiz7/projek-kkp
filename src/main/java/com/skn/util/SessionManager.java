package com.skn.util;

public class SessionManager {
    private static int idUser;
    private static String username;
    private static String namaLengkap;
    private static String role;

    public static void setSession(int id, String user, String nama, String userRole) {
        idUser = id;
        username = user;
        namaLengkap = nama;
        role = userRole;
    }

    public static void clearSession() {
        idUser = 0;
        username = null;
        namaLengkap = null;
        role = null;
    }

    public static int getIdUser() {
        return idUser;
    }

    public static String getUsername() {
        return username;
    }

    public static String getNamaLengkap() {
        return namaLengkap;
    }

    public static String getRole() {
        return role;
    }

    public static boolean isLoggedIn() {
        return idUser > 0;
    }
}
