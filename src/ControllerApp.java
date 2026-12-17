import java.util.Scanner;
import com.fazecast.jSerialComm.*;



public class App {
    public static final String CHIP_NAME = "HC05";
    public static void main(String[] args) throws Exception {
        System.out.println("SCANNING");
        SerialPort[] ports = SerialPort.getCommPorts();
        System.out.println(ports.length);
        if(ports.length == 0){
            System.out.println("No ports found");
            //System.exit(0);
        }
        else{
            for(int i = 0; i < ports.length; i++){
                System.out.println(ports[i]);
            }
        }
        
    }
}
