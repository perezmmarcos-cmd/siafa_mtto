package finanmadrid.persistencia.pojo;

public class SqlVisitadores  {
	private static final long serialVersionUID = 1L;
	
	private Integer idCobrador;
	private EmpresasCartera empresasCartera;
	private CatUsuarios catUsuarios;
	
	public Integer getIdCobrador() {
		return idCobrador;
	}
	public void setIdCobrador(Integer idCobrador) {
		this.idCobrador = idCobrador;
	}
	public EmpresasCartera getEmpresasCartera() {
		if(empresasCartera == null)
			empresasCartera = new EmpresasCartera();
		return empresasCartera;
	}
	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	public CatUsuarios getCatUsuarios() {
		if(catUsuarios == null)
			catUsuarios = new CatUsuarios();
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	
	
	
	
}
