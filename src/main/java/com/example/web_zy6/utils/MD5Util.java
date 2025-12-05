package com.example.web_zy6.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Util {
    public static String encrypt(String plainText) {
        if (plainText == null || plainText.length() == 0) {
            return null;
        }
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(plainText.getBytes());
            byte[] secretBytes = md.digest();
            StringBuilder result = new StringBuilder();
            for (byte b : secretBytes) {
                int val = b & 0xff;
                String hex = Integer.toHexString(val);
                if (hex.length() == 1) {
                    result.append("0");
                }
                result.append(hex);
            }
            return result.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }
}
