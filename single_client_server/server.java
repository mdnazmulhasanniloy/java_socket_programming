import java.io.*; 
import java.net.*;

public class server {

    public static void main(String[] args){
      try {
        // create server
          ServerSocket serverSocket = new ServerSocket(1000);
            System.out.println("server is running url: " + "http://localhost:1000");
            // connect client
            Socket socket = serverSocket.accept();
                System.out.println("🎉 client is connected");
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);




            //read message

            String message;

            while((message = in.readLine()) != null){
                System.out.println("client message: " + message);
                out.println("👨‍🏫 server sayed:" + message.toUpperCase());
            }

            // clone the server
            socket.close();
            serverSocket.close();
      } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
      }
    }
}