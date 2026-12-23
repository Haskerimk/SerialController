import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import com.fazecast.jSerialComm.*;
import javax.swing.*;

public class ControllerApp {
    public static String CHIP_NAME = "HC-05"; // The name of the Chip which appears when it's powered
    public static int BAUD_RATE = 9600; // The Arduino's default Serial Baud
    public static int scan_speed = 1;
    public static boolean found_chip = false; //
    

    public static final int default_time_interval = 30;
    public static int time_interval;

    public static void check_for_chip() {
        SerialPort[] ports = SerialPort.getCommPorts();
        if (ports.length > 0) {
            for (int port = 0; port < ports.length; port++) {
                SerialPort current_port = ports[port];
                current_port.setBaudRate(BAUD_RATE);
                System.out.println(current_port.getDescriptivePortName());
                if (current_port.getDescriptivePortName().contains(CHIP_NAME)) {
                    current_port.openPort();
                    found_chip = true;
                }
            }

        }
    }

    public static void scan_for_devices() throws InterruptedException{
        System.out.println("SCANNING...");
        check_for_chip();
        time_interval--;
        Thread.sleep(1000 / scan_speed);
    }

    public static void handle_args(String[] args) {
        if (args.length > 0) {
            if (args[0] == "0"){
                System.out.print("FFFFF");
                time_interval = Integer.MAX_VALUE;
            }
            else{
                time_interval = Integer.parseInt(args[0]);
                }
        } else {
            time_interval = default_time_interval;
        }
        if (args.length >= 2) {
           CHIP_NAME = args[1];
        }
        if (args.length >= 3) {
            BAUD_RATE = Integer.parseInt(args[2]);
        }
        if (args.length >= 4){
            scan_speed = Integer.parseInt(args[3]);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        handle_args(args);
        
        
        while (!found_chip && time_interval > 0) {
            scan_for_devices();
        }

    }
}
