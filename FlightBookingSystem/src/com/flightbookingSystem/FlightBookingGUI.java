package com.flightbookingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FlightBookingGUI extends JFrame {

    private ArrayList<Passenger> passengers = new ArrayList<>();
    private ArrayList<Flight> flights = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();
    private int passengerIdCounter = 1;

    public FlightBookingGUI() {
        setTitle("Flight Booking System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("✈️ Flight Booking System", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 15));
        JButton btn1 = new JButton("Register Passenger");
        JButton btn2 = new JButton("View Flights");
        JButton btn3 = new JButton("Book Flight");
        JButton btn4 = new JButton("View Bookings");
        JButton btn5 = new JButton("Search Flights");
        JButton btn6 = new JButton("Exit");

        panel.add(btn1); panel.add(btn2);
        panel.add(btn3); panel.add(btn4);
        panel.add(btn5); panel.add(btn6);
        add(panel, BorderLayout.CENTER);

        // Sample flight data
        flights.add(new Flight("AI101", "Chennai", "Delhi", 3500));
        flights.add(new Flight("EK505", "Mumbai", "Dubai", 8500));
        flights.add(new Flight("ING202", "Pune", "Kolkata", 4500));

        // Button actions
        btn1.addActionListener(e -> registerPassenger());
        btn2.addActionListener(e -> viewFlights());
        btn3.addActionListener(e -> bookFlight());
        btn4.addActionListener(e -> viewBookings());
        btn5.addActionListener(e -> searchFlights());
        btn6.addActionListener(e -> System.exit(0));
    }

 

    private void registerPassenger() {
        String name = JOptionPane.showInputDialog("Enter passenger name:");
        String contact = JOptionPane.showInputDialog("Enter contact:");
        if (name != null && contact != null && !name.isEmpty() && !contact.isEmpty()) {
            passengers.add(new Passenger(passengerIdCounter++, name, contact));
            JOptionPane.showMessageDialog(this, "Passenger registered successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
        }
    }
    private void viewFlights() {
        StringBuilder sb = new StringBuilder();
        for (Flight f : flights) {
            sb.append(f.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Available Flights", JOptionPane.INFORMATION_MESSAGE);
    }

    private void bookFlight() {
        if (passengers.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No passengers found! Register first.");
            return;
        }

        String pidStr = JOptionPane.showInputDialog("Enter Passenger ID:");
        if (pidStr == null) return;

        int pid = Integer.parseInt(pidStr);
        Passenger passenger = passengers.stream().filter(p -> p.getId() == pid).findFirst().orElse(null);

        if (passenger == null) {
            JOptionPane.showMessageDialog(this, "Passenger not found!");
            return;
        }

        String fno = JOptionPane.showInputDialog("Enter Flight Number:");
        Flight flight = flights.stream().filter(f -> f.getFlightNo().equalsIgnoreCase(fno)).findFirst().orElse(null);

        if (flight == null) {
            JOptionPane.showMessageDialog(this, "Flight not found!");
            return;
        }

        String date = JOptionPane.showInputDialog("Enter date (dd-mm-yyyy):");
        if (date == null) return;

        bookings.add(new Booking(passenger, flight, date));
        JOptionPane.showMessageDialog(this, "Booking successful!");
    }

    private void viewBookings() {
        if (bookings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bookings yet!");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Booking b : bookings) {
            sb.append("Passenger: ").append(b.getPassenger().getName())
              .append(" | Flight: ").append(b.getFlight().getFlightNo())
              .append(" | Date: ").append(b.getDate())
              .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "All Bookings", JOptionPane.INFORMATION_MESSAGE);
    }

    private void searchFlights() {
        String src = JOptionPane.showInputDialog("Enter source:");
        String dst = JOptionPane.showInputDialog("Enter destination:");

        StringBuilder sb = new StringBuilder("Matching Flights:\n");
        boolean found = false;

        for (Flight f : flights) {
            if (f.getSource().equalsIgnoreCase(src) && f.getDestination().equalsIgnoreCase(dst)) {
                sb.append(f.toString()).append("\n");
                found = true;
            }
        }
        if (!found) sb.append("No matching flights found!");
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FlightBookingGUI().setVisible(true));
    }
}
