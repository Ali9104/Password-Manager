/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.passwordmanager;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;

/**
 *
 * @author pc-le
 */
public class PasswordManager {
    private Map<String, PasswordEntry> database;  
    private String filePath;  
    private String masterPassword;
    public PasswordManager(String masterPassword, String filePath) {
    this.masterPassword = masterPassword;
    this.filePath = filePath;
    this.database = FileStorage.load(filePath);
}
private byte[] generateSalt() {
    byte[] salt = new byte[16];
    new SecureRandom().nextBytes(salt);
    return salt;
}
 private byte[] decode(String base64) {
        return Base64.getDecoder().decode(base64);
    }
    private String encode(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }
        public void addPassword(String account, String password) throws Exception {
        // Steps:
        byte[]salt=generateSalt();
        
    var key = CryptoUtils.deriveKeyFromPassword(masterPassword, salt);

    // 3. Encrypt password using AES/GCM
    var result = CryptoUtils.encrypt(password, key);

    // 4. Convert iv, encryptedData, salt into Base64 Strings
    String ivBase64 = encode(result.iv);
    String encryptedBase64 = encode(result.encryptedData);
    String saltBase64 = encode(salt);

    // 5. Create PasswordEntry object
    PasswordEntry entry = new PasswordEntry(encryptedBase64, ivBase64, saltBase64);

    // 6. Put into database Map
    database.put(account, entry);

    // 7. Save using FileStorage.save()
    FileStorage.save(filePath, database);

    System.out.println("Mot de passe enregistré pour : " + account);
}
        public String getPassword(String account) throws Exception {

    // 1. Fetch the entry
    PasswordEntry entry = database.get(account);
    if (entry == null) {
        System.out.println("Aucun mot de passe trouvé pour : " + account);
        return null;
    }

    // 2. Decode Base64 → byte[]
    byte[] salt = decode(entry.getSalt());
    byte[] iv = decode(entry.getIv());
    byte[] encrypted = decode(entry.getEncryptedPassword());

    // 3. Derive AES key using PBKDF2 + salt
    var key = CryptoUtils.deriveKeyFromPassword(masterPassword, salt);

    // 4. Decrypt
    String decrypted = CryptoUtils.decrypt(encrypted, iv, key);

    // 5. Return decrypted password
    return decrypted;
}
public void deletePassword(String account) {
    if (database.containsKey(account)) {
        database.remove(account);
        FileStorage.save(filePath, database);
        System.out.println("Mot de passe supprimé pour : " + account);
    } else {
        System.out.println("Aucun compte trouvé avec ce nom.");
    }
}
public void listAccounts() {
    if (database.isEmpty()) {
        System.out.println("Aucun compte enregistré.");
        return;
    }

    System.out.println("Comptes enregistrés :");
    for (String account : database.keySet()) {
        System.out.println("- " + account);
    }
}

    }


  
    

