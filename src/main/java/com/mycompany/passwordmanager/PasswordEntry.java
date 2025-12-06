/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passwordmanager;

/**
 *
 * @author pc-le
 */
public class PasswordEntry {
    
    private String encryptedPassword; // Base64
    private String iv;                // Base64
    private String salt;              // Base64

    public PasswordEntry(String encryptedPassword, String iv, String salt) {
        this.encryptedPassword = encryptedPassword;
        this.iv = iv;
        this.salt = salt;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public String getIv() {
        return iv;
    }

    public String getSalt() {
        return salt;
    }

    public void setEncryptedPassword(String encryptedPassword) {
        this.encryptedPassword = encryptedPassword;
    }

    public void setIv(String iv) {
        this.iv = iv;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }
}


