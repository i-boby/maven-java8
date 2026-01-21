package com.mycompany.app;

import java.util.Base64;

/**
 * Encoding utilities migrated from JAXB's DatatypeConverter.
 * This class now uses java.util.Base64 and custom hex implementation
 * to replace javax.xml.bind which was removed in Java 11.
 */
public class LegacyEncoder {
    
    public static String encodeBase64(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }
    
    public static byte[] decodeBase64(String encoded) {
        return Base64.getDecoder().decode(encoded);
    }
    
    public static String encodeHex(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
    
    public static byte[] decodeHex(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                                 + Character.digit(hex.charAt(i+1), 16));
        }
        return data;
    }
    
    public static void main(String[] args) {
        String original = "Hello, Java 8!";
        
        // Base64 encoding/decoding
        String base64 = encodeBase64(original.getBytes());
        System.out.println("Base64: " + base64);
        System.out.println("Decoded: " + new String(decodeBase64(base64)));
        
        // Hex encoding/decoding
        String hex = encodeHex(original.getBytes());
        System.out.println("Hex: " + hex);
        System.out.println("Decoded: " + new String(decodeHex(hex)));
    }
}
