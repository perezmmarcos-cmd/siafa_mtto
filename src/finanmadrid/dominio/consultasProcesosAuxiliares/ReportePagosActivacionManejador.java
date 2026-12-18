package finanmadrid.dominio.consultasProcesosAuxiliares;

import hildebrando.framework.util.Fechas;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import finanmadrid.comun.dominio.Manejador;
import finanmadrid.persistencia.DAO.VwRptPagosActivaDAO;
import finanmadrid.persistencia.pojo.VwRptPagosActiva;
@SuppressWarnings("unchecked")
public class ReportePagosActivacionManejador extends Manejador 
{
	
	public String path = "C:\\Ruben\\SW\\";
	public String nombre = "";
	
	public String generaInterbancario(){
		nombre = obtenNombre("BANCOINT");
		VwRptPagosActivaDAO vwRptPagosActivaDAO = new VwRptPagosActivaDAO();
		escribeArchivo(vwRptPagosActivaDAO.findAll(),path+nombre,"1");
		return nombre;
	}
	
	public String generaTerceros(){
		nombre = obtenNombre("BANCOTER");
		VwRptPagosActivaDAO vwRptPagosActivaDAO = new VwRptPagosActivaDAO();
		escribeArchivo(vwRptPagosActivaDAO.findAll(),path+nombre,"2");
		return nombre;
	}
	
	public List generaDatos(){
		VwRptPagosActivaDAO vwRptPagosActivaDAO = new VwRptPagosActivaDAO();
		return vwRptPagosActivaDAO.findAll();
	}
	
	public String obtenNombre(String tipo){
		//Date fecha = new Date();
		String nombre = tipo+"_"+Fechas.strFormateaFecha(new Date(), "dd-MM-yyyy h:mm:ss", false).replace(":", "_")+".txt";
		return nombre;		
	}
	
	public void escribeArchivo(List datos,String ruta,String tipo){
		FileWriter escribir;
		File fichero = new File(ruta);
		try{			
		    escribir = new FileWriter( fichero );
		    for (Iterator iter = datos.iterator(); iter.hasNext();) {
		    	VwRptPagosActiva datoPago = (VwRptPagosActiva) iter.next();
		    	if (tipo.equals("1"))
		    		escribir.write(datoPago.getId().getLayinterbancario());
		    	else
		    		escribir.write(datoPago.getId().getLaytransferencia());
		    	escribir.write('\n');
		    }
		    escribir.close();
		}catch(IOException e){
			e.printStackTrace();
		}
	}

}
