import java.net.*;
import java.io.*;

public class Lab2F {
    public static void main(String[] args) {
        try {
            // Original string with spaces, symbols, and non-ASCII character (é)
            String text = "This string has spaces & é symbols";

            // Encode the string using UTF-8
            String enc = URLEncoder.encode(text, "UTF-8");

            // Decode the string back to original
            String dec = URLDecoder.decode(enc, "UTF-8");

            // Print results
            System.out.println("Original : " + text);
            System.out.println("Encoded  : " + enc);
            System.out.println("Decoded  : " + dec);

        } catch (UnsupportedEncodingException e) {
            System.out.println("Encoding error: " + e.getMessage());
        }
    }
}

