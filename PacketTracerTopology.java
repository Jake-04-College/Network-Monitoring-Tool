import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.cisco.pt.impl.OptionsManager;
import com.cisco.pt.ipc.IPCError;
import com.cisco.pt.ipc.IPCFactory;
import com.cisco.pt.ipc.sim.Device;
import com.cisco.pt.ipc.sim.Network;
import com.cisco.pt.ipc.ui.IPC;
import com.cisco.pt.ptmp.ConnectionNegotiationProperties;
import com.cisco.pt.ptmp.PacketTracerSession;
import com.cisco.pt.ptmp.PacketTracerSessionFactory;
import com.cisco.pt.ptmp.impl.PacketTracerSessionFactoryImpl;


public class PacketTracerTopology extends PK_Commands{
    private static final String APP_ID = "com.example.poc";
    private static final String APP_KEY = "13b63a6d70a142ef8f438602cb76aa0de01d3f8a49b74d7398a828e58d3a9882";

    public static void main(String[] args) {
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.OFF);

        for (Handler handler : rootLogger.getHandlers()) {
            handler.setLevel(Level.OFF);
        }

        PacketTracerSession session = null;

        try {
            ConnectionNegotiationProperties options = OptionsManager.getInstance().getConnectOpts();
            options.setAuthenticationApplication(APP_ID);
            options.setAuthenticationSecret(APP_KEY);

            PacketTracerSessionFactory factory = PacketTracerSessionFactoryImpl.getInstance();
            session = factory.openSession("localhost", 39000, options);

            if (session == null || !session.isConnected()) {
                throw new IllegalStateException("Could not connect to Packet Tracer.");
            }

            IPC ipc = new IPCFactory(session).getIPC();
            Network network = ipc.network();

            Device[] device = getAllDevices(network);
            Device coreRouter = findDevice(device ,"CoreRouter");

            // Check Status
                getPortIpAddress(coreRouter, 0);
                isPortUp(coreRouter, 1);
                getIntefaceInfo(coreRouter);

        } catch (IPCError e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                try {
                    session.close();
                } catch (Exception e) {
                    System.err.println("Could not close the IPC session: " + e.getMessage());
                }
                
            }
            
        }
    }
}





