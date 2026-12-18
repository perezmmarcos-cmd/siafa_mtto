package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.decora.SegCobraDeco;
import finanmadrid.comun.dominio.parser.Parser;


public class SqlSegCobra implements Serializable
{
	private static final long serialVersionUID = 1L;
	private SqlSegCobraId id;
	private Date nextGestion;
	private Date lastGestion;
	private Date fechaMovto;
	private EmpresasCartera empresaCartera;
	private SaldosImpagados saldosImpagados;
	private Cobradores cobrador;
	
	public String getLnkCobrador()
	{
		String name = "";
		if(cobrador != null && cobrador.getCatUsuarios() != null && cobrador.getCatUsuarios().getUsuario() != null)
			name = cobrador.getCatUsuarios().getUsuario();
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + name + "</a>"; 
	}

	public String getLnkCarte()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + SegCobraDeco.getCartera(this) + "</a>"; 
	}
	
	public String getLnkEmp()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + SegCobraDeco.getEmpresa(this) + "</a>"; 
	}
	
	public String getLnkNextGestion()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + Parser.shDate(getNextGestion()) + "</a>"; 
	}
	
	public String getLnkLastGestion()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + Parser.shDate(getLastGestion()) + "</a>"; 
	}
	
	public String getLnkMovto()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + Parser.shDate(getFechaMovto()) + "</a>"; 
	}

	public String getLnkContra()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + SegCobraDeco.getContra(this) + "</a>"; 
	}
	
	public String getLnkName()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + Decora.getFullName(SegCobraDeco.getPerson(this))+ "</a>"; 
	}
	public String getLnkSldImpa()
	{
		return "<a href=\"javaScript:jsOperData(" + SegCobraDeco.getIdOper(this) + ")\">" + SegCobraDeco.getSldImpa(this) + "</a>"; 
	}
	
	public SqlSegCobra() {
		super();
	}

	public SqlSegCobraId getId() {
		return id;
	}

	public void setId(SqlSegCobraId id) {
		this.id = id;
	}

	public SqlSegCobra(SqlSegCobraId id) {
		super();
		this.id = id;
	}
	public EmpresasCartera getEmpresaCartera() {
		if (empresaCartera == null){
			empresaCartera = new EmpresasCartera();
		}
		return empresaCartera;
	}
	public void setEmpresaCartera(EmpresasCartera empresaCartera) {
		this.empresaCartera = empresaCartera;
	}

	public void setFechaMovto(Date fechaMovto) {
		this.fechaMovto = fechaMovto;
	}

	public Date getFechaMovto() {
		return fechaMovto;
	}

	public SaldosImpagados getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(SaldosImpagados saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public Cobradores getCobrador() {
		return cobrador;
	}

	public void setCobrador(Cobradores cobrador) {
		this.cobrador = cobrador;
	}

	public Date getNextGestion() {
		return nextGestion;
	}

	public void setNextGestion(Date nextGestion) {
		this.nextGestion = nextGestion;
	}

	public Date getLastGestion() {
		return lastGestion;
	}

	public void setLastGestion(Date lastGestion) {
		this.lastGestion = lastGestion;
	}
	
	
}
