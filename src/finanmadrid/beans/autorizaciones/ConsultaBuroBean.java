package finanmadrid.beans.autorizaciones;

public class ConsultaBuroBean {
	
	private UsuarioBean usuarioBean;	
	private SolicitudBean solicitudBean;
	
	public void reset(){
		getUsuarioBean().reset();
		getSolicitudBean().reset();
	}
	
	public UsuarioBean getUsuarioBean() {
		if (usuarioBean == null){
			usuarioBean = new UsuarioBean();
		}
		return usuarioBean;
	}
	public void setUsuarioBean(UsuarioBean usuario) {
		this.usuarioBean = usuario;
	}
	
	public SolicitudBean getSolicitudBean() {
		if (solicitudBean == null){
			solicitudBean = new SolicitudBean();
		}
		return solicitudBean;
	}
	public void setSolicitudBean(SolicitudBean solicitud) {
		this.solicitudBean = solicitud;
	}
}
