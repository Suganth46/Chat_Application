import java.net.*;
import java.io.*;
import java.util.*;
public class ChatServer {
    public static void main(String[] args) {
        final ServerSocket serverSocket;
        final Socket clientSocket;
        final BufferedReader in;
        final PrintWriter out;
        final Scanner input = new Scanner(System.in);
        try {
            serverSocket = new ServerSocket(5000);
            clientSocket= serverSocket.accept();
            System.out.println("Connected to the server");
            out=new PrintWriter(clientSocket.getOutputStream());
            in= new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            Thread sender=new Thread(new Runnable() {
                String msg;
                @Override
                public void run() {
                    while (true){
                        msg=input.nextLine();
                        out.println(msg);
                        out.flush();
                    }
                }
            });
            sender.start();

            Thread receiver=new Thread(new Runnable() {
                String msg;
                @Override
                public void run() {
                    try {
                        msg = in.readLine();
                        while (msg != null) {
                            System.out.println("Client : " + msg);
                            msg = in.readLine();
                        }
                        System.out.println("disconnected");
                        out.close();
                        serverSocket.close();
                        clientSocket.close();
                    } catch (java.lang.Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            receiver.start();
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }
}