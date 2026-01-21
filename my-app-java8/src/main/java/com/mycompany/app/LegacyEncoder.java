package com.mycompany.app;

import javax.xml.bind.DatatypeConverter;

/**
 * Encoding utilities using JAXB's DatatypeConverter.
 * This class uses javax.xml.bind which was:
 * - Part of JDK in Java 8
 * - Deprecated in Java 9  
 * - REMOVED in Java 11
 */
public class LegacyEncoder {
    
    public static String encodeBase64(byte[] data) {
        return DatatypeConverter.printBase64Binary(data);
    }
    
    public static byte[] decodeBase64(String encoded) {
        return DatatypeConverter.parseBase64Binary(encoded);
    }
    
    public static String encodeHex(byte[] data) {
        return DatatypeConverter.printHexBinary(data);
    }
    
    public static byte[] decodeHex(String hex) {
        return DatatypeConverter.parseHexBinary(hex);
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
