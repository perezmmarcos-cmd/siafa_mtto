package finanmadrid.beans.comision;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.decora.DomDeco;
import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaDomicilios;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonos;
import finanmadrid.persistencia.pojo.RepresentantesLegales;

public class PagoComisionBean implements ValueObject, GuiableOperacion {
	private static final long serialVersionUID = 1L;
	private PagoComisiones pagoComisiones;
	
	private RelComisionistaDomicilios relComDom;
	private RelComisionistaTelefonos relComTel;
	private RepresentantesLegales repLegal;
	private Double importePercibido = 0D;
	private Double importe = 0D;
	private Double ivaAcreditable = 0D;
	private Double isrRetenido = 0D;
	private Double ivaRetenido = 0D;

	
	
	// bussiness
	// conta
	public Double getImportePercibido() {
		if (pagoComisiones == null || pagoComisiones.getImportePago() == null)
			return importePercibido;
		return pagoComisiones.getImportePago();
	}

	public Double getImporte() {
		if (pagoComisiones == null || pagoComisiones.getImportePago() == null)
			return importe;
		return pagoComisiones.getImportePago() + getIvaAcreditable() - getIsrRetenido() - getIvaRetenido();
	}

	public Double getIvaAcreditable() // iva translado
	{
		if (pagoComisiones == null || pagoComisiones.getImportePago() == null)
			return ivaAcreditable;
		return Parser.round(pagoComisiones.getImportePago() * OperacionesManejador.getIva(getIdOper(), null, null, pagoComisiones.getFechaPago()));
	}

	public Long getIdOper() {
		if (pagoComisiones == null || pagoComisiones.getRelComisionistaOperaciones() == null || pagoComisiones.getRelComisionistaOperaciones().getId() == null || pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones() == null)
			return null;
		return pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getIdOper();
	}

	public Double getIsrRetenido() {
		if (pagoComisiones == null || pagoComisiones.getImportePago() == null || pagoComisiones.getRelComisionistaOperaciones() == null || pagoComisiones.getRelComisionistaOperaciones().getId() == null)
			return isrRetenido;
		if (pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getCatPersonas().getTipoPersona() == 1) {
			return Parser.round(pagoComisiones.getImportePago() * .10);
		}
		return isrRetenido;
	}

	public Double getIvaRetenido() {
		if (pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getCatPersonas().getTipoPersona() == 1) {
			return Parser.round(getIvaAcreditable() * 2 / 3);
		}
		return ivaRetenido;
	}

	// data
	public String getFullNameCom() {
		if (pagoComisiones == null || pagoComisiones.getRelComisionistaOperaciones() == null || pagoComisiones.getRelComisionistaOperaciones().getId() == null)
			return "";
		return Decora.getFullName(pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas());
	}

	public String getComTel() {
		if (relComTel == null || relComTel.getId() == null)
			return "";
		return TelDeco.getTelAllData(relComTel.getId().getTelefonos());
	}

	public String getDRelComDom() {
		if (relComDom == null || relComDom.getId() == null)
			return "";
		return DomDeco.getStEnIn(relComDom.getId().getDomicilios());
	}

	public String getCPRelComDom() {
		if (relComDom == null || relComDom.getId() == null || relComDom.getId().getDomicilios() == null)
			return "";
		return relComDom.getId().getDomicilios().getCp();
	}

	public String getDColRelComDom() {
		if (relComDom == null || relComDom.getId() == null || relComDom.getId().getDomicilios() == null)
			return "";
		return relComDom.getId().getDomicilios().getColDesc();
	}

	public String getDCdRelComDom() {
		if (relComDom == null || relComDom.getId() == null || relComDom.getId().getDomicilios() == null || relComDom.getId().getDomicilios().getCatCiudades() == null)
			return "";
		return relComDom.getId().getDomicilios().getCatCiudades().getDescripcion();
	}

	public String getDEdoRelComDom() {
		if (relComDom == null || relComDom.getId() == null || relComDom.getId().getDomicilios() == null || relComDom.getId().getDomicilios().getCatCiudades() == null)
			return "";
		return relComDom.getId().getDomicilios().getCatEstados().getDescripcion();
	}

	public Long getTpPerson() {
		if (pagoComisiones == null || pagoComisiones.getRelComisionistaOperaciones() == null || pagoComisiones.getRelComisionistaOperaciones().getId() == null || pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas() == null
				|| pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getCatPersonas() == null)
			return null;
		return pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas().getCatPersonas().getTipoPersona();
	}

	// accesors
	public PagoComisiones getPagoComisiones() {
		return pagoComisiones;
	}

	public void setPagoComisiones(PagoComisiones pagoComisiones) {
		this.pagoComisiones = pagoComisiones;
	}

	public RelComisionistaDomicilios getRelComDom() {
		return relComDom;
	}

	public void setRelComDom(RelComisionistaDomicilios relComDom) {
		this.relComDom = relComDom;
	}

	public RelComisionistaTelefonos getRelComTel() {
		return relComTel;
	}

	public void setRelComTel(RelComisionistaTelefonos relComTel) {
		this.relComTel = relComTel;
	}

	public RepresentantesLegales getRepLegal() {
		return repLegal;
	}

	public void setRepLegal(RepresentantesLegales repLegal) {
		this.repLegal = repLegal;
	}

	public void setImportePercibido(Double importePercibido) {
		this.importePercibido = importePercibido;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public void setIvaAcreditable(Double ivaAcreditable) {
		this.ivaAcreditable = ivaAcreditable;
	}

	public void setIsrRetenido(Double isrRetenido) {
		this.isrRetenido = isrRetenido;
	}

	public void setIvaRetenido(Double ivaRetenido) {
		this.ivaRetenido = ivaRetenido;
	}

	@Override
	public Long getReferencia() {
		return null;
	}

	@Override
	public Long getNumeroRecibo() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return null;
	}

	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}


}