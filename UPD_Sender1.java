import java.io.*;
import java.net.*;

//*Робота з UDP на Java. Передайте за вказаним адресами текстовий файл

public class UPD_Sender1 {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress address = InetAddress.getByName("localhost");
            
            File file = new File("input.txt");
            byte[] data = new byte[(int) file.length()];
            
            FileInputStream in = new FileInputStream(file);
            in.read(data);
            in.close();
            
            DatagramPacket packet = new DatagramPacket(data, data.length, address, 5000);
            socket.send(packet);
            
            System.out.println("Файл відправлено");
            socket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}