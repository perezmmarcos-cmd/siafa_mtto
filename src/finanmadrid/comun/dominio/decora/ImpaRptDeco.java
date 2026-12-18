package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.VwImpagadosAgr;

public class ImpaRptDeco {
	
	public static String getNumeroContrato(VwImpagadosAgr via) {
		if (via.getNumeroContrato() == null)
			return "";
		return via.getNumeroContrato();
	}

	public static Short getStatus(VwImpagadosAgr via) {
		if (via.getStatus() == null)
			return 0;
		return via.getStatus();
	}

	public static String getDescripcion(VwImpagadosAgr via) {
		if (via.getDescripcion() == null)
			return "";
		return via.getDescripcion();
	}

	public static String getFechaFirm(VwImpagadosAgr via) {
		if (via.getFechaFirm() == null)
			return "";
		return Parser.shDate(via.getFechaFirm());
	}

	public static String getCliente(VwImpagadosAgr via) {
		if (via.getCliente() == null)
			return "";
		return via.getCliente();
	}

	public static String getCalle(VwImpagadosAgr via) {
		if (via.getCalle() == null)
			return "";
		return via.getCalle();
	}

	public static String getColonia(VwImpagadosAgr via) {
		if (via.getColonia() == null)
			return "";
		return via.getColonia();
	}

	public static String getCodig(VwImpagadosAgr via) {
		if (via.getCodig() == null)
			return "";
		return via.getCodig();
	}

	public static String getPoblacion(VwImpagadosAgr via) {
		if (via.getPoblacion() == null)
			return "";
		return via.getPoblacion();
	}

	public static String getEstado(VwImpagadosAgr via) {
		if (via.getEstado() == null)
			return "";
		return via.getEstado();
	}

	public static String getTelefono1(VwImpagadosAgr via) {
		if (via.getTelefono1() == null)
			return "";
		return via.getTelefono1();
	}

	public static String getTelefono2(VwImpagadosAgr via) {
		if (via.getTelefono2() == null)
			return "";
		return via.getTelefono2();
	}

	public static String getFechaExigibili(VwImpagadosAgr via) {
		if (via.getFechaExigibili() == null)
			return "";
		return via.getFechaExigibili();
	}

	public static String getAdeudo(VwImpagadosAgr via) {
		if (via.getAdeudo() == null)
			return "";
		return via.getAdeudo() + "";
	}

	public static String getInteresMoratorio(VwImpagadosAgr via) {
		if (via.getInteresMoratorio() == null)
			return "";
		return via.getInteresMoratorio() + "";
	}

	public static String getIvaMoratorios(VwImpagadosAgr via) {
		if (via.getIvaMoratorios() == null)
			return "";
		return via.getIvaMoratorios() + "";
	}

	public static String getTotal(VwImpagadosAgr via) {
		if (via.getTotal() == null)
			return "";
		return via.getTotal() + "";
	}

	public static String getConductor(VwImpagadosAgr via) {
		return via.getConductor();
	}

	public static String getPrescriptor(VwImpagadosAgr via) {
		if (via.getPrescriptor() == null)
			return "";
		return via.getPrescriptor();
	}

	public static String getTelPrescriptor1(VwImpagadosAgr via) {
		if (via.getTelPrescriptor1() == null)
			return "";
		return via.getTelPrescriptor1();
	}

	public static String getTelPrescriptor2(VwImpagadosAgr via) {
		if (via.getTelPrescriptor2() == null)
			return "";
		return via.getTelPrescriptor2();
	}

	public static String getDatosPrescriptor(VwImpagadosAgr via) {
		if (via.getDatosPrescriptor() == null)
			return "";
		return via.getDatosPrescriptor();
	}

	public static Short getAnio(VwImpagadosAgr via) {
		if (via.getAnio() == null)
			return 0;
		return via.getAnio();
	}

	public static String getMarca(VwImpagadosAgr via) {
		if (via.getMarca() == null)
			return "";
		return via.getMarca();
	}

	public static String getModelo(VwImpagadosAgr via) {
		if (via.getModelo() == null)
			return "";
		return via.getModelo();
	}

	public static String getFormaPago(VwImpagadosAgr via) {
		if (via.getFormaPago() == null)
			return "";
		return via.getFormaPago();
	}

	public static String getReferenciaUni(VwImpagadosAgr via) {
		if (via.getReferenciaUni() == null)
			return "";
		return via.getReferenciaUni();
	}

	public static Integer getIdProsOper(VwImpagadosAgr via) {
		if (via.getIdProsOper() == null)
			return 0;
		return via.getIdProsOper();
	}

	public static String getCartera(VwImpagadosAgr via) {
		if (via.getCartera().isEmpty())
			return "";
		return via.getCartera();
	}

}
