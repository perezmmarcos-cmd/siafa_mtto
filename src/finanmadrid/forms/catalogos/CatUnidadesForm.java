package finanmadrid.forms.catalogos;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;

public class CatUnidadesForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	//generales
	private String radBroker;
	private Long cboAnio;
	private Long cboCveMarca;	
	private Long cboCveRamo;
	private List<ClaveDescripcion> lstCveMarca;
	private List<ClaveDescripcion> lstCveRamo;
	private List<ClaveDescripcion> lstAnio;
	private List<ClaveDescripcion> lstDatosUnidades;
//	private List<ClaveDescripcion> lstDatosUnidadesResul;
	
	//murguia
	private String txtDescripcion;
	private String txtIdDescripcion;
	private String idTipo;
	private String tipo;
	
	//Lorant
	private String txtIdDescripcionLor;
	private String txtDescripcionLor;
	private String idTipoLor;
	private String tipoLor;
	
	//Registro Seleccionado
//	private String txtIdDescripcionSel;
//	private String txtDescripcionSel;
//	private String idTipoSel;
	private String txtPorcUDI;
	
	private String hdmodif;
	private String msg;
	
	private Long idMarcaBroker;
	private String altaMarca;
	private CatModelos modelosel;
	private FmatFTCatModeloBroker modeloBrSel;
	private String leyendaMarca;
	
	public String getTxtDescripcion() {
		return txtDescripcion;
	}
	public void setTxtDescripcion(String txtDescripcion) {
		this.txtDescripcion = txtDescripcion;
	}
	public Long getCboAnio() {
		return cboAnio;
	}
	public void setCboAnio(Long cboAnio) {
		this.cboAnio = cboAnio;
	}
	
	public Long getCboCveMarca() {
		return cboCveMarca;
	}
	public void setCboCveMarca(Long cboCveMarca) {
		this.cboCveMarca = cboCveMarca;
	}
	public Long getCboCveRamo() {
		return cboCveRamo;
	}
	public void setCboCveRamo(Long cboCveRamo) {
		this.cboCveRamo = cboCveRamo;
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

	public List<ClaveDescripcion> getLstCveMarca() {
		return lstCveMarca;
	}
	public void setLstCveMarca(List<ClaveDescripcion> lstCveMarca) {
		this.lstCveMarca = lstCveMarca;
	}
	public List<ClaveDescripcion> getLstCveRamo() {
		return lstCveRamo;
	}
	public void setLstCveRamo(List<ClaveDescripcion> lstCveRamo) {
		this.lstCveRamo = lstCveRamo;
	}
	public List<ClaveDescripcion> getLstAnio() {
		return lstAnio;
	}
	public void setLstAnio(List<ClaveDescripcion> lstAnio) {
		this.lstAnio = lstAnio;
	}
	public List<ClaveDescripcion> getLstDatosUnidades() {
		return lstDatosUnidades;
	}
	public void setLstDatosUnidades(List<ClaveDescripcion> lstDatosUnidades) {
		this.lstDatosUnidades = lstDatosUnidades;
	}
//	public List<ClaveDescripcion> getLstDatosUnidadesResul() {
//		return lstDatosUnidadesResul;
//	}
//	public void setLstDatosUnidadesResul(List<ClaveDescripcion> lstDatosUnidadesResul) {
//		this.lstDatosUnidadesResul = lstDatosUnidadesResul;
//	}
	public String getRadBroker() {
		return radBroker;
	}
	public void setRadBroker(String radBroker) {
		this.radBroker = radBroker;
	}
	public Long getIdMarcaBroker() {
		return idMarcaBroker;
	}
	public void setIdMarcaBroker(Long idMarcaBroker) {
		this.idMarcaBroker = idMarcaBroker;
	}
	public String getAltaMarca() {
		return altaMarca;
	}
	public void setAltaMarca(String altaMarca) {
		this.altaMarca = altaMarca;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getTxtIdDescripcion() {
		return txtIdDescripcion;
	}
	public void setTxtIdDescripcion(String txtIdDescripcion) {
		this.txtIdDescripcion = txtIdDescripcion;
	}
	public String getTipoLor() {
		return tipoLor;
	}
	public void setTipoLor(String tipoLor) {
		this.tipoLor = tipoLor;
	}
	public String getTxtIdDescripcionLor() {
		return txtIdDescripcionLor;
	}
	public void setTxtIdDescripcionLor(String txtIdDescripcionLor) {
		this.txtIdDescripcionLor = txtIdDescripcionLor;
	}
	public String getTxtDescripcionLor() {
		return txtDescripcionLor;
	}
	public void setTxtDescripcionLor(String txtDescripcionLor) {
		this.txtDescripcionLor = txtDescripcionLor;
	}
	public String getIdTipoLor() {
		return idTipoLor;
	}
	public void setIdTipoLor(String idTipoLor) {
		this.idTipoLor = idTipoLor;
	}
	public String getIdTipo() {
		return idTipo;
	}
	public void setIdTipo(String idTipo) {
		this.idTipo = idTipo;
	}
	public void setModeloBrSel(FmatFTCatModeloBroker modeloBrSel) {
		this.modeloBrSel = modeloBrSel;
	}
	public FmatFTCatModeloBroker getModeloBrSel() {
		return modeloBrSel;
	}
	public CatModelos getModelosel() {
		return modelosel;
	}
	public void setModelosel(CatModelos modelosel) {
		this.modelosel = modelosel;
	}
//	public String getTxtIdDescripcionSel() {
//		return txtIdDescripcionSel;
//	}
//	public void setTxtIdDescripcionSel(String txtIdDescripcionSel) {
//		this.txtIdDescripcionSel = txtIdDescripcionSel;
//	}
//	public String getTxtDescripcionSel() {
//		return txtDescripcionSel;
//	}
//	public void setTxtDescripcionSel(String txtDescripcionSel) {
//		this.txtDescripcionSel = txtDescripcionSel;
//	}
//	public String getIdTipoSel() {
//		return idTipoSel;
//	}
//	public void setIdTipoSel(String idTipoSel) {
//		this.idTipoSel = idTipoSel;
//	}
//	public String getTipoSel() {
//		return tipoSel;
//	}
//	public void setTipoSel(String tipoSel) {
//		this.tipoSel = tipoSel;
//	}
	public String getTxtPorcUDI() {
		return txtPorcUDI;
	}
	public void setTxtPorcUDI(String txtPorcUDI) {
		this.txtPorcUDI = txtPorcUDI;
	}
	public String getLeyendaMarca() {
		return leyendaMarca;
	}
	public void setLeyendaMarca(String leyendaMarca) {
		this.leyendaMarca = leyendaMarca;
	}
	

	
}
