package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.comision.ComisionistaBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.FmatfTCtasComisionista;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;

/**
 * 
 * @author AMARROQUIN
 * @version 29/07/2015 - Reingeniería
 */
public class CatComisionistasForm extends BaseForm {

	private static final long serialVersionUID = 7730341013092263994L;
	
	{setCvePantalla(PantallasReportes.MENU_COMISIONES.getClave());}
	
	private ComisionistaBean comisionista = new ComisionistaBean();
	private SqlDomicilios domicilio = new SqlDomicilios();;
	private SqlTelefonos telefono = new SqlTelefonos();
	private List<FmatfTCtasComisionista> lstCuentasComisionista =  new ArrayList<FmatfTCtasComisionista>();
	
	private String txtCuenta1;
	private String txtCuenta2;
	private String txtCuenta3;
	private String txtCuenta4;
	private String txtCuenta5;
	private String txtCuenta6;
	private String txtCuenta7;
	private String txtCuenta8;
	private String txtCuenta9;
	private String txtCuenta10;
	private String txtCuenta11;
	private String txtCuenta12;
	private String txtCuenta13;
	private String txtCuenta14;
	private String txtCuenta15;
	private String txtCuenta16;
	private String txtCuenta17;
	private String txtCuenta18;
	
	private String txtValCuenta1;
	private String txtValCuenta2;
	private String txtValCuenta3;
	private String txtValCuenta4;
	private String txtValCuenta5;
	private String txtValCuenta6;
	private String txtValCuenta7;
	private String txtValCuenta8;
	private String txtValCuenta9;
	private String txtValCuenta10;
	private String txtValCuenta11;
	private String txtValCuenta12;
	private String txtValCuenta13;
	private String txtValCuenta14;
	private String txtValCuenta15;
	private String txtValCuenta16;
	private String txtValCuenta17;
	private String txtValCuenta18;
	
	private String codigoCuentaValidador;
	private ClaveDescripcion tipoComisionista;
	
	private List<ClaveDescripcion> tipoComisionistaList;
	private List<ClaveDescripcion> lstBancos = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoPersona = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaCalles = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listTipoDomicilio = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listEdo = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCd = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCol = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaTeles = new ArrayList<ClaveDescripcion>();	
	private List<ClaveDescripcion> lstTipoCuenta = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoTel = new ArrayList<ClaveDescripcion>();
	
	private String hdmodif;
	private String msg;
	private String pathReporte;
	private String  nombreArchivoRepo;
	private boolean generaArchivo;
	private String usr;
	private Long cargar;
	private String fechaNacimiento;
	private String tiposComisionistaFisica;
	private String tiposComisionistaMoral;
	private String agregarCta;
	private String radSelecCta;
	private String ctaSeleccionada;
	
	private List<CatComisionistas> lstDatosComisionista = new ArrayList<CatComisionistas>();
	
	private String mensajeHacienda;
	
