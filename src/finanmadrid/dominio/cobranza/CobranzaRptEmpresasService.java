package finanmadrid.dominio.cobranza;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import finanmadrid.exceptions.FinanMadridException;

public interface CobranzaRptEmpresasService  {

	public int mkRptExcelEmpresas(HttpServletRequest request, HttpServletResponse response) throws FinanMadridException;

}
