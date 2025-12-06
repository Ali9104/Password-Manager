/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passwordmanager;

/**
 *
 * @author pc-le
 */
public class EncryptionResult {
    public byte[] iv;
    public byte[] encryptedData;

    public EncryptionResult(byte[] iv, byte[] encryptedData) {
        this.iv = iv;
        this.encryptedData = encryptedData;
    }
}
