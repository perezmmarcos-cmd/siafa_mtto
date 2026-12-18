package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class SqlCuentasPorTransaccion implements java.io.Serializable {
	
	public SqlCuentasPorTransaccion() {
	
	}

	public SqlCuentasPorTransaccion(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	private Long idCuenta;
	private String nombreCuenta;
	
	public Long getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	public String getNombreCuenta() {
		return nombreCuenta;
	}

	public void setNombreCuenta(String nombreCuenta) {
		this.nombreCuenta = nombreCuenta;
	}
	
	

	
	
}