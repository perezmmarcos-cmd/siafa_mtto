package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import org.fmm.parametros.IndiceParametros;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;

@SuppressWarnings("serial")
public class SqlCriteriosConsulta implements Serializable, Personable 
{
	private SqlCriteriosConsultaId id;
	private CatRoles catRoles;
	//private SaldosImpagados saldosImpagados;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private Double montoFinanciado;
	private Long tpPlan;

	public String getCliente()
	{
		return Decora.getFullName(this);
	}
	
	public String getLnkFechaActivacion()
	{
		return "<a href=\"javaScript:jsSubmit('subir','"+ id.getOperaciones().getProspectoOperaciones().getIdProsOper()+"')\">" + 
				Parser.shDate(id.getOperaciones().getFechaActivacion()) + 
			"</a>";
	}
	
	public String getAmortizacion()
	{
		return "mostrar";
	}
	
	public String getDetalle()
	{
		return "detalle";
	}
	public String getSimulador()
	{
		OperaStsParams handler = new OperaStsParams(); 
		if(id != null && id.getOperaciones() != null && id.getOperaciones().getProspectoOperaciones() != null && 
			id.getOperaciones().getProspectoOperaciones().getCatStatusOperacion() != null && 
			id.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus() != null && 
			handler.operaFor(id.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus(), IndiceParametros.ST_SIMULA))  
			return "simulador";
		return "";
	}	

	public SqlCriteriosConsulta(SqlCriteriosConsultaId id, CatRoles catRoles,
			String rfc, String nombre, String paterno, String materno,
			Double montoFinanciado, Long tpPlan) {
		super();
		this.id = id;
		this.catRoles = catRoles;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.montoFinanciado = montoFinanciado;
		this.tpPlan = tpPlan;
	}

	public String getCobros()
	{
		return "cobros";
	}
	
   // Constructors

	
	
	public SqlCriteriosConsulta() {
	}
	
	public Long getTpPlan() {
		return tpPlan;
	}
	
	
	public void setTpPlan(Long tpPlan) {
		this.tpPlan = tpPlan;
	}
	/*
	public void setInsolutoCero(Double cero) {
		this.insoluto = cero;
		// TODO Auto-generated method stub
		
	}
	*/
	
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	
	public CatRoles getCatRoles() {
		return catRoles;
	}
	
	public void setCatRoles(CatRoles catRoles) {
		this.catRoles = catRoles;
	}
	/*
	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}
	
	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}
	*/
	public String getRfc() {
		return rfc;
	}
	
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getPaterno() {
		return paterno;
	}
	
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	
	public String getMaterno() {
		return materno;
	}
	
	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public SqlCriteriosConsultaId getId() {
		return id;
	}

	public void setId(SqlCriteriosConsultaId id) {
		this.id = id;
	}
}














