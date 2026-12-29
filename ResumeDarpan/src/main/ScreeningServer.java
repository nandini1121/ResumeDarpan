package main;

import java.net.*;
import java.io.*;


public class ScreeningServer {

    public static void main(String[] args) {

    	try (ServerSocket server = new ServerSocket(
    	        5055, 50, InetAddress.getLoopbackAddress())) {

            System.out.println("Screening Server started!");

            while (true) {

                try (Socket socket = server.accept();

                     ObjectInputStream input =
                         new ObjectInputStream(
                             socket.getInputStream());

                     ObjectOutputStream output =
                         new ObjectOutputStream(
                             socket.getOutputStream())) {

                    String resumeText =
                        (String) input.readObject();

                    String result =
                        ResumeScreening.screenResume(resumeText);

                    output.writeObject(result);
                    output.flush();

                    System.out.println(
                        "Resume screened successfully!");

                } catch (Exception e) {

                    System.out.println(e.getMessage());
                }
            }

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}