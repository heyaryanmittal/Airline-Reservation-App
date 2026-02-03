package com.airline.util;

import java.io.InputStream;
import java.net.Socket;

public class ServiceDetector {
    public static void main(String[] args) {
        String host = "mysql-27be03b4-airliners-b268.e.aivencloud.com";
        int port = 19621;

        System.out.println("Probing " + host + ":" + port + "...");

        try (Socket socket = new Socket(host, port)) {
            socket.setSoTimeout(2000); // 2 seconds timeout
            InputStream in = socket.getInputStream();

            System.out.println("Connected. Waiting for server greeting...");

            byte[] header = new byte[5];
            int bytesRead = in.read(header);

            if (bytesRead > 0) {
                System.out.print("Received bytes: ");
                for (int i = 0; i < bytesRead; i++) {
                    System.out.printf("%02X ", header[i]);
                }
                System.out.println();
                if (bytesRead >= 5) {
                    System.out.println("Packet Num: " + header[3]);
                    System.out.println("Protocol Ver: " + header[4]);
                }
            } else {
                System.out.println("Server closed immediately.");
            }
        } catch (java.net.SocketTimeoutException e) {
            System.out.println("Timeout! Server sent nothing.");
            System.out.println("This suggests the server is waiting for us to speak first (Like PostgreSQL).");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
