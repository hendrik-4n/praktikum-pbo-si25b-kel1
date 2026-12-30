/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Vaulthen
 */
public class UserSession {
    private static UserSession aktif;

    private final int idUser;
    private final String username;
    private final String nama;
    private final String role;

    private UserSession(int idUser, String username, String nama, String role) {
        this.idUser = idUser;
        this.username = username;
        this.nama = nama;
        this.role = role;
    }

    public static void mulai(int idUser, String username, String nama, String role) {
        aktif = new UserSession(idUser, username, nama, role);
    }

    public static UserSession getAktif() { return aktif; }
    public static void logout() { aktif = null; }

    public int getIdUser() { return idUser; }
    public String getUsername() { return username; }
    public String getNama() { return nama; }
    public String getRole() { return role; }
}
