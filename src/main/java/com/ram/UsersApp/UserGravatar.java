package com.ram.UsersApp;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class UserGravatar {
    public static String getGravatarUrlFromEmail(String email){
        return String.format("https://www.gravatar.com/avatar/%s?d=wavatar", md5Hex(email));
    }

    private static String hex(byte[] array) {
        if (array == null) {
            return ""; // Or handle/throw exception based on your needs
        }
        return HexFormat.of().formatHex(array);
    }

    private static String md5Hex(String message){
        try{
            MessageDigest md = MessageDigest.getInstance("MD5");
            return hex(md.digest(message.getBytes("CP1252")));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e){

        }

        return "23bb62a7d0ca63c9a804908e57bf6bd4";
    }
}
