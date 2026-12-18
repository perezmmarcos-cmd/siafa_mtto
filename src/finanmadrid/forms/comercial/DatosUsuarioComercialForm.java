package finanmadrid.forms.comercial;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.beans.catalogos.CatUsuarioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.IDatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * @author MPM
 * @version 1.0 12/02/2014
 *
 */
public class DatosUsuarioComercialForm extends BaseForm implements ValueObject, Nivelable {

	private static final long serialVersionUID = 1L;
	private String txtNombreUsuario;
	private String cboStatusUsuario;
	private String idDatosPerNivel;
	private String idUsuario;
	private String cboPerfil;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String op;
	private String pathReporte;
	private String  nombreArchivoRepo;
	private boolean generaArchivo;
	//datos del usuario
	private CatUsuarioBean bean;
	
	//estructura comercial
	private String radCabecera = "N";
	private String radVisible = "S";
	private String cboNivel1 = null;
	private String cboNivel2 = null;
	private String cboNivel3 = null;
	private String cboNivel4 = null;
	private String cboNivel5 = null;
	private String nivel1Original;
	private String nivel2Original;
	private String nivel3Original;
	private String nivel4Original;
	private String nivel5Original;
	private String cambioNiveles;
	private String descripcionPerfil;
	
	private String radTipo = "N";
	
	private List<NombreValor> lstDependencia = new ArrayList<NombreValor>();
	
	private String cboPais;
	private String cboCompania;
	private String cboDependencia;
	private String txtDatos = null;

	private List<NombreValor> lstPais = new ArrayList<NombreValor>();
	private List<NombreValor> lstCompania = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel1 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel2 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel3 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel4 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel5 = new ArrayList<NombreValor>();

	private List<NombreValor> lstTarifasAsignadas = new ArrayList<NombreValor>();
	private List<NombreValor> lstTarifasDisponibles = new ArrayList<NombreValor>();
	private List<NombreValor> lstRamosDisp = new ArrayList<NombreValor>();
	private List<NombreValor> lstRamosAsignados = new ArrayList<NombreValor>();
	
	private String cboTarifasDisponibles;
	private String cboTarifasAsignadas;
	private String hidLstTarifas;
	
	private String cboRamosDisp;
	private String cboRamosAsignado;
	private String hidLstRamos;

	
	private String msg;
	private String hdmodif;
	
	HashMap<CatNivel3,IDatosPerNiveles> dependientes;
	
//	private String cboNivel1Dest = null;
//	private String cboNivel2Dest = null;
//	private String cboNivel3Dest = null;
//	private String cboNivel4Dest = null;
//	private String cboNivel5Dest = null;
//	
//	private String nivel1Dest;
//	private String nivel2Dest;
//	private String nivel3Dest;
//	private String nivel4Dest;
//	private String nivel5Dest;
//	
//	private List<NombreValor> lstNivel1Dest = new ArrayList<NombreValor>();
//	private List<NombreValor> lstNivel2Dest = new ArrayList<NombreValor>();
//	private List<NombreValor> lstNivel3Dest = new ArrayList<NombreValor>();
//	private List<NombreValor> lstNivel4Dest = new ArrayList<NombreValor>();
//	private List<NombreValor> lstNivel5Dest = new ArrayList<NombreValor>();
	
	private String chkDesvincular;
	
	public String getDescripcionPerfil() {
		return descripcionPerfil;
	}

	public void setDescripcionPerfil(String descripcionPerfil) {
		this.descripcionPerfil = descripcionPerfil;
	}

	public String getCambioNiveles() {
		return cambioNiveles;
	}

	public void setCambioNiveles(String cambioNiveles) {
		this.cambioNiveles = cambioNiveles;
	}

	public String getNivel1Original() {
		return nivel1Original;
	}

	public void setNivel1Original(String nivel1Original) {
		this.nivel1Original = nivel1Original;
	}

	public String getNivel2Original() {
		return nivel2Original;
	}

	public void setNivel2Original(String nivel2Original) {
		this.nivel2Original = nivel2Original;
	}

	public String getNivel3Original() {
		return nivel3Original;
	}

	public void setNivel3Original(String nivel3Original) {
		this.nivel3Original = nivel3Original;
	}

	public String getNivel4Original() {
		return nivel4Original;
	}

