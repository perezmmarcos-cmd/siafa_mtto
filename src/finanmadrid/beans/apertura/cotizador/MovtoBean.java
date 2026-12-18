package finanmadrid.beans.apertura.cotizador;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

public class MovtoBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private ResidenciaMovtosCotizacion movto;
	private RelPagoProveedor pgProve;
	private boolean save;
	public ResidenciaMovtosCotizacion getMovto() {
		return movto;
	}
	public void setMovto(ResidenciaMovtosCotizacion movto) {
		this.movto = movto;
	}

	public boolean isSave() {
		return save;
	}
	public void setSave(boolean save) {
		this.save = save;
	}
	public RelPagoProveedor getPgProve() {
		return pgProve;
	}
	public void setPgProve(RelPagoProveedor pgProve) {
		this.pgProve = pgProve;
	}
}
