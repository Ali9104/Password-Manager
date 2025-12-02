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
    private String encryptedPassword;
    private String iv;//for AES
    PasswordEntry(String e,String i){
        e=encryptedPassword;
        i=iv;   
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public String getIv() {
        return iv;
    }

    public void setEncryptedPassword(String encryptedPassword) {
        this.encryptedPassword = encryptedPassword;
    }

    public void setIv(String iv) {
        this.iv = iv;
    }
    
}
