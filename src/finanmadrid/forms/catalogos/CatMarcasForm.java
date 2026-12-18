package finanmadrid.forms.catalogos;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.MarcaDetalle;

public class CatMarcasForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	
	private String txtDescripcionMarca;
	private String txtidMarcaBroker;
	
	//generales
	private String radBroker;
	
	private Long cboCveMarca;
	private boolean radBloqueado;

	
	private String hdmodif;
	private String msg;
	
	private Long idMarcaBroker;
	private String altaMarca;
	private CatModelos modelosel;
	private FmatFTCatModeloBroker modeloBrSel;
	
	private List<MarcaDetalle> listaMarcas;
	
//	public String getTxtDescripcion() {
//		return txtDescripcion;
//	}
//	public void setTxtDescripcion(String txtDescripcion) {
//		this.txtDescripcion = txtDescripcion;
//	}
	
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
	public String getTxtDescripcionMarca() {
		return txtDescripcionMarca;
	}
	public void setTxtDescripcionMarca(String txtDescripcionMarca) {
		this.txtDescripcionMarca = txtDescripcionMarca;
	}
	public String getTxtidMarcaBroker() {
		return txtidMarcaBroker;
	}
	public void setTxtidMarcaBroker(String txtidMarcaBroker) {
		this.txtidMarcaBroker = txtidMarcaBroker;
	}
	public Long getCboCveMarca() {
		return cboCveMarca;
	}
	public void setCboCveMarca(Long cboCveMarca) {
		this.cboCveMarca = cboCveMarca;
	}
	public boolean isRadBloqueado() {
		return radBloqueado;
	}
	public void setRadBloqueado(boolean radBloqueado) {
		this.radBloqueado = radBloqueado;
	}
	public List<MarcaDetalle> getListaMarcas() {
		return listaMarcas;
	}
	public void setListaMarcas(List<MarcaDetalle> listaMarcas) {
		this.listaMarcas = listaMarcas;
	}
	
	
		
}
