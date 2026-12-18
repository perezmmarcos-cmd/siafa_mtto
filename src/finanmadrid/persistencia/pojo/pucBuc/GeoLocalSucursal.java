package finanmadrid.persistencia.pojo.pucBuc;

public class GeoLocalSucursal implements java.io.Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1209119112013016337L;
	String	latitud;
	String	longitud;
	public String getLatitud() {
		return latitud;
	}
	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}
	public String getLongitud() {
		return longitud;
	}
	public void setLongitud(String longitud) {
		this.longitud = longitud;
	}
	@Override
	public String toString() {
		return "GeoLocalSucursal ["
				+ (latitud != null ? "latitud=" + latitud + ", " : "")
				+ (longitud != null ? "longitud=" + longitud : "") + "]";
	}
	
}