	public void setNivel4Original(String nivel4Original) {
		this.nivel4Original = nivel4Original;
	}

	public String getNivel5Original() {
		return nivel5Original;
	}

	public void setNivel5Original(String nivel5Original) {
		this.nivel5Original = nivel5Original;
	}
	
	public List<NombreValor> getLstTarifasAsignadas() {
		return lstTarifasAsignadas;
	}

	public void setLstTarifasAsignadas(List<NombreValor> lstTarifasAsignadas) {
		this.lstTarifasAsignadas = lstTarifasAsignadas;
	}

	public List<NombreValor> getLstTarifasDisponibles() {
		return lstTarifasDisponibles;
	}

	public void setLstTarifasDisponibles(List<NombreValor> lstTarifasDisponibles) {
		this.lstTarifasDisponibles = lstTarifasDisponibles;
	}

	public String getCboTarifasDisponibles() {
		return cboTarifasDisponibles;
	}

	public void setCboTarifasDisponibles(String cboTarifasDisponibles) {
		this.cboTarifasDisponibles = cboTarifasDisponibles;
	}

	public String getCboTarifasAsignadas() {
		return cboTarifasAsignadas;
	}

	public void setCboTarifasAsignadas(String cboTarifasAsignadas) {
		this.cboTarifasAsignadas = cboTarifasAsignadas;
	}

	public List<NombreValor> getLstRamosDisp() {
		return lstRamosDisp;
	}

	public void setLstRamosDisp(List<NombreValor> lstRamosDisp) {
		this.lstRamosDisp = lstRamosDisp;
	}

	public List<NombreValor> getLstRamosAsignados() {
		return lstRamosAsignados;
	}

	public void setLstRamosAsignados(List<NombreValor> lstRamosAsignados) {
		this.lstRamosAsignados = lstRamosAsignados;
	}

	public String getCboRamosDisp() {
		return cboRamosDisp;
	}

	public void setCboRamosDisp(String cboRamosDisp) {
		this.cboRamosDisp = cboRamosDisp;
	}

	public String getCboRamosAsignado() {
		return cboRamosAsignado;
	}

	public void setCboRamosAsignado(String cboRamosAsignado) {
		this.cboRamosAsignado = cboRamosAsignado;
	}

	public String getHidLstRamos() {
		return hidLstRamos;
	}

	public void setHidLstRamos(String hidLstRamos) {
		this.hidLstRamos = hidLstRamos;
	}

	public String getHdmodif() {
		return hdmodif;
	}

	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getRadTipo() {
		return radTipo;
	}

	public void setRadTipo(String radTipo) {
		this.radTipo = radTipo;
	}

	public String getCboPais() {
		return cboPais;
	}

	public void setCboPais(String cboPais) {
		this.cboPais = cboPais;
	}

	public String getCboCompania() {
		return cboCompania;
	}

	public void setCboCompania(String cboCompania) {
		this.cboCompania = cboCompania;
	}

	public String getTxtDatos() {
		return txtDatos;
	}

	public void setTxtDatos(String txtDatos) {
		this.txtDatos = txtDatos;
	}

	public List<NombreValor> getLstPais() {
		return lstPais;
	}

	public void setLstPais(List<NombreValor> lstPais) {
		this.lstPais = lstPais;
	}

	public List<NombreValor> getLstCompania() {
		return lstCompania;
	}

	public void setLstCompania(List<NombreValor> lstCompania) {
		this.lstCompania = lstCompania;
	}

	public List<NombreValor> getLstNivel1() {
		return lstNivel1;
	}

	public void setLstNivel1(List<NombreValor> lstNivel1) {
		this.lstNivel1 = lstNivel1;
	}

	public List<NombreValor> getLstNivel2() {
		return lstNivel2;
	}

	public void setLstNivel2(List<NombreValor> lstNivel2) {
		this.lstNivel2 = lstNivel2;
	}

	public List<NombreValor> getLstNivel3() {
		return lstNivel3;
	}

	public void setLstNivel3(List<NombreValor> lstNivel3) {
		this.lstNivel3 = lstNivel3;
	}

	public List<NombreValor> getLstNivel4() {
		return lstNivel4;
	}

	public void setLstNivel4(List<NombreValor> lstNivel4) {
		this.lstNivel4 = lstNivel4;
	}

	public List<NombreValor> getLstNivel5() {
		return lstNivel5;
	}

