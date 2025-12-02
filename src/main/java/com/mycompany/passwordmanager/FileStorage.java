/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passwordmanager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;


/**
 *
 * @author pc-le
 */
public class FileStorage {
    public static Map<String, PasswordEntry> load(String filePath){
        try (FileReader read=new FileReader(filePath)){
            Gson gson=new Gson();
          Type type = new TypeToken<Map<String, PasswordEntry>>() {}.getType();
          Map<String,PasswordEntry>data=gson.fromJson(read, type);
          if (data==null){
              return new HashMap<>();
          }
          return data;
         } catch (FileNotFoundException e) {
        return new HashMap<>();
    } catch (IOException e) {
        e.printStackTrace();
        return new HashMap<>();
    }
       
    }
    public static void save(String filePath, Map<String, PasswordEntry> data){
           try(FileWriter writer=new FileWriter(filePath) ){
            Gson gson=new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(data, writer);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
