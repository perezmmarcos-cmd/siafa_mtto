package finanmadrid.forms.catalogos;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.FmatfTIndicadoresFinanci;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;

@SuppressWarnings("serial")
public class IndicadoresFinancierosForm extends CatalogosSiafaForm {

	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Double dolarUsa;
	private Double udi;
	private Paginador attPagIndicadores = new Paginador(PAGINADOR_PARAM);
	private Long idIndicador;	
	private List<ClaveDescripcion> indicadoresList = new ArrayList<ClaveDescripcion>();
	
	private String fechaCotizacion = FechaUtil.getFechaFormateada(new Date(), "dd/MM/yyyy");
	private Double valor = 0.00;
	private List<SqlIndicadorFinancieroCotizacion> cotizacionesList= new ArrayList<SqlIndicadorFinancieroCotizacion>();
	
	
	private SqlIndicadorFinancieroCotizacion indicadorFinanciero = new  SqlIndicadorFinancieroCotizacion();
	private FmatfTIndicadoresFinanci indicadorFinancieroM = new  FmatfTIndicadoresFinanci();
	

	private boolean guardarExito;
	
	public Double getDolarUsa() {
		return dolarUsa;
	}
	public void setDolarUsa(Double dolarUsa) {
		this.dolarUsa = dolarUsa;
	}
	public Double getUdi() {
		return udi;
	}
	public void setUdi(Double udi) {
		this.udi = udi;
	}
	public Paginador getAttPagIndicadores() {
		return attPagIndicadores;
	}
	public void setAttPagIndicadores(Paginador attPagIndicadores) {
		this.attPagIndicadores = attPagIndicadores;
	}
	public Long getIdIndicador() {
		return idIndicador;
	}
	public void setIdIndicador(Long idIndicador) {
		this.idIndicador = idIndicador;
	}
	public List<ClaveDescripcion> getIndicadoresList() {
		return indicadoresList;
	}
	public void setIndicadoresList(List<ClaveDescripcion> indicadoresList) {
		this.indicadoresList = indicadoresList;
	}
	public Double getValor() {
		return valor;
	}
	public void setValor(Double valor) {
		this.valor = valor;
	}
	public List<SqlIndicadorFinancieroCotizacion> getCotizacionesList() {
		return cotizacionesList;
	}
	public void setCotizacionesList(List<SqlIndicadorFinancieroCotizacion> cotizacionesList) {
		this.cotizacionesList = cotizacionesList;
	}
	public String getFechaCotizacion() {
		return fechaCotizacion;
	}
	public void setFechaCotizacion(String fechaCotizacion) {
		this.fechaCotizacion = fechaCotizacion;
	}
	public SqlIndicadorFinancieroCotizacion getIndicadorFinanciero() {
		return indicadorFinanciero;
	}
	public void setIndicadorFinanciero(SqlIndicadorFinancieroCotizacion indicadorFinanciero) {
		this.indicadorFinanciero = indicadorFinanciero;
	}
	public boolean isGuardarExito() {
		return guardarExito;
	}
	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}
	public FmatfTIndicadoresFinanci getIndicadorFinancieroM() {
		return indicadorFinancieroM;
	}
	public void setIndicadorFinancieroM(FmatfTIndicadoresFinanci indicadorFinancieroM) {
		this.indicadorFinancieroM = indicadorFinancieroM;
	}

}
