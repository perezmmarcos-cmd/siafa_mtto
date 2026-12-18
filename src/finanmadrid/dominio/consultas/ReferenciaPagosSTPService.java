package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.cobros.panel.RptContratoReferenciaPanel;
import finanmadrid.persistencia.pojo.reportes.cobros.referenciaStp.RptContratoReferenciaStp;

public interface ReferenciaPagosSTPService {


	public String generarReferencia() ;
	public List <RptContratoReferenciaStp>  consultarHistoricoReferencias()throws FinanMadridException;
	public List <RptContratoReferenciaPanel>  consultarHistoricoCtasPanel()throws FinanMadridException;
}
