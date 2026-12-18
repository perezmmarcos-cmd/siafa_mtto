package finanmadrid.forms.apertura;

import java.util.Calendar;

import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class AperturaBaseForm extends BaseForm {
	private static final long serialVersionUID = 1L;	

	private SolicitudBean solicitud = new SolicitudBean(); 
	private ClienteBean cliente = new ClienteBean();
	
	
	//VARIABLES DE CONTEXTO
	private String idProsOper;
	private String idPersona;
	private String tipoPersona;
	private String nowDate;
	
	//OBJETOS PERSISTENTES
	private ProspectoOperaciones prospectoOperacion = new ProspectoOperaciones();	
	
	
	public void resetContextValues(){
		setUser(null);
		super.reset();
		idProsOper = null;
		idPersona = null;
		tipoPersona = null;
	}
	
	public void resetValues(){
		setOp(null);
		nowDate = null;
		setForward(null);
		prospectoOperacion = null;
	}
	
	public String getNowDate() {
		if (nowDate == null){
			nowDate = Parser.shDate(Calendar.getInstance().getTime());
		}
		return nowDate;
	}
	public void setNowDate(String nowDate) {
		this.nowDate = nowDate;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public ProspectoOperaciones getProspectoOperacion() {
		if (prospectoOperacion == null){
			prospectoOperacion = new ProspectoOperaciones();
		}
		return prospectoOperacion;
	}
	public void setProspectoOperacion(ProspectoOperaciones prospectoOperacion) {
		this.prospectoOperacion = prospectoOperacion;
	}

	public SolicitudBean getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(SolicitudBean solicitud) {
		this.solicitud = solicitud;
	}

	public ClienteBean getCliente() {
		return cliente;
	}

	public void setCliente(ClienteBean cliente) {
		this.cliente = cliente;
	}
	
}
