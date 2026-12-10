/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bursary_tracker;


/**
 *
 * @author phuti
 *///import java.time.LocalDate;
import java.time.LocalDate;
//Receiving time,date
import java.time.temporal.ChronoUnit;
//Compare 2 date and get the value

//Declaration of Variables 
public class Bursary {
     private final String  name;
      private final String provider;
        private final LocalDate closingDate;
           private Status status = Status.NOT_STARTED;
    

//DEclare the variables for use
public Bursary(String name, String provider, LocalDate closingDate) {
        this.name = name;
        this.provider = provider;
        this.closingDate = closingDate;
          }

//Days Left till Bursary closes
    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), closingDate);
    }

    public LocalDate getClosingDate() { return closingDate; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        String when = daysLeft() < 0 ? "CLOSED" : daysLeft() + " days left";
        return String.format("%-28s %-12s %s  (%s, %s)",
                name, provider, closingDate, when, status);
    }
}
