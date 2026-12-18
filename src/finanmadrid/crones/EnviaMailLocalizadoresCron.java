package finanmadrid.crones;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.excel.GeneradorExcel;

import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.usuarios.LocalizaService;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;

public class EnviaMailLocalizadoresCron {
	private static Log log = LogFactory.getLog(EnviaMailLocalizadoresCron.class);

	private GeneradorExcel generadorExcel;
	private LocalizaService localizaManejador;
	
	public void procesa() {
		String fechaActual = "";
		String nombreArchivo ="";
		try {
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date today = Calendar.getInstance().getTime();        			
			fechaActual =df.format(today);
			

			List<RptInstLocalizadores> lista  = localizaManejador.consultaContratos(fechaActual);
			
			if(lista.size()!=0){
				HSSFWorkbook wb = new HSSFWorkbook();
				wb  = generadorExcel.generarArchivo(Archivos.INSTALA_LOCALIZADORES, lista);
				
				df = new SimpleDateFormat("yyyy-MM-dd");
				today = Calendar.getInstance().getTime();        			
				fechaActual =df.format(today);
				nombreArchivo = "Req_localizadores_"+ fechaActual+ ".xls";
				localizaManejador.enviarCorreo(wb, nombreArchivo);
				log.info("Correo de instalacion de localizadores enviado");
			}else{
				log.info("No se envio correo de instalacion de localizadores, no hay registros.");
			}
			
			//AQUI VA EL ENVIO DE CORREO.
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setLocalizaManejador(LocalizaService localizaManejador) {
		this.localizaManejador = localizaManejador;
	}

	public void setGeneradorExcel(GeneradorExcel generadorExcel) {
		this.generadorExcel = generadorExcel;
	}
}