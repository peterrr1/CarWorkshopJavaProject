package serialization;	
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import entities.Client;

/**
 * Szerializációs osztály az adatok fájlba írásához.
 */
public class ClientOutputSerialization {

	public ClientOutputSerialization() {
		
	}
	
	/**
	 * Menti az adatokat.
	 * @throws IOException
	 */
	public static void saveData() throws IOException {
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ClientInputSerialization.getPath()));
		oos.writeObject(Client.getClientList());
		oos.close();
	}
}
