package com.skn.model;

public class Pengguna {
    private int idPengguna;
    private String username;
    private String passwordHash;
    private String namaLengkap;
    private String role;
    private boolean statusAktif;

    public Pengguna() {
    }

    public Pengguna(int idPengguna, String username, String namaLengkap, String role, boolean statusAktif) {
        this.idPengguna = idPengguna;
        this.username = username;
        this.namaLengkap = namaLengkap;
        this.role = role;
        this.statusAktif = statusAktif;
    }

    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(boolean statusAktif) {
        this.statusAktif = statusAktif;
    }
}