	public String getMensajeHacienda() {
		return mensajeHacienda;
	}
	public void setMensajeHacienda(String mensajeHacienda) {
		this.mensajeHacienda = mensajeHacienda;
	}
	public String getCodigoCuentaValidador() {
		return codigoCuentaValidador;
	}
	public void setCodigoCuentaValidador(String codigoCuentaValidador) {
		this.codigoCuentaValidador = codigoCuentaValidador;
	}
	public String getTxtCuenta1() {
		return txtCuenta1;
	}
	public void setTxtCuenta1(String txtCuenta1) {
		this.txtCuenta1 = txtCuenta1;
	}
	public String getTxtCuenta2() {
		return txtCuenta2;
	}
	public void setTxtCuenta2(String txtCuenta2) {
		this.txtCuenta2 = txtCuenta2;
	}
	public String getTxtCuenta3() {
		return txtCuenta3;
	}
	public void setTxtCuenta3(String txtCuenta3) {
		this.txtCuenta3 = txtCuenta3;
	}
	public String getTxtCuenta4() {
		return txtCuenta4;
	}
	public void setTxtCuenta4(String txtCuenta4) {
		this.txtCuenta4 = txtCuenta4;
	}
	public String getTxtCuenta5() {
		return txtCuenta5;
	}
	public void setTxtCuenta5(String txtCuenta5) {
		this.txtCuenta5 = txtCuenta5;
	}
	public String getTxtCuenta6() {
		return txtCuenta6;
	}
	public void setTxtCuenta6(String txtCuenta6) {
		this.txtCuenta6 = txtCuenta6;
	}
	public String getTxtCuenta7() {
		return txtCuenta7;
	}
	public void setTxtCuenta7(String txtCuenta7) {
		this.txtCuenta7 = txtCuenta7;
	}
	public String getTxtCuenta8() {
		return txtCuenta8;
	}
	public void setTxtCuenta8(String txtCuenta8) {
		this.txtCuenta8 = txtCuenta8;
	}
	public String getTxtCuenta9() {
		return txtCuenta9;
	}
	public void setTxtCuenta9(String txtCuenta9) {
		this.txtCuenta9 = txtCuenta9;
	}
	public String getTxtCuenta10() {
		return txtCuenta10;
	}
	public void setTxtCuenta10(String txtCuenta10) {
		this.txtCuenta10 = txtCuenta10;
	}
	public String getTxtCuenta11() {
		return txtCuenta11;
	}
	public void setTxtCuenta11(String txtCuenta11) {
		this.txtCuenta11 = txtCuenta11;
	}
	public String getTxtCuenta12() {
		return txtCuenta12;
	}
	public void setTxtCuenta12(String txtCuenta12) {
		this.txtCuenta12 = txtCuenta12;
	}
	public String getTxtCuenta13() {
		return txtCuenta13;
	}
	public void setTxtCuenta13(String txtCuenta13) {
		this.txtCuenta13 = txtCuenta13;
	}
	public String getTxtCuenta14() {
		return txtCuenta14;
	}
	public void setTxtCuenta14(String txtCuenta14) {
		this.txtCuenta14 = txtCuenta14;
	}
	public String getTxtCuenta15() {
		return txtCuenta15;
	}
	public void setTxtCuenta15(String txtCuenta15) {
		this.txtCuenta15 = txtCuenta15;
	}
	public String getTxtCuenta16() {
		return txtCuenta16;
	}
	public void setTxtCuenta16(String txtCuenta16) {
		this.txtCuenta16 = txtCuenta16;
	}
	public String getTxtCuenta17() {
		return txtCuenta17;
	}
	public void setTxtCuenta17(String txtCuenta17) {
		this.txtCuenta17 = txtCuenta17;
	}
	public String getTxtCuenta18() {
		return txtCuenta18;
	}
	public void setTxtCuenta18(String txtCuenta18) {
		this.txtCuenta18 = txtCuenta18;
	}
	
