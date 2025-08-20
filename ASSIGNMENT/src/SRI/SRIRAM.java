
package SRI;
import java.util.Scanner;

class Device {
	Scanner s = new Scanner(System.in);
	
    private boolean isOn = s.nextBoolean();
    
    
    public void turnOn() throws Exception {
        if (isOn) {
            throw new Exception("Device is already ON!");
        }
        isOn = true;
        System.out.println("Device turned ON successfully");
    }
    
    public boolean isOn() {
        return isOn;
    }
}

public class SRIRAM {
    public static void main(String[] args) {
        Device myDevice = new Device();
        
        try {
            
            myDevice.turnOn();
            System.out.println("Device status: " + (myDevice.isOn() ? "ON" : "OFF"));
            
            
            myDevice.turnOn();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


