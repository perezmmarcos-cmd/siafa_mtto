package finanmadrid.TransferArch;
import java.io.PrintWriter;

import com.oroinc.net.ProtocolCommandEvent;
import com.oroinc.net.ProtocolCommandListener;



public class PrintCommandListener implements ProtocolCommandListener {
  private PrintWriter __writer;

  public PrintCommandListener(PrintWriter writer) {
    __writer = writer;
  }

  public void protocolCommandSent(ProtocolCommandEvent event) {
    __writer.print(event.getMessage());
    __writer.flush();
  }

  public void protocolReplyReceived(ProtocolCommandEvent event) {
    __writer.print(event.getMessage());
    __writer.flush();
  }
}
