package com.mycompany.app;

import sun.misc.BASE64Encoder;
import sun.misc.BASE64Decoder;

/**
 * Legacy encoding utilities using deprecated Java 8 internal APIs.
 * These will fail to compile in Java 11+ as sun.misc.* classes are inaccessible.
 */
public class LegacyEncoder {
    
    private static final BASE64Encoder encoder = new BASE64Encoder();
    private static final BASE64Decoder decoder = new BASE64Decoder();
    
    public static String encode(byte[] data) {
        return encoder.encode(data);
    }
    
    public static byte[] decode(String encoded) throws Exception {
        return decoder.decodeBuffer(encoded);
    }
    
    public static void main(String[] args) throws Exception {
        String original = "Hello, Java 8!";
        String encoded = encode(original.getBytes());
        System.out.println("Encoded: " + encoded);
        
        byte[] decoded = decode(encoded);
        System.out.println("Decoded: " + new String(decoded));
    }
}