	public String getTxtValCuenta1() {
		return txtValCuenta1;
	}
	public void setTxtValCuenta1(String txtValCuenta1) {
		this.txtValCuenta1 = txtValCuenta1;
	}
	public String getTxtValCuenta2() {
		return txtValCuenta2;
	}
	public void setTxtValCuenta2(String txtValCuenta2) {
		this.txtValCuenta2 = txtValCuenta2;
	}
	public String getTxtValCuenta3() {
		return txtValCuenta3;
	}
	public void setTxtValCuenta3(String txtValCuenta3) {
		this.txtValCuenta3 = txtValCuenta3;
	}
	public String getTxtValCuenta4() {
		return txtValCuenta4;
	}
	public void setTxtValCuenta4(String txtValCuenta4) {
		this.txtValCuenta4 = txtValCuenta4;
	}
	public String getTxtValCuenta5() {
		return txtValCuenta5;
	}
	public void setTxtValCuenta5(String txtValCuenta5) {
		this.txtValCuenta5 = txtValCuenta5;
	}
	public String getTxtValCuenta6() {
		return txtValCuenta6;
	}
	public void setTxtValCuenta6(String txtValCuenta6) {
		this.txtValCuenta6 = txtValCuenta6;
	}
	public String getTxtValCuenta7() {
		return txtValCuenta7;
	}
	public void setTxtValCuenta7(String txtValCuenta7) {
		this.txtValCuenta7 = txtValCuenta7;
	}
	public String getTxtValCuenta8() {
		return txtValCuenta8;
	}
	public void setTxtValCuenta8(String txtValCuenta8) {
		this.txtValCuenta8 = txtValCuenta8;
	}
	public String getTxtValCuenta9() {
		return txtValCuenta9;
	}
	public void setTxtValCuenta9(String txtValCuenta9) {
		this.txtValCuenta9 = txtValCuenta9;
	}
	public String getTxtValCuenta10() {
		return txtValCuenta10;
	}
	public void setTxtValCuenta10(String txtValCuenta10) {
		this.txtValCuenta10 = txtValCuenta10;
	}
	public String getTxtValCuenta11() {
		return txtValCuenta11;
	}
	public void setTxtValCuenta11(String txtValCuenta11) {
		this.txtValCuenta11 = txtValCuenta11;
	}
	public String getTxtValCuenta12() {
		return txtValCuenta12;
	}
	public void setTxtValCuenta12(String txtValCuenta12) {
		this.txtValCuenta12 = txtValCuenta12;
	}
	public String getTxtValCuenta13() {
		return txtValCuenta13;
	}
	public void setTxtValCuenta13(String txtValCuenta13) {
		this.txtValCuenta13 = txtValCuenta13;
	}
	public String getTxtValCuenta14() {
		return txtValCuenta14;
	}
	public void setTxtValCuenta14(String txtValCuenta14) {
		this.txtValCuenta14 = txtValCuenta14;
	}
	public String getTxtValCuenta15() {
		return txtValCuenta15;
	}
	public void setTxtValCuenta15(String txtValCuenta15) {
		this.txtValCuenta15 = txtValCuenta15;
	}
	public String getTxtValCuenta16() {
		return txtValCuenta16;
	}
	public void setTxtValCuenta16(String txtValCuenta16) {
		this.txtValCuenta16 = txtValCuenta16;
	}
	public String getTxtValCuenta17() {
		return txtValCuenta17;
	}
	public void setTxtValCuenta17(String txtValCuenta17) {
		this.txtValCuenta17 = txtValCuenta17;
	}
	public String getTxtValCuenta18() {
		return txtValCuenta18;
	}
	public void setTxtValCuenta18(String txtValCuenta18) {
		this.txtValCuenta18 = txtValCuenta18;
	}
	public String getCuenta() {
		return this.getTxtCuenta1()+this.getTxtCuenta2()+this.getTxtCuenta3()+
				this.getTxtCuenta4()+this.getTxtCuenta5()+this.getTxtCuenta6()+this.getTxtCuenta7()+
				this.getTxtCuenta8()+this.getTxtCuenta9()+this.getTxtCuenta10()+this.getTxtCuenta11()+
				this.getTxtCuenta12()+this.getTxtCuenta13()+this.getTxtCuenta14()+this.getTxtCuenta15()+
				this.getTxtCuenta16()+this.getTxtCuenta17()+this.getTxtCuenta18();
	}
	
	public String getValCuenta() {
		return this.getTxtValCuenta1()+this.getTxtValCuenta2()+this.getTxtValCuenta3()+
				this.getTxtValCuenta4()+this.getTxtValCuenta5()+this.getTxtValCuenta6()+this.getTxtValCuenta7()+
				this.getTxtValCuenta8()+this.getTxtValCuenta9()+this.getTxtValCuenta10()+this.getTxtValCuenta11()+
				this.getTxtValCuenta12()+this.getTxtValCuenta13()+this.getTxtValCuenta14()+this.getTxtValCuenta15()+
				this.getTxtValCuenta16()+this.getTxtValCuenta17()+this.getTxtValCuenta18();
	}
	
	public String getUsr() {
		return usr;
	}
	public void setUsr(String usr) {
		this.usr = usr;
	}
	
	public List<ClaveDescripcion> getLstBancos() {
		return lstBancos;
	}
	public void setLstBancos(List<ClaveDescripcion> lstBancos) {
		this.lstBancos = lstBancos;
	}
	public List<CatComisionistas> getLstDatosComisionista() {
		return lstDatosComisionista;
	}
	public void setLstDatosComisionista(List<CatComisionistas> lstDatosComisionista) {
		this.lstDatosComisionista = lstDatosComisionista;
	}

