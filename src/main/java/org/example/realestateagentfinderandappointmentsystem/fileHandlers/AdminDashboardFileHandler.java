package org.example.realestateagentfinderandappointmentsystem.fileHandlers;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class AdminDashboardFileHandler {
    public static HashMap<String, String> adminSession(String email, String password) {
        File file = new File("D:\\Lab Submissions\\Y1S2\\OOP Projects\\RealStateAgentFinderSystem\\src\\app-data\\admins.txt");
        HashMap<String, String> adminDetails = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts[2].equals(email) && parts[3].equals(password)) {
                    adminDetails.put("id", parts[0]);
                    adminDetails.put("name", parts[1]);
                    adminDetails.put("role", parts[5]);
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
        return adminDetails;
    }
}

