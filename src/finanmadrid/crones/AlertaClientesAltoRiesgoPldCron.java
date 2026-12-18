package finanmadrid.crones;

import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.mail.SMTPTempPLD;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.pld.ReporteConfidencialService;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.SqlConsultaAltoRiesgoPld;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;

public class AlertaClientesAltoRiesgoPldCron {
	private static Log log = LogFactory.getLog(AlertaClientesAltoRiesgoPldCron.class);
	
	private PldService pldManejador;
	private ReporteConfidencialService reporteConfidencialManejador;
	
	public void alerta(){
		try{
			SMTPTempPLD smtp = new SMTPTempPLD();
			
			reporteConfidencialManejador.consultarTitularCorreosAlerta();
			String direccion= "";//"lramireza@cibanco.com";
			direccion = reporteConfidencialManejador.consultarTitularCorreosAlerta();
			
			String [] ccp ={""};
			ccp= reporteConfidencialManejador.consultarCopiaCorreosAlerta();
			
			//String [] ccp = {"nreyes@cibanco.com","eazuara@finanmadrid.com.mx","eledezma@cibanco.com","faraujo@cibanco.com","josanchez@cibanco.com"}; 
			List<SqlConsultaAltoRiesgoPld> lista = pldManejador.consultaAltoRiesgo();
			log.info("Total de contratos de alto riesgo: "+lista.size());
			
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			
			for(int i = 0; i < lista.size(); i++){
				Date fechaV = formatter.parse(lista.get(i).getFechaVencimientoFormat());
				int dias = FechaUtil.diferenciaDias2(fechaV, new Date());
				if(dias == 40){
					smtp.send("Alerta Cliente Alto Riesgo"
							, direccion
							, ccp
							, null
							, null
							, false
							, null
							, null
							, lista.get(i).getContrato()
							, lista.get(i).getFechaVencimientoFormat()
							, null
							, 40L);
				}else if (dias == 30){
					smtp.send("Alerta Cliente Alto Riesgo", direccion, ccp, null, null, false, null, null, lista.get(i).getContrato(), lista.get(i).getFechaVencimientoFormat(), null, 30L);
				}else if (dias == 20){
					smtp.send("Alerta Cliente Alto Riesgo", direccion, ccp, null, null, false, null, null, lista.get(i).getContrato(), lista.get(i).getFechaVencimientoFormat(), null, 20L);
				}else if (dias == 10){
					smtp.send("Alerta Cliente Alto Riesgo", direccion, ccp, null, null, false, null, null, lista.get(i).getContrato(), lista.get(i).getFechaVencimientoFormat(), null, 10L);
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void alertaOper(){
		try{
			SMTPTempPLD smtp = new SMTPTempPLD();
			String direccion= "nreyes@cibanco.com";
			String [] ccp = {"vcervantes@cibanco.com", "ivillaverde@cibanco.com","eledezma@cibanco.com"}; 
			List <SqlRptAdminConfid> lista = (List <SqlRptAdminConfid>)reporteConfidencialManejador.consultarReporteConfidAdmin(null, null, null, null, 1L);
			
			for(int i = 0; i < lista.size(); i++){
				Date fechaV = lista.get(i).getFechaRecepcion();
				int dias = FechaUtil.diferenciaDias2(new Date(), fechaV);
				if(dias == 30){
					smtp.sendPldOper("Pendientes por atender Registros de Reportes Confidenciales", direccion, ccp, null, null, false, null, null, lista.get(i).getNumeroContrato(), lista.get(i).getSolicitud());
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public void setReporteConfidencialManejador(ReporteConfidencialService reporteConfidencialManejador) {
		this.reporteConfidencialManejador = reporteConfidencialManejador;
	}
	
}