	public void setLstNivel5(List<NombreValor> lstNivel5) {
		this.lstNivel5 = lstNivel5;
	}


	public String getHidLstTarifas() {
		return hidLstTarifas;
	}

	public void setHidLstTarifas(String hidLstTarifas) {
		this.hidLstTarifas = hidLstTarifas;
	}

	public List<NombreValor> getLstDependencia() {
		return lstDependencia;
	}

	public void setLstDependencia(List<NombreValor> lstDependencia) {
		this.lstDependencia = lstDependencia;
	}

	public String getCboDependencia() {
		return cboDependencia;
	}

	public void setCboDependencia(String cboDependencia) {
		this.cboDependencia = cboDependencia;
	}

	public String getCboNivel1() {
		return cboNivel1;
	}

	public void setCboNivel1(String cboNivel1) {
		this.cboNivel1 = cboNivel1;
	}

	public String getCboNivel2() {
		return cboNivel2;
	}

	public void setCboNivel2(String cboNivel2) {
		this.cboNivel2 = cboNivel2;
	}

	public String getCboNivel3() {
		return cboNivel3;
	}

	public void setCboNivel3(String cboNivel3) {
		this.cboNivel3 = cboNivel3;
	}

	public String getCboNivel4() {
		return cboNivel4;
	}

	public void setCboNivel4(String cboNivel4) {
		this.cboNivel4 = cboNivel4;
	}

	public String getCboNivel5() {
		return cboNivel5;
	}

	public void setCboNivel5(String cboNivel5) {
		this.cboNivel5 = cboNivel5;
	}

	public String getRadCabecera() {
		return radCabecera;
	}

	public void setRadCabecera(String radCabecera) {
		this.radCabecera = radCabecera;
	}

	public String getRadVisible() {
		return radVisible;
	}

	public void setRadVisible(String radVisible) {
		this.radVisible = radVisible;
	}

	public CatUsuarioBean getBean() {
		return bean;
	}

	public void setBean(CatUsuarioBean bean) {
		this.bean = bean;
	}

	private List<NombreValor> lstStatusUsuario = new ArrayList<NombreValor>();
	private List<NombreValor> lstPerfil = new ArrayList<NombreValor>();
	
	private List<SqlDatosUsuarios> lstConsultaUsuarios = new ArrayList<SqlDatosUsuarios>();
	
	
	public boolean isGeneraArchivo() {
		return generaArchivo;
	}

	public void setGeneraArchivo(boolean generaArchivo) {
		this.generaArchivo = generaArchivo;
	}

	public String getPathReporte() {
		return pathReporte;
	}

	public void setPathReporte(String pathReporte) {
		this.pathReporte = pathReporte;
	}

	public String getNombreArchivoRepo() {
		return nombreArchivoRepo;
	}

	public void setNombreArchivoRepo(String nombreArchivoRepo) {
		this.nombreArchivoRepo = nombreArchivoRepo;
	}

	public String getTxtNombreUsuario() {
		return txtNombreUsuario;
	}

	public void setTxtNombreUsuario(String txtNombreUsuario) {
		this.txtNombreUsuario = txtNombreUsuario;
	}

	public String getCboStatusUsuario() {
		return cboStatusUsuario;
	}

	public void setCboStatusUsuario(String cboStatusUsuario) {
		this.cboStatusUsuario = cboStatusUsuario;
	}

	public String getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(String idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}
	public List<NombreValor> getLstStatusUsuario() {
		return lstStatusUsuario;
	}

	public void setLstStatusUsuario(List<NombreValor> lstStatusUsuario) {
		this.lstStatusUsuario = lstStatusUsuario;
	}

	public String getCboPerfil() {
		return cboPerfil;
	}
	
	public void setCboPerfil(String cboPerfil) {
		this.cboPerfil = cboPerfil;
	}

	public List<NombreValor> getLstPerfil() {
		return lstPerfil;
	}

	public void setLstPerfil(List<NombreValor> lstPerfil) {
		this.lstPerfil = lstPerfil;
	}

	public List<SqlDatosUsuarios> getLstConsultaUsuarios() {
		return lstConsultaUsuarios;
	}

