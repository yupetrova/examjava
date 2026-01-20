import java.io.*;
import java.net.*;

public class UPD_Receiver1 {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(5000);
            System.out.println("Очікування файлу...");
            
            byte[] buffer = new byte[65535];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            
            socket.receive(packet);
            
            FileOutputStream out = new FileOutputStream("output.txt");
            out.write(packet.getData(), 0, packet.getLength());
            out.close();
            
            System.out.println("Файл отримано: output.txt");
            socket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
