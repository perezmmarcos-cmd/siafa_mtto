package finanmadrid.crones;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.excel.GeneradorExcel;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.fmm.sc.ftp.FTPUtil;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

public class ReporteScreeningPldCron extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteScreeningPldCron.class);
	
	private PldService pldManejador;
	
	public void reporteScreening(){
		try{
			String nombreArchivo = "Screening";
//			File nuevo = new File("Screening.xls");
//			CatParametrosExtDAO catParam = new CatParametrosExtDAO();
//			CatParametros cp = catParam.findById(SiafaConstantes.PATH_ARCHIVOS_SCREENING);
			String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_SCREENING);
			List<SqlReporteScreening> lstScreening = pldManejador.consultaScreening();
			
			generadorExcel.generarArchivoSinFecha(Archivos.SCREENING, pathParam, lstScreening);
			FTPUtil.enviarArchivoFTP(pathParam, nombreArchivo, 4);
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public GeneradorExcel getGeneradorExcel() {
		return generadorExcel;
	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}

}
