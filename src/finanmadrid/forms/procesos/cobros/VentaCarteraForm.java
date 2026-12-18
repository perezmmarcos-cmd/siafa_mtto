package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaIndicadorVenta;

public class VentaCarteraForm extends BaseForm implements ValueObject {	
	private static final long serialVersionUID = 6198792161992069188L;

	private FormFile archivoVentaCartera;
	private String   nombreArchivoEntrada;
	private String   mensajeExitoCarga;
	private List<FmatfTCatPropietario> listaPropietario;
	private String   nombrePropietario;
	private Long   idCargaArchivo;
	private String nombreArchivo;
	private String mensajeExito;
	private Long idPropietario;
	private String mensajeModoReverso;
	private List<ClaveDescripcion> lstPeriodos;
	private Long   cboPeriodo;
	private List<ClaveDescripcion> lstSubEstatus;
	private Long   cboSubEstatus;
	private String horarioCongelado;
	private List<SqlConsultaIndicadorVenta> listaIndicador;
	
	public VentaCarteraForm() {
		
	}
	
	public List<SqlConsultaIndicadorVenta> getListaIndicador() {
		return listaIndicador;
	}

	public void setListaIndicador(List<SqlConsultaIndicadorVenta> listaIndicador) {
		this.listaIndicador = listaIndicador;
	}

	public String getHorarioCongelado() {
		return horarioCongelado;
	}

	public void setHorarioCongelado(String horarioCongelado) {
		this.horarioCongelado = horarioCongelado;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public Long getIdCargaArchivo() {
		return idCargaArchivo;
	}

	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public String getNombrePropietario() {
		return nombrePropietario;
	}

	public void setNombrePropietario(String nombrePropietario) {
		this.nombrePropietario = nombrePropietario;
	}

	public List<FmatfTCatPropietario> getListaPropietario() {
		if(listaPropietario ==  null) {
			listaPropietario = new ArrayList<FmatfTCatPropietario>();
		}
		return listaPropietario;
	}

	public void setListaPropietario(List<FmatfTCatPropietario> listaPropietario) {
		this.listaPropietario = listaPropietario;
	}

	public FormFile getArchivoVentaCartera() {
		return archivoVentaCartera;
	}

	public void setArchivoVentaCartera(FormFile archivoVentaCartera) {
		this.archivoVentaCartera = archivoVentaCartera;
	}

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public String getMensajeExitoCarga() {
		return mensajeExitoCarga;
	}

	public void setMensajeExitoCarga(String mensajeExitoCarga) {
		this.mensajeExitoCarga = mensajeExitoCarga;
	}

	public String getMensajeModoReverso() {
		return mensajeModoReverso;
	}

	public void setMensajeModoReverso(String mensajeModoReverso) {
		this.mensajeModoReverso = mensajeModoReverso;
	}

	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}

	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}

	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public List<ClaveDescripcion> getLstSubEstatus() {
		return lstSubEstatus;
	}

	public void setLstSubEstatus(List<ClaveDescripcion> lstSubEstatus) {
		this.lstSubEstatus = lstSubEstatus;
	}

	public Long getCboSubEstatus() {
		return cboSubEstatus;
	}

	public void setCboSubEstatus(Long cboSubEstatus) {
		this.cboSubEstatus = cboSubEstatus;
	}
	
}
