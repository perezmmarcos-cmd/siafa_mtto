package finanmadrid.crones;

import hildebrando.framework.util.mail.SMTPTempPLD;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.reportes.credito.SaldosAfavorService;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;

public class SaldosAfavorEnvioCorreoCron {
	private static Log log = LogFactory.getLog(SaldosAfavorEnvioCorreoCron.class);

	private SaldosAfavorService saldosAfavorManejador;
	
	public void metodoSaldosCorreo() {
		log.info(": consultar SaldosAfavorEnvioCorreoCron ");
		String contratos = "";
		try {
			SMTPTempPLD smtp = new SMTPTempPLD();
			String direccion= "saguirre@finanmadrid.com.mx";
			String [] ccp = {"iretana@cibanco.com","nrubio@finanmadrid.com.mx","asesor24@finanmadrid.com.mx","asesor16@finanmadrid.com.mx","salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx","itinajeros@finanmadrid.com.mx","ahernandezl@cibanco.com"}; 
			
			
			for (FmatfTSaldosDevoluciones element : saldosAfavorManejador.consultarBitacoraSaldos()) {
				contratos += "Nombre: "+element.getNombre()+" "+element.getPaterno()+" "+element.getMaterno()+" Contrato: "+element.getOperaciones().getNumeroContrato()+" Saldo a Favor: "+Parser.toMoneda(element.getSaldoAfavor())+"\n";
			}

			smtp.sendSaldosAfavorCron
			("Creditos con saldo a favor"
					, direccion
					, ccp
					, null
					, null
					, false
					, null
					, null
					, contratos
					, ""
					,null
					,new Long(0L));
			
			
			for (FmatfTSaldosDevoluciones element : saldosAfavorManejador.consultarBitacoraSaldos()) {
				saldosAfavorManejador.guardarFechaNotificacionEstatus(element);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setSaldosAfavorManejador(SaldosAfavorService saldosAfavorManejador) {
		this.saldosAfavorManejador = saldosAfavorManejador;
	}
	
	

}