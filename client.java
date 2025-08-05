// Client.java

import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {
        try {
            // 1. সার্ভার এর সাথে কানেকশন করলাম
            Socket socket = new Socket("localhost", 1000);
            System.out.println("✅ server is connected!");

            // 2. Input & Output stream  c
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // 3. send response in server
            String userInput;
            while ((userInput = input.readLine()) != null) {
                out.println(userInput); // send server
                String response = in.readLine(); // get response
                System.out.println(response);
            }

            // 4. সবকিছু বন্ধ
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
