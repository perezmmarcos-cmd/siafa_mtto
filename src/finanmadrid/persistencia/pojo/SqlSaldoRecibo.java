package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class SqlSaldoRecibo implements GuiableOperacion {

	private SqlProcesoCierreDiaUnoId id;
	private Long idProsOper;
	private Long idOper;
	private Long numeroRecibo;
	private Date fechaFin;
	private Long cveStatus;
	
	private Long mesesAtraso;
	private Double insoluto;
	private Double restanteCapital;
	private Double restanteInteres;
	private Double restanteIva;
	
	private Double comisionInteres;
	private Double comisionIva;
	
	private Double insolutoComision;
	private Double insolutoIvaCom;
	
	
	public Double getInsolutoComision() {
		return insolutoComision;
	}

	public void setInsolutoComision(Double insolutoComision) {
		this.insolutoComision = insolutoComision;
	}

	public Double getInsolutoIvaCom() {
		return insolutoIvaCom;
	}

	public void setInsolutoIvaCom(Double insolutoIvaCom) {
		this.insolutoIvaCom = insolutoIvaCom;
	}

	public Double getComisionInteres() {
		return comisionInteres;
	}

	public void setComisionInteres(Double comisionInteres) {
		this.comisionInteres = comisionInteres;
	}

	public Double getComisionIva() {
		return comisionIva;
	}

	public void setComisionIva(Double comisionIva) {
		this.comisionIva = comisionIva;
	}

	public SqlProcesoCierreDiaUnoId getId() {
		return id;
	}

	public void setId(SqlProcesoCierreDiaUnoId id) {
		this.id = id;
	}
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Long getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getMesesAtraso() {
		return mesesAtraso;
	}

	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Double getRestanteCapital() {
		return restanteCapital;
	}

	public void setRestanteCapital(Double restanteCapital) {
		this.restanteCapital = restanteCapital;
	}

	public Double getRestanteInteres() {
		return restanteInteres;
	}

	public void setRestanteInteres(Double restanteInteres) {
		this.restanteInteres = restanteInteres;
	}

	public Double getRestanteIva() {
		return restanteIva;
	}

	public void setRestanteIva(Double restanteIva) {
		this.restanteIva = restanteIva;
	}

	@Override
	public Long getReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void traerValor() {

		System.out.println("idProsOper= " + idProsOper);
		System.out.println("idOper= " + idOper);
		System.out.println("fechaFin= " + fechaFin);
		System.out.println("cveStatus= " + cveStatus);
		System.out.println("numeroRecibo= " + numeroRecibo);
		System.out.println("mesesAtraso= " + mesesAtraso);
		System.out.println("insoluto= " + insoluto);
		System.out.println("restanteCapital= " + restanteCapital);
		System.out.println("restanteInteres= " + restanteInteres);
		System.out.println("restanteIva= " + restanteIva);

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
