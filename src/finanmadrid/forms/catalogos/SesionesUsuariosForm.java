package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.catalogos.ControlDesbloqueoSesionesBean;
import finanmadrid.forms.BaseForm;

public class SesionesUsuariosForm  extends BaseForm{
	private static final long serialVersionUID = 1L;
	
	private List<ControlDesbloqueoSesionesBean>  sesionOcupadaList;
	private Long   idBitacoraLogeo;
	private String usuario;
	private String  mensajePersonalizado ="";
	
	public String getMensajePersonalizado() {
		return mensajePersonalizado;
	}

	public void setMensajePersonalizado(String mensajePersonalizado) {
		this.mensajePersonalizado = mensajePersonalizado;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Long getIdBitacoraLogeo() {
		return idBitacoraLogeo;
	}

	public void setIdBitacoraLogeo(Long idBitacoraLogeo) {
		this.idBitacoraLogeo = idBitacoraLogeo;
	}

	public List<ControlDesbloqueoSesionesBean> getSesionOcupadaList() {
		if(sesionOcupadaList==null){
			sesionOcupadaList = new ArrayList<ControlDesbloqueoSesionesBean>();
		}
		return sesionOcupadaList;
	}

	public void setSesionOcupadaList(
			List<ControlDesbloqueoSesionesBean> sesionOcupadaList) {
		this.sesionOcupadaList = sesionOcupadaList;
	}
	
}
