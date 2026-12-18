package finanmadrid.persistencia.pojo;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * CobrosPenalizacion entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CobrosPenalizacion implements java.io.Serializable,GuiableOperacion {

	// Fields

	private CobrosPenalizacionId id;
	private Double importe;
	private Double iva;

	// Constructors

	/** default constructor */
	public CobrosPenalizacion() {
	}

	/** minimal constructor */
	public CobrosPenalizacion(CobrosPenalizacionId id) {
		this.id = id;
	}

	/** full constructor */
	public CobrosPenalizacion(CobrosPenalizacionId id, Double importe,
			Double iva) {
		this.id = id;
		this.importe = importe;
		this.iva = iva;
	}

	// Property accessors

	public CobrosPenalizacionId getId() {
		return this.id;
	}

	public void setId(CobrosPenalizacionId id) {
		this.id = id;
	}

	public Double getImporte() {
		return this.importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Override
	public Long getIdOper() {
		return id.getPenalizaciones().getOperaciones().getIdOper();
	}

	@Override
	public Long getNumeroRecibo() {		
		return id.getPenalizaciones().getAux1();
	}

	@Override
	public Long getReferencia() {
		return id.getDetCobros().getIdDetCobro();
	}

	@Override
	public Long getTipoReferencia() {		
		return TiposReferencia.APLICACION_COBROS.getId();
	}

	@Override
	public Long getIdBanco() {
		return id.getDetCobros().getCobros().getCatBancos().getIdBanco();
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