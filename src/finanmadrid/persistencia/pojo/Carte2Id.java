package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class Carte2Id implements Serializable{
    	private static final long serialVersionUID = 1L;
		private String nombreCartera;
	    private Short idCartera;
	    private Short idEmpresaCartera;

	    public Short getIdEmpresaCartera() {
			return idEmpresaCartera;
		}
		public void setIdEmpresaCartera(Short idEmpresaCartera) {
			this.idEmpresaCartera = idEmpresaCartera;
		}
		public Short getIdCartera() {
			return idCartera;
		}
		public void setIdCartera(Short idCartera) {
			this.idCartera = idCartera;
		}
		public String getNombreCartera() {
			return nombreCartera;
		}
		public void setNombreCartera(String nombreCartera) {
			this.nombreCartera = nombreCartera;
		}
		
}
