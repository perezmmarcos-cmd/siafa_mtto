package finanmadrid.persistencia.pojo;

/**
 * 
 * @author amarroqu
 */
public class VwSolicitud implements java.io.Serializable {
	
	private static final long serialVersionUID = 7400284486101932190L;
	
	private Long idProsOper;
	private ProspectoOperaciones prospectoOperacion;
	private Fisicas depositario;	
	private Vehiculos vehiculo;
	private Cotizaciones cotizacion;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public ProspectoOperaciones getProspectoOperacion() {
		return prospectoOperacion;
	}
	public void setProspectoOperacion(ProspectoOperaciones prospectoOperacion) {
		this.prospectoOperacion = prospectoOperacion;
	}
	public Fisicas getDepositario() {
		return depositario;
	}
	public void setDepositario(Fisicas depositario) {
		this.depositario = depositario;
	}
	public Vehiculos getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}
	public Cotizaciones getCotizacion() {
		return cotizacion;
	}
	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}
}