	public List<ClaveDescripcion> getLstTipoTel() {
		return lstTipoTel;
	}
	public void setLstTipoTel(List<ClaveDescripcion> lstTipoTel) {
		this.lstTipoTel = lstTipoTel;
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
	public List<ClaveDescripcion> getLstTipoCuenta() {
		return lstTipoCuenta;
	}
	public void setLstTipoCuenta(List<ClaveDescripcion> lstTipoCuenta) {
		this.lstTipoCuenta = lstTipoCuenta;
	}
	public List<ClaveDescripcion> getLstTipoPersona() {
		return lstTipoPersona;
	}
	public void setLstTipoPersona(List<ClaveDescripcion> lstTipoPersona) {
		this.lstTipoPersona = lstTipoPersona;
	}
	public ClaveDescripcion getTipoComisionista() {
		if (tipoComisionista == null){
			tipoComisionista = new ClaveDescripcion(1L,"");
		}
		return tipoComisionista;
	}
	public void setTipoComisionista(ClaveDescripcion tipoComisionista) {
		this.tipoComisionista = tipoComisionista;
	}
	public List<ClaveDescripcion> getTipoComisionistaList() {
		if (tipoComisionistaList == null){
			tipoComisionistaList = new ArrayList<ClaveDescripcion>();
		}
		return tipoComisionistaList;
	}
	public void setTipoComisionistaList(List<ClaveDescripcion> tipoComisionistaList) {
		this.tipoComisionistaList = tipoComisionistaList;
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
	public boolean isGeneraArchivo() {
		return generaArchivo;
	}
	public void setGeneraArchivo(boolean generaArchivo) {
		this.generaArchivo = generaArchivo;
	}
	
	
	public ComisionistaBean getComisionista() {
		return comisionista;
	}
	public void setComisionista(ComisionistaBean comisionista) {
		this.comisionista = comisionista;
	}
	public SqlDomicilios getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(SqlDomicilios domicilio) {
		this.domicilio = domicilio;
	}
	public SqlTelefonos getTelefono() {
		return telefono;
	}
	public void setTelefono(SqlTelefonos telefono) {
		this.telefono = telefono;
	}
	public List<ClaveDescripcion> getListaCalles() {
		return listaCalles;
	}
	public void setListaCalles(List<ClaveDescripcion> listaCalles) {
		this.listaCalles = listaCalles;
	}
	public List<ClaveDescripcion> getListTipoDomicilio() {
		return listTipoDomicilio;
	}
	public void setListTipoDomicilio(List<ClaveDescripcion> listTipoDomicilio) {
		this.listTipoDomicilio = listTipoDomicilio;
	}
	public List<ClaveDescripcion> getListEdo() {
		return listEdo;
	}
	public void setListEdo(List<ClaveDescripcion> listEdo) {
		this.listEdo = listEdo;
	}
	public List<ClaveDescripcion> getListCd() {
		return listCd;
	}
	public void setListCd(List<ClaveDescripcion> listCd) {
		this.listCd = listCd;
	}
	public List<ClaveDescripcion> getListCol() {
		return listCol;
	}
	public void setListCol(List<ClaveDescripcion> listCol) {
		this.listCol = listCol;
	}
	public List<ClaveDescripcion> getListaTeles() {
		return listaTeles;
	}
	public void setListaTeles(List<ClaveDescripcion> listaTeles) {
		this.listaTeles = listaTeles;
	}
	public Long getCargar() {
		return cargar;
	}
	public void setCargar(Long cargar) {
		this.cargar = cargar;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getTiposComisionistaFisica() {
		return tiposComisionistaFisica;
	}
	public void setTiposComisionistaFisica(String tiposComisionistaFisica) {
		this.tiposComisionistaFisica = tiposComisionistaFisica;
	}
	public String getTiposComisionistaMoral() {
		return tiposComisionistaMoral;
	}
	public void setTiposComisionistaMoral(String tiposComisionistaMoral) {
		this.tiposComisionistaMoral = tiposComisionistaMoral;
	}
	public List<FmatfTCtasComisionista> getLstCuentasComisionista() {
		return lstCuentasComisionista;
	}
	public void setLstCuentasComisionista(List<FmatfTCtasComisionista> lstCuentasComisionista) {
		this.lstCuentasComisionista = lstCuentasComisionista;
	}
	public String getAgregarCta() {
		if(this.agregarCta==null) {
			return "N";
		}else {
			return agregarCta;	
		}
	}
	public void setAgregarCta(String agregarCta) {
		this.agregarCta = agregarCta;
	}
	public String getRadSelecCta() {
		return radSelecCta;
	}
	public void setRadSelecCta(String radSelecCta) {
		this.radSelecCta = radSelecCta;
	}
	public String getCtaSeleccionada() {
		return ctaSeleccionada;
	}
	public void setCtaSeleccionada(String ctaSeleccionada) {
		this.ctaSeleccionada = ctaSeleccionada;
	}

	
}
