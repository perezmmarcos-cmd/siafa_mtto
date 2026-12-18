package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlExpedientesAbiertos;

public class ExpedientesAbiertosForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private String idOper;
	private List<SqlExpedientesAbiertos>listaOperaciones;
	private String mensajeSalida; 	
	
	public String getMensajeSalida() {
		return mensajeSalida;
	}
	public void setMensajeSalida(String mensajeSalida) {
		this.mensajeSalida = mensajeSalida;
	}
	public List<SqlExpedientesAbiertos> getListaOperaciones() {
		if(listaOperaciones == null){
			listaOperaciones = new ArrayList<SqlExpedientesAbiertos>();
		}
		return listaOperaciones;
	}
	public void setListaOperaciones(List<SqlExpedientesAbiertos> listaOperaciones) {
		this.listaOperaciones = listaOperaciones;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	
	
	
	
	
		
}