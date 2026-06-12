package com.backend.splitwise;

import com.backend.splitwise.commands.Command;
import com.backend.splitwise.commands.CommandRegistry;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class SplitWiseApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SplitWiseApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Awaiting input");
            String userCommand = sc.nextLine();
            try{
                Command command = CommandRegistry.getInstance().get(userCommand);
                command.execute(userCommand);
            }catch(Exception e){
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
    }
}
