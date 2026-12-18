package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlVisitadores;
import finanmadrid.persistencia.pojo.SqlVisitados;

public class VisitadoresForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private List<SqlVisitadores> visitadoresList;// lista para visitadores
	private List<SqlVisitados> visitadosList; // lista para visitados
	private List<NombreValor> visitadoresListFormat; // lista para visitadores con formato NombreValor
	
	private Long idRelDetalleCartera;
	private Integer visitadorSelected;
	private Long idEmpresaCartera;
	
	public Long getIdEmpresaCartera() {
		return idEmpresaCartera;
	}
	public void setIdEmpresaCartera(Long idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}
	public List<NombreValor> getVisitadoresListFormat() {
		if(visitadoresListFormat == null)
			visitadoresListFormat = new ArrayList<NombreValor>();
		return visitadoresListFormat;
	}
	public void setVisitadoresListFormat(List<NombreValor> visitadoresListFormat) {
		this.visitadoresListFormat = visitadoresListFormat;
	}
	public Integer getVisitadorSelected() {
		return visitadorSelected;
	}
	public void setVisitadorSelected(Integer visitadorSelected) {
		this.visitadorSelected = visitadorSelected;
	}
	public Long getIdRelDetalleCartera() {
		return idRelDetalleCartera;
	}
	public void setIdRelDetalleCartera(Long idRelDetalleCartera) {
		this.idRelDetalleCartera = idRelDetalleCartera;
	}
	public List<SqlVisitadores> getVisitadoresList() {
		if(visitadoresList == null)
			visitadoresList = new ArrayList<SqlVisitadores>();
		return visitadoresList;
	}
	public void setVisitadoresList(List<SqlVisitadores> visitadoresList) {
		this.visitadoresList = visitadoresList;
	}
	public List<SqlVisitados> getVisitadosList() {
		if(visitadosList == null)
			visitadosList = new ArrayList<SqlVisitados>();
		return visitadosList;
	}
	public void setVisitadosList(List<SqlVisitados> visitadosList) {
		this.visitadosList = visitadosList;
	}
	
	/**
	 * 
	 * @param index
	 * @param sqlVisitados
	 */

    public void setIterador(int index,SqlVisitados sqlVisitados){
        visitadosList.add(index, new SqlVisitados());
    }
    
    /**
     * 
     * @param index
     * @return
     */
    public SqlVisitados getIterador(int index) {
        if(this.visitadosList == null){
              this.visitadosList = new ArrayList<SqlVisitados>();
        }
        if(this.visitadosList.size() <= index){              
              for(int i = this.visitadosList.size(); i <= index; i++){
                     visitadosList.add(i, new SqlVisitados());                                        
              }
        }                                             
        return (SqlVisitados) this.visitadosList.get(index);
    }

}
