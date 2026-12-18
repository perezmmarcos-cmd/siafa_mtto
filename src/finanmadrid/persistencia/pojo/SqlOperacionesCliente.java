package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.AdminUsrManejador;

public class SqlOperacionesCliente implements Serializable
{
	private static final long serialVersionUID = 1L;
	private Long idOper;
	private Operaciones operaciones;
	private Fisicas fisicas;
	private Morales morales;
	private EmpresasCartera empresasCartera;
	private Cobradores cobradores;
	//private RelDetalleCartera relDetalleCartera;
	//private String upd;
	private List<NombreValor> lstCarte;
	private List<NombreValor> lstEmp;
	private List<NombreValor> lstCobra;
	private String cboCartera;
	private String cboEmpresa;
	private String cboCobrador;
	
	public String getCliente()
	{
		if(fisicas != null)
			return Decora.getFullName(fisicas);
		if(morales != null)
			return morales.getRazonSocial();
		return "";
	}
	
	public String getCobrador()
	{
		if(cobradores == null)
			return "";
		AdminUsrManejador uhandler = new AdminUsrManejador();
		return Decora.getFullName(uhandler.getDatosFUsr(cobradores.getCatUsuarios()));
	}
	
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Fisicas getFisicas() {
		return fisicas;
	}
	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}
	public Morales getMorales() {
		return morales;
	}
	public void setMorales(Morales morales) {
		this.morales = morales;
	}
	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}
	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	public Cobradores getCobradores() {
		return cobradores;
	}
	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public List<NombreValor> getLstCarte() {
		if(lstCarte == null)
			lstCarte = new ArrayList<NombreValor>();
		return lstCarte;
	}

	public void setLstCarte(List<NombreValor> lstCarte) {
		this.lstCarte = lstCarte;
	}

	public List<NombreValor> getLstEmp() {
		if(lstEmp== null)
			lstEmp= new ArrayList<NombreValor>();
		return lstEmp;
	}

	public void setLstEmp(List<NombreValor> lstEmp) {
		this.lstEmp = lstEmp;
	}

	public List<NombreValor> getLstCobra() {
		if(lstCobra== null)
			lstCobra= new ArrayList<NombreValor>();
		return lstCobra;
	}

	public void setLstCobra(List<NombreValor> lstCobra) {
		this.lstCobra = lstCobra;
	}

	public String getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(String cboCartera) {
		this.cboCartera = cboCartera;
	}

	public String getCboEmpresa() {
		return cboEmpresa;
	}

	public void setCboEmpresa(String cboEmpresa) {
		this.cboEmpresa = cboEmpresa;
	}

	public String getCboCobrador() {
		return cboCobrador;
	}

	public void setCboCobrador(String cboCobrador) {
		this.cboCobrador = cboCobrador;
	}
}
