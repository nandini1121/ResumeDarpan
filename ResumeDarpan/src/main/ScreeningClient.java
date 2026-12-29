package main;

import java.net.*;
import java.io.*;

public class ScreeningClient {

    public static String screen(String resumeText)
            throws Exception {

    	try (Socket socket = new Socket("localhost", 5055);

             ObjectOutputStream output =
                 new ObjectOutputStream(
                     socket.getOutputStream())) {

            socket.setSoTimeout(10000);

            output.writeObject(resumeText);
            output.flush();

            try (ObjectInputStream input =
                    new ObjectInputStream(
                        socket.getInputStream())) {

                return (String) input.readObject();
            }
        }
    }
}