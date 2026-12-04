package com.ExceptionHandling;

import java.util.Scanner;


import java.util.Scanner;

class InvalidVoterIdException extends Exception {

    InvalidVoterIdException(String message) {   
        super(message);
    }
}

class MinimumAgeException extends Exception {

    MinimumAgeException(String message) {
        super(message);
    }
}

class VoterRegistration {

    String voterId;
    String name;
    int age;

    VoterRegistration(String voterId, String name, int age) {
        this.voterId = voterId;
        this.name = name;
        this.age = age;
    }

    void validate() throws InvalidVoterIdException, MinimumAgeException {

        if (voterId == null || voterId.length() != 6) {
            throw new InvalidVoterIdException("Invalid Voter ID");
        }

        if (age < 18) {
            throw new MinimumAgeException("Minimum age is 18");
        }

        if (name == null || name.isEmpty()) {
            throw new NullPointerException("Name cannot be null");
        }

        System.out.println("Vote Successfully Captured");
    }
}

public class TestDemo3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Voter ID: ");
        String voterId = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        VoterRegistration obj = new VoterRegistration(voterId, name, age);

        try {

            obj.validate();

        } catch (InvalidVoterIdException e) {

            System.out.println(e.getMessage());

        } catch (MinimumAgeException e) {

//            System.out.println(e.getMessage());

        } catch (NullPointerException e) {

//            System.out.println(e.getMessage());
        }
    }
}