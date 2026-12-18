package finanmadrid.forms.reportes.comerciales;

import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class OperacionComercialesForm extends ReportesSiafaForm {
	
	private Long   periodoMes;
	private Long   periodoAnio;
	private String banderaLista;
	
	{
		setNombreSubPantalla("Operaciones Comerciales");
		
	}
	
	public String getBanderaLista() {
		return banderaLista;
	}

	public void setBanderaLista(String banderaLista) {
		this.banderaLista = banderaLista;
	}

	public Long getPeriodoMes() {
		return periodoMes;
	}

	public void setPeriodoMes(Long periodoMes) {
		this.periodoMes = periodoMes;
	}

	public Long getPeriodoAnio() {
		return periodoAnio;
	}

	public void setPeriodoAnio(Long periodoAnio) {
		this.periodoAnio = periodoAnio;
	}	
}
