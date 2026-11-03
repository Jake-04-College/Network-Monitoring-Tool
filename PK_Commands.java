import com.cisco.pt.ipc.enums.CommandStatus;
import com.cisco.pt.ipc.sim.CiscoDevice;
import com.cisco.pt.ipc.sim.Device;
import com.cisco.pt.ipc.sim.HostPort;
import com.cisco.pt.ipc.sim.Network;
import com.cisco.pt.ipc.sim.Port;
import com.cisco.pt.util.Pair;
 
public class PK_Commands {

    static Device[] getAllDevices(Network network) {
        Device[] Device = new Device[network.getDeviceCount()];
         for (int i = 0; i < network.getDeviceCount(); i++) {
                Device[i] = network.getDeviceAt(i);
        }
        return Device;
    }

    static Device findDevice (Device[] devices, String deviceName) {
        for (Device device : devices) {
            if (device.getName().equals(deviceName)) {
                return device;
            }
        }
        return null;
    }

    static void getPortIpAddress(Device device, int portIndex) {
         Port port = device.getPortAt(portIndex);

        if (port instanceof HostPort hostPort) {
            System.out.println(device.getName() + " / " + port.getName()+ ": " + hostPort.getIpAddress());
        }
    }

    static void isPortUp(Device device, int portIndex) {
        Port port = device.getPortAt(portIndex);

        if (port instanceof HostPort hostPort) {
            if (hostPort.isPortUp() == true){
                System.out.println("Port:" + port.getName() + " is currently up");
            }
            else{
                System.out.println("Port:" + port.getName() + " is currently down");
            }
            }
            
        }

    static void getIntefaceInfo(Device device) {
        if(device instanceof CiscoDevice ciscoDevice){
            Pair<CommandStatus,String> commandResult = ciscoDevice.enterCommand("show ip interface brief", "enable");
            System.out.println(commandResult.getSecond());
        }   
    }
}
