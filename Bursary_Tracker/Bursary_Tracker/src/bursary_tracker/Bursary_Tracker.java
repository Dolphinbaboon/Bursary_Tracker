/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bursary_tracker;

/**
 *
 * @author phuti
 */
import java.time.LocalDate;
import java.util.*;
public class Bursary_Tracker {

    public static void main(String[] args) {
        List<Bursary> bursaries = new ArrayList<>();
        bursaries.add(new Bursary("Software Development Bursary", "BBD", LocalDate.of(2026, 12, 31)));
        bursaries.add(new Bursary("Aspen Bursary", "Aspen", LocalDate.of(2027, 1, 31)));

        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. List  2. Add  3. Exit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();

            if (choice.equals("1")) {
                bursaries.sort(Comparator.comparing(Bursary::getClosingDate));
                bursaries.forEach(System.out::println);
            } else if (choice.equals("2")) {
                System.out.print("Name: ");     String name = in.nextLine();
                System.out.print("Provider: "); String provider = in.nextLine();
                System.out.print("Closing date (yyyy-mm-dd): ");
                try {
                    LocalDate date = LocalDate.parse(in.nextLine().trim());
                    bursaries.add(new Bursary(name, provider, date));
                } catch (Exception e) {
                    System.out.println("Invalid date, try again.");
                }
            } else if (choice.equals("3")) {
                break;
            }
        }
    }
}