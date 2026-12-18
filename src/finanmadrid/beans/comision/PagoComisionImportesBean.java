package finanmadrid.beans.comision;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class PagoComisionImportesBean implements ValueObject, GuiableOperacion {
	private static final long serialVersionUID = 1L;

	private Long idOper;
	private Long idPagoComision;
	private Double importePercibido = 0D;
	private Double importe = 0D;
	private Double ivaAcreditable = 0D;
	private Double isrRetenido = 0D;
	private Double ivaRetenido = 0D;
	private Double isrAsimilado = 0D;
	private Double isrRetenidoConfianza = 0D;
	
	private Double importePercibidoCOFis = 0D;
	private Double importePercibidoCOMor = 0D;
	
	public Double getIsrAsimilado() {
		if(isrAsimilado ==null){
			isrAsimilado = 0.0;
		}
		return isrAsimilado;
	}

	public void setIsrAsimilado(Double isrAsimilado) {
		this.isrAsimilado = isrAsimilado;
	}

	@Override
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Double getImportePercibido() {
		if (importePercibido == null){
			importePercibido = 0.0;
		}
		return importePercibido;
	}

	public void setImportePercibido(Double importePercibido) {
		this.importePercibido = importePercibido;
	}

	public Double getImporte() {
		if (importe == null){
			importe = 0.0;
		}
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Double getIvaAcreditable() {
		if (ivaAcreditable == null){
			ivaAcreditable = 0.0;
		}
		return ivaAcreditable;
	}

	public void setIvaAcreditable(Double ivaAcreditable) {
		this.ivaAcreditable = ivaAcreditable;
	}

	public Double getIsrRetenido() {
		if (isrRetenido == null){
			isrRetenido = 0.0;
		}
		return isrRetenido;
	}

	public void setIsrRetenido(Double isrRetenido) {
		this.isrRetenido = isrRetenido;
	}

	public Double getIvaRetenido() {
		if (ivaRetenido == null){
			ivaRetenido = 0.0;
		}
		return ivaRetenido;
	}

	public void setIvaRetenido(Double ivaRetenido) {
		this.ivaRetenido = ivaRetenido;
	}

	public Long getIdPagoComision() {
		return idPagoComision;
	}

	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	@Override
	public Long getReferencia() {
		return idPagoComision;
	}

	@Override
	public Long getNumeroRecibo() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return TiposReferencia.PAGO_COMICION.getId();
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

	public Double getIsrRetenidoConfianza() {
		return isrRetenidoConfianza;
	}

	public void setIsrRetenidoConfianza(Double isrRetenidoConfianza) {
		this.isrRetenidoConfianza = isrRetenidoConfianza;
	}

	public Double getImportePercibidoCOFis() {
		return importePercibidoCOFis;
	}

	public void setImportePercibidoCOFis(Double importePercibidoCOFis) {
		this.importePercibidoCOFis = importePercibidoCOFis;
	}

	public Double getImportePercibidoCOMor() {
		return importePercibidoCOMor;
	}

	public void setImportePercibidoCOMor(Double importePercibidoCOMor) {
		this.importePercibidoCOMor = importePercibidoCOMor;
	}


}