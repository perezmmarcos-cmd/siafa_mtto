package finanmadrid.forms.reportes.cobranza;

import finanmadrid.forms.reportes.ReportesSiafaForm;

public class RepartoCarteraCobranzaForm extends ReportesSiafaForm {
	private static final long serialVersionUID = 1L;
    private String fechaSalidaCartera;
    private String mensajeRepartoCobranza;
    
	public String getMensajeRepartoCobranza() {
		return mensajeRepartoCobranza;
	}

	public void setMensajeRepartoCobranza(String mensajeRepartoCobranza) {
		this.mensajeRepartoCobranza = mensajeRepartoCobranza;
	}

	public String getFechaSalidaCartera() {
		return fechaSalidaCartera;
	}

	public void setFechaSalidaCartera(String fechaSalidaCartera) {
		this.fechaSalidaCartera = fechaSalidaCartera;
	}
 	
}
