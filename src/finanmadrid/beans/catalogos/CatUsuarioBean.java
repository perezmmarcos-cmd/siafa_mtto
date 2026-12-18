package finanmadrid.beans.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel4;
import finanmadrid.persistencia.pojo.CatNivel5;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivel;
import finanmadrid.persistencia.pojo.IDatosPerNiveles;
import finanmadrid.persistencia.pojo.RelDatosPerNivDomicilios;
import finanmadrid.persistencia.pojo.RelDatosPerNivTelefonos;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;

public class CatUsuarioBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private CatUsuarios catUsuarios = new CatUsuarios();
	private Domicilios domicilio = new Domicilios();
	private IDatosPerNiveles datPerNivel = new IDatosPerNiveles();
	private RelUsuarioNivel relUsuNivel = new RelUsuarioNivel();
	private CatNivel1 catNivel1 = new CatNivel1();
	private CatNivel2 catNivel2 = new CatNivel2();
	private CatNivel3 catNivel3 = new CatNivel3();
	private CatNivel4 catNivel4 = new CatNivel4();
	private CatNivel5 catNivel5 = new CatNivel5();
	private RelDatosPerNivDomicilios relDatosPerNivDom = new RelDatosPerNivDomicilios();
	private RelDatosPerNivDomicilios relDatosPerNivDomNew = new RelDatosPerNivDomicilios();
	private List<PerfilUserBean> perfiles = new ArrayList<PerfilUserBean>();
	private List<RelDatosPerNivTelefonos> lstRelTel = new ArrayList<RelDatosPerNivTelefonos>();
	private List<RelTarifaUsuario> lstRelTarifas = new ArrayList<RelTarifaUsuario>();
	private List<RelTarifaUsuario> lstRelTarifasNew = new ArrayList<RelTarifaUsuario>();
	//se agregan listas de ramos
	private List<FmatfTRelRamoNivel> listaRamosActual =new ArrayList<FmatfTRelRamoNivel>();
	private List<FmatfTRelRamoNivel> listaRamosNueva =new ArrayList<FmatfTRelRamoNivel>();
	private DatosPerNiveles datosPerNiveles = new DatosPerNiveles ();  
	//
	private CatNivel2 catNivel2Orig = new CatNivel2();
	private CatNivel3 catNivel3Orig = new CatNivel3();
	
	//Lista de datosPerNivel de prescriptores dependientes de asesor en estruct
	private List<CatNivel3> listaPrescriptoresDependientes =new ArrayList<CatNivel3>();
	public List<FmatfTRelRamoNivel> getListaRamosActual() {
		return listaRamosActual;
	}

	public void setListaRamosActual(List<FmatfTRelRamoNivel> listaRamosActual) {
		this.listaRamosActual = listaRamosActual;
	}

	public List<FmatfTRelRamoNivel> getListaRamosNueva() {
		return listaRamosNueva;
	}

	public void setListaRamosNueva(List<FmatfTRelRamoNivel> listaRamosNueva) {
		this.listaRamosNueva = listaRamosNueva;
	}

	public DatosPerNiveles getDatosPerNiveles() {
		return datosPerNiveles;
	}

	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}

	public List<RelTarifaUsuario> getLstRelTarifasNew() {
		return lstRelTarifasNew;
	}

	public void setLstRelTarifasNew(List<RelTarifaUsuario> lstRelTarifasNew) {
		this.lstRelTarifasNew = lstRelTarifasNew;
	}

	public List<RelTarifaUsuario> getLstRelTarifas() {
		return lstRelTarifas;
	}

	public void setLstRelTarifas(List<RelTarifaUsuario> lstRelTarifas) {
		this.lstRelTarifas = lstRelTarifas;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Domicilios getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(Domicilios domicilio) {
		this.domicilio = domicilio;
	}

	public IDatosPerNiveles getDatPerNivel() {
		return datPerNivel;
	}

	public void setDatPerNivel(IDatosPerNiveles datPerNivel) {
		this.datPerNivel = datPerNivel;
	}

	public RelUsuarioNivel getRelUsuNivel() {
		return relUsuNivel;
	}

	public void setRelUsuNivel(RelUsuarioNivel relUsuNivel) {
		this.relUsuNivel = relUsuNivel;
	}

	public CatNivel1 getCatNivel1() {
		return catNivel1;
	}

	public void setCatNivel1(CatNivel1 catNivel1) {
		this.catNivel1 = catNivel1;
	}

	public CatNivel2 getCatNivel2() {
		return catNivel2;
	}

	public void setCatNivel2(CatNivel2 catNivel2) {
		this.catNivel2 = catNivel2;
	}

	public CatNivel3 getCatNivel3() {
		return catNivel3;
	}

	public void setCatNivel3(CatNivel3 catNivel3) {
		this.catNivel3 = catNivel3;
	}

	public CatNivel4 getCatNivel4() {
		return catNivel4;
	}

	public void setCatNivel4(CatNivel4 catNivel4) {
		this.catNivel4 = catNivel4;
	}

	public CatNivel5 getCatNivel5() {
		return catNivel5;
	}

	public void setCatNivel5(CatNivel5 catNivel5) {
		this.catNivel5 = catNivel5;
	}

	public List<RelDatosPerNivTelefonos> getLstRelTel() {
		return lstRelTel;
	}

	public void setLstRelTel(List<RelDatosPerNivTelefonos> lstRelTel) {
		this.lstRelTel = lstRelTel;
	}

	public RelDatosPerNivDomicilios getRelDatosPerNivDom() {
		return relDatosPerNivDom;
	}

	public void setRelDatosPerNivDom(RelDatosPerNivDomicilios relDatosPerNivDom) {
		this.relDatosPerNivDom = relDatosPerNivDom;
	}

	public DatosPerNiveles getSrcDatos() {
		if (datPerNivel == null)
			return null;
		return (new DatosPerNivelesExtDAO()).findById(datPerNivel.getIdDatosPerNivel());
	}

	public RelDatosPerNivDomicilios getRelDatosPerNivDomNew() {
		return relDatosPerNivDomNew;
	}

	public void setRelDatosPerNivDomNew(RelDatosPerNivDomicilios relDatosPerNivDomNew) {
		this.relDatosPerNivDomNew = relDatosPerNivDomNew;
	}

	public void setPerfiles(List<PerfilUserBean> perfiles) {
		this.perfiles = perfiles;
	}

	public List<PerfilUserBean> getPerfiles() {
		return perfiles;
	}

	public CatNivel2 getCatNivel2Orig() {
		return catNivel2Orig;
	}

	public void setCatNivel2Orig(CatNivel2 catNivel2Orig) {
		this.catNivel2Orig = catNivel2Orig;
	}

	public CatNivel3 getCatNivel3Orig() {
		return catNivel3Orig;
	}

	public void setCatNivel3Orig(CatNivel3 catNivel3Orig) {
		this.catNivel3Orig = catNivel3Orig;
	}

	public List<CatNivel3> getListaPrescriptoresDependientes() {
		return listaPrescriptoresDependientes;
	}

	public void setListaPrescriptoresDependientes(
			List<CatNivel3> listaPrescriptoresDependientes) {
		this.listaPrescriptoresDependientes = listaPrescriptoresDependientes;
	}	
}
