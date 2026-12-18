package finanmadrid.persistencia.pojo.reportesCIBanco;

public class ReporteBIBMID implements java.io.Serializable{
	private 	Long 	idReporte;		// (1) - Identificador de reporte (fecha creacion del reporte)
	private 	Long 	idPropietario;	// (2) - Identificador de propietario (Finanmadrid/CI Banco)
	
	public Long getIdReporte() {
		return idReporte;
	}

	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}
}
