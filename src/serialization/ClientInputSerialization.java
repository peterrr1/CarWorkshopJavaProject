package serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import entities.Client;

/**
 * Serializációs osztály az adatok beolvasásához.
 *
 */
public class ClientInputSerialization {
	
	/**
	 * Fájl helye
	 */
	private static String path;
	
	public ClientInputSerialization() {

	}
	
	/**
	 * Betölti az adatokat a listába.
	 * @param path
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws ClassNotFoundException
	 */
	@SuppressWarnings("unchecked")
	public static void loadData(String path) throws FileNotFoundException, IOException, ClassNotFoundException {
		ClientInputSerialization.path = path;
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path));
		Client.getClientList().addAll((ArrayList<Client>) ois.readObject());
		ois.close();
	}
	
	public static String getPath() {
		return path;
	}
	
	public static void setPath(String path) {
			ClientInputSerialization.path = path;
	}

}
