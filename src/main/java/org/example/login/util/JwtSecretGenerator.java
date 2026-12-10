package org.example.login.util;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.util.Base64;

public class JwtSecretGenerator {

    public static void main(String[] args) throws Exception {

        KeyGenerator key= KeyGenerator.getInstance("HmacSHA256");


        key.init( 256 ,new SecureRandom());

        SecretKey secretKey = key.generateKey();

        String encodedKey = Base64.getEncoder()
                .encodeToString(secretKey.getEncoded());

        System.out.println("JWT Secret Key: "+ encodedKey);
    }
}