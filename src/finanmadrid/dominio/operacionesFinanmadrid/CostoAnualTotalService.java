package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;

public interface CostoAnualTotalService {

	/**
	 * 
	 * @param montoCredito
	 * @param lstVwTabla
	 * @param pagos
	 * @return
	 */
	public double mkCat(double montoCredito, List <SqlAmortizaciones>lstVwTabla, List<PagoBean> pagos);
	double mkCatOpGenerico(List<VariantesExtra> catExtra, Date fechaCotizacion, String tipoPoliza,
			Double importeSeguroVida, Double importeSeguroAuto,Double importeSeguroExterno,
			boolean seguroExternoActivo, boolean seguroGratisActivo,
			boolean seguroContadoActivo, Double importeAsistFuneraria, Double montoSubsecuente, int plazo,
			Double montoFinanciadoCompleto, Double tasaBase, Double IVA, Double comisionApertura, Long anualidadesAdelantadas)
			throws FinanMadridException;
}
