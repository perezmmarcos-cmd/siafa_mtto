package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.temp.BuroCreditoSolicitante;
import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

public class BuroDeCreditoForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;

	private List<BuroCreditoSolicitante> solicitantesBuroCredito;
	private List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores;

	private BurosAutenticados burosAutenticados;
	private Long idAutorizacionSelected;
	private boolean selectedAutenticado;
	private Long selectedIdPersona;
	private RespuestaReporteVO respuesta;
	private SqlSolicitantes solicitante;
	private Long isFisico;
	private boolean tieneAvalesMorales;
	
	private String tum;
	private String dun;
	private String cc;
	private String usoFuturo;
	private String tumAval;
	private String dunAval;
	private String ccAval;
	private String usoFuturoAval;
	private String ocultarAval;
	private String buroFormalizador;
	
	public String getOcultarAval() {
		return ocultarAval;
	}

	public void setOcultarAval(String ocultarAval) {
		this.ocultarAval = ocultarAval;
	}

	public String getTumAval() {
		return tumAval;
	}

	public void setTumAval(String tumAval) {
		this.tumAval = tumAval;
	}

	public String getDunAval() {
		return dunAval;
	}

	public void setDunAval(String dunAval) {
		this.dunAval = dunAval;
	}

	public String getCcAval() {
		return ccAval;
	}

	public void setCcAval(String ccAval) {
		this.ccAval = ccAval;
	}

	public String getUsoFuturoAval() {
		return usoFuturoAval;
	}

	public void setUsoFuturoAval(String usoFuturoAval) {
		this.usoFuturoAval = usoFuturoAval;
	}

	public String getTum() {
		return tum;
	}

	public void setTum(String tum) {
		this.tum = tum;
	}

	public String getDun() {
		return dun;
	}

	public void setDun(String dun) {
		this.dun = dun;
	}

	public String getCc() {
		return cc;
	}

	public void setCc(String cc) {
		this.cc = cc;
	}

	public String getUsoFuturo() {
		return usoFuturo;
	}

	public void setUsoFuturo(String usoFuturo) {
		this.usoFuturo = usoFuturo;
	}

	public List<BuroCreditoSolicitante> getSolicitantesBuroCredito() {
		if (solicitantesBuroCredito == null) {
			solicitantesBuroCredito = new ArrayList<BuroCreditoSolicitante>();
		}
		return solicitantesBuroCredito;
	}

	public void setSolicitantesBuroCredito(List<BuroCreditoSolicitante> solicitantesBuroCredito) {
		this.solicitantesBuroCredito = solicitantesBuroCredito;
	}

	public Long getIdAutorizacionSelected() {
		return idAutorizacionSelected;
	}

	public void setIdAutorizacionSelected(Long idAutorizacionSelected) {
		this.idAutorizacionSelected = idAutorizacionSelected;
	}

	public BurosAutenticados getBurosAutenticados() {
		if (burosAutenticados == null) {
			burosAutenticados = new BurosAutenticados();
		}
		return burosAutenticados;
	}

	public void setBurosAutenticados(BurosAutenticados burosAutenticados) {
		this.burosAutenticados = burosAutenticados;
	}

	public RespuestaReporteVO getRespuesta() {
		if (respuesta == null) {
			respuesta = new RespuestaReporteVO();
		}
		return respuesta;
	}

	public void setRespuesta(RespuestaReporteVO respuesta) {
		this.respuesta = respuesta;
	}

	public boolean isSelectedAutenticado() {
		return selectedAutenticado;
	}

	public void setSelectedAutenticado(boolean selectedAutenticado) {
		this.selectedAutenticado = selectedAutenticado;
	}

	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores() {
		if (buroSolicitudesAnteriores == null) {
			buroSolicitudesAnteriores = new ArrayList<BuroSolicitudesAnteriores>();
		}
		return buroSolicitudesAnteriores;
	}

	public void setBuroSolicitudesAnteriores(List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores) {
		this.buroSolicitudesAnteriores = buroSolicitudesAnteriores;
	}

	public Long getSelectedIdPersona() {
		return selectedIdPersona;
	}

	public void setSelectedIdPersona(Long selectedIdPersona) {
		this.selectedIdPersona = selectedIdPersona;
	}

	public SqlSolicitantes getSolicitante() {
		if (solicitante == null) {
			solicitante = new SqlSolicitantes();
		}
		return solicitante;
	}

	public void setSolicitante(SqlSolicitantes solicitante) {
		this.solicitante = solicitante;
	}

	public Long getIsFisico() {
		return isFisico;
	}

	public void setIsFisico(Long isFisico) {
		this.isFisico = isFisico;
	}

	public boolean isTieneAvalesMorales() {
		return tieneAvalesMorales;
	}

	public void setTieneAvalesMorales(boolean tieneAvalesMorales) {
		this.tieneAvalesMorales = tieneAvalesMorales;
	}

	public String getBuroFormalizador() {
		return buroFormalizador;
	}

	public void setBuroFormalizador(String buroFormalizador) {
		this.buroFormalizador = buroFormalizador;
	}
	
}
