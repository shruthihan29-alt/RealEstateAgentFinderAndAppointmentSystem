package org.example.realestateagentfinderandappointmentsystem.fileHandlers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class UserDashboardSessionHandler {
    public static HashMap<String, String> userSession(String email, String password) {
        File file = new File("D:\\Lab Submissions\\Y1S2\\OOP Projects\\RealStateAgentFinderSystem\\src\\app-data\\users.txt");
        HashMap<String, String> userDetails = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[2].equals(email) && parts[3].equals(password)) {
                    String userId = parts[0];
                    String name = parts[1];
                    String contactNumber = parts[4];

                    userDetails.put("id", userId);
                    userDetails.put("name", name);
                    userDetails.put("contact", contactNumber);
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
        return userDetails;
    }
}