	public void setLstConsultaUsuarios(List<SqlDatosUsuarios> lstConsultaUsuarios) {
		this.lstConsultaUsuarios = lstConsultaUsuarios;
	}

	
//	
//	public String getCboNivel1Dest() {
//		return cboNivel1Dest;
//	}
//
//	public void setCboNivel1Dest(String cboNivel1Dest) {
//		this.cboNivel1Dest = cboNivel1Dest;
//	}
//
//	public String getCboNivel2Dest() {
//		return cboNivel2Dest;
//	}
//
//	public void setCboNivel2Dest(String cboNivel2Dest) {
//		this.cboNivel2Dest = cboNivel2Dest;
//	}
//
//	public String getCboNivel3Dest() {
//		return cboNivel3Dest;
//	}
//
//	public void setCboNivel3Dest(String cboNivel3Dest) {
//		this.cboNivel3Dest = cboNivel3Dest;
//	}
//
//	public String getCboNivel4Dest() {
//		return cboNivel4Dest;
//	}
//
//	public void setCboNivel4Dest(String cboNivel4Dest) {
//		this.cboNivel4Dest = cboNivel4Dest;
//	}
//
//	public String getCboNivel5Dest() {
//		return cboNivel5Dest;
//	}
//
//	public void setCboNivel5Dest(String cboNivel5Dest) {
//		this.cboNivel5Dest = cboNivel5Dest;
//	}
//
//	public String getNivel1Dest() {
//		return nivel1Dest;
//	}
//
//	public void setNivel1Dest(String nivel1Dest) {
//		this.nivel1Dest = nivel1Dest;
//	}
//
//	public String getNivel2Dest() {
//		return nivel2Dest;
//	}
//
//	public void setNivel2Dest(String nivel2Dest) {
//		this.nivel2Dest = nivel2Dest;
//	}
//
//	public String getNivel3Dest() {
//		return nivel3Dest;
//	}
//
//	public void setNivel3Dest(String nivel3Dest) {
//		this.nivel3Dest = nivel3Dest;
//	}
//
//	public String getNivel4Dest() {
//		return nivel4Dest;
//	}
//
//	public void setNivel4Dest(String nivel4Dest) {
//		this.nivel4Dest = nivel4Dest;
//	}
//
//	public String getNivel5Dest() {
//		return nivel5Dest;
//	}
//
//	public void setNivel5Dest(String nivel5Dest) {
//		this.nivel5Dest = nivel5Dest;
//	}
//
//	public List<NombreValor> getLstNivel1Dest() {
//		return lstNivel1Dest;
//	}
//
//	public void setLstNivel1Dest(List<NombreValor> lstNivel1Dest) {
//		this.lstNivel1Dest = lstNivel1Dest;
//	}
//
//	public List<NombreValor> getLstNivel2Dest() {
//		return lstNivel2Dest;
//	}
//
//	public void setLstNivel2Dest(List<NombreValor> lstNivel2Dest) {
//		this.lstNivel2Dest = lstNivel2Dest;
//	}
//
//	public List<NombreValor> getLstNivel3Dest() {
//		return lstNivel3Dest;
//	}
//
//	public void setLstNivel3Dest(List<NombreValor> lstNivel3Dest) {
//		this.lstNivel3Dest = lstNivel3Dest;
//	}
//
//	public List<NombreValor> getLstNivel4Dest() {
//		return lstNivel4Dest;
//	}
//
//	public void setLstNivel4Dest(List<NombreValor> lstNivel4Dest) {
//		this.lstNivel4Dest = lstNivel4Dest;
//	}
//
//	public List<NombreValor> getLstNivel5Dest() {
//		return lstNivel5Dest;
//	}
//
//	public void setLstNivel5Dest(List<NombreValor> lstNivel5Dest) {
//		this.lstNivel5Dest = lstNivel5Dest;
//	}

	@Override
	public void setHdDatosNvl(String hdDatosNvl) {
		// TODO Auto-generated method stub
		this.hdmodif = hdDatosNvl;
	}

	public String getChkDesvincular() {
		return chkDesvincular;
	}

	public void setChkDesvincular(String chkDesvincular) {
		this.chkDesvincular = chkDesvincular;
	}

	public HashMap<CatNivel3, IDatosPerNiveles> getDependientes() {
		return dependientes;
	}

	public void setDependientes(HashMap<CatNivel3, IDatosPerNiveles> dependientes) {
		this.dependientes = dependientes;
	}
	
}
