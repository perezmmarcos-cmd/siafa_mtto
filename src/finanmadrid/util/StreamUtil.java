package finanmadrid.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class StreamUtil {

	public static byte[] getbytes(Object obj) throws java.io.IOException {
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		ObjectOutputStream oos = new ObjectOutputStream(bos);
		oos.writeObject(obj);
		oos.flush();
		oos.close();
		bos.close();
		byte[] data = bos.toByteArray();
		return data;
	}

	public static Object byteArrayToObject(byte[] bytes) throws IOException,
			ClassNotFoundException {
		Object object = null;
		object = new ObjectInputStream(new ByteArrayInputStream(bytes))
				.readObject();
		return object;
	}

	public static String byteArrayToString(byte[] byteArray) {
		return new String(byteArray);
	}

}
