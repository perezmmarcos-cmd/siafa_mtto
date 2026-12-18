package finanmadrid.crones;



import java.io.File;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.cobranza.CobranzaConsultasService;

public class ArchivosParaCobraCron {
	private static Log log = LogFactory.getLog(ArchivosParaCobraCron.class);

	private CobranzaConsultasService cobranzaConsultasManejador;
	
	public void procesaTodos() {
		try {
			String pathArchivos =cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_COBRA");
			String pathFtp =     cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_FTP_COBRA");
			
			boolean bCompleto= false;
			String completo =cobranzaConsultasManejador.consultarPathArchivos("LAYOUT_SALDOS_COBRANZA_COMPLETO");
			if(!"".equals(completo))
				bCompleto= true;
			
			this.depura(pathArchivos);
			procesaSaldo(pathArchivos,pathFtp,bCompleto);
			procesaDemo(pathArchivos,pathFtp,bCompleto);
			procesaInicial(pathArchivos,pathFtp,bCompleto);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void procesaInicial(String pathArchivos,String pathFtp,boolean completo) {
		try {
			
			String nombreArchivoComp  =cobranzaConsultasManejador.
					cargarArchivoCobra(true,pathArchivos,pathFtp,new Date(),"Inicial",completo);

			if("ERROR_ARCHIVO".equals(nombreArchivoComp)){
				System.out.println("Error en el cron de generacion de archivo Inicial");
			}else
				System.out.println("CRON ARCHIVOS COBRA EJECUTADO EXITOSAMENTE");
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	public void procesaSaldo(String pathArchivos,String pathFtp,boolean completo) {
		try {
			
			String nombreArchivoComp  =cobranzaConsultasManejador.
					cargarArchivoCobra(true,pathArchivos,pathFtp,new Date(),"Saldo",completo);

			if("ERROR_ARCHIVO".equals(nombreArchivoComp)){
				System.out.println("Error en el cron de generacion de archivo Saldos");
			}else
				System.out.println("CRON ARCHIVOS COBRA EJECUTADO EXITOSAMENTE");
				
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	public void procesaDemo(String pathArchivos,String pathFtp,boolean completo) {
		try {
			
			String nombreArchivoComp  =cobranzaConsultasManejador.
					cargarArchivoCobra(true,pathArchivos,pathFtp,new Date(),"Demo",completo);

			if("ERROR_ARCHIVO".equals(nombreArchivoComp)){
				System.out.println("Error en el cron de generacion de archivo Demo");
			}else
				System.out.println("CRON ARCHIVOS COBRA EJECUTADO EXITOSAMENTE");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	public void depura(String pathArchivos) {
		try {
			
//			String pathArchivos ="C:\\ArchivoSiafa\\ArchivosCobra\\";//cobranzaConsultasManejador.consultarPathArchivos("PATH_ARCHIVO_COBRA");
			
			File f = new File(pathArchivos);
			
			File[] ficheros = f.listFiles();
			
			for(int i=0 ; i< ficheros.length;i++){
				if(!ficheros[i].isDirectory())
					ficheros[i].delete();
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}

	
}