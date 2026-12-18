package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;


/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class SqlCartera implements Serializable {
	
	private SqlCarteraId id;
	private Set<EmpresaCarteraZona> empresaCarteraZonas = new HashSet<EmpresaCarteraZona>(0);
	
	
	public SqlCarteraId getId() {
		if (id == null){
			id = new SqlCarteraId();
		}
		return id;
	}

	public void setId(SqlCarteraId id) {
		this.id = id;
	}

	public Set<EmpresaCarteraZona> getEmpresaCarteraZonas() {
		if (empresaCarteraZonas == null){
			empresaCarteraZonas =  new HashSet<EmpresaCarteraZona>();
		}
		return empresaCarteraZonas;
	}

	public void setEmpresaCarteraZonas(Set<EmpresaCarteraZona> empresaCarteraZonas) {
		this.empresaCarteraZonas = empresaCarteraZonas;
	}
	
}