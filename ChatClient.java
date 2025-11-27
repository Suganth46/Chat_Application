import java.net.*;
import java.io.*;
import java.util.*;
public class ChatClient {
    public static void main(String[] args) {
    final Socket clientSocket;
    final BufferedReader in;
    final PrintWriter out;
    final Scanner input = new Scanner(System.in);
    try

    {
        clientSocket = new Socket("127.0.0.1", 5000);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        out = new PrintWriter(clientSocket.getOutputStream());

        Thread sendThread = new Thread(new Runnable() {
            String msg;

            @Override
            public void run() {
                while (true) {
                    msg = input.nextLine();
                    out.println(msg);
                    out.flush();
                }
            }
        });
        sendThread.start();

        Thread recieveThread = new Thread(new Runnable() {
            String msg;

            @Override
            public void run() {
                try {
                    msg = in.readLine();
                    while (msg != null) {
                        System.out.println("Server " + msg);
                        msg = in.readLine();
                    }
                    System.out.println("Connection Disconnected");
                    clientSocket.close();
                    in.close();
                    out.close();
                    input.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        recieveThread.start();
    } catch (java.lang.Exception e) {
        e.printStackTrace();
    }
}
}