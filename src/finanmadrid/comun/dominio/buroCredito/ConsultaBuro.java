package finanmadrid.comun.dominio.buroCredito;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.SegmentoAu;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.SegmentoDireccion;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.SegmentoEncabezado;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.SegmentoEs;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.SegmentoNombre;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.buroCredito.autenticacion.util.AutenticaBuroUtil;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.util.ClienteSocket;

public class ConsultaBuro {
	private static final Log log = LogFactory.getLog(ConsultaBuro.class);

	private Consulta consultaLinea = new Consulta();

	/**
	 * @param args
	 */
	public void enviarConsultaAutenticacion(AutenticacionBean autenticacionBean,String condicionalTime_out,String time_out) throws FinanMadridException {
		Etiqueta etiqueta = new Etiqueta();

		// SEGMENTO AU
		SegmentoAu segmentoAu = new SegmentoAu();
		etiqueta = new Etiqueta("02", "Tarjeta de credito", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_FIJO, "1", autenticacionBean
						.getTarjetaCredito(), 4);
		segmentoAu.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("04", "Ultimos 4 digitos",
				Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_VARIABLE, "4",
				autenticacionBean.getUltimosDigitos(), 5);
		segmentoAu.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("07", "Credito hipotecario",
				Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "1",
				autenticacionBean.getCreditoHipotecario(), 6);
		segmentoAu.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("11", "Credito automotriz", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_FIJO, "1", autenticacionBean
						.getCreditoAutomotriz(), 7);
		segmentoAu.setEtiqueta(etiqueta);

		// SEGMENTO DE ENCABEZADO INTL
		SegmentoEncabezado segmentoEncabezado = new SegmentoEncabezado(autenticacionBean.getUsuarioServicioBuro(),autenticacionBean.getPasswordServicioBuro());

		// SEGMENTO NOMBRE
		SegmentoNombre segmentoNombre = new SegmentoNombre();

		etiqueta = new Etiqueta("PN", "Apellido paterno", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
						.getApellidoPaterno(), 1);
		segmentoNombre.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("00", "Apellido materno", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
						.getApellidoMaterno(), 2);
		segmentoNombre.setEtiqueta(etiqueta);

		
		CatParametrosExtDAO catPar= new CatParametrosExtDAO(); 
		CatParametros catParametros =catPar.findParam(SiafaConstantes.SWITCH_NOMBRE_CLIENTE_BURO);
		if("ACTIVO".equals(catParametros.getValor())){

			/////////////////////////////

		    String str = autenticacionBean.getPrimerNombre();
		    String nombre1 = "";
		    String nombre2 = "";
		    
	        String[] newStr = str.split("\\s+");
	        for (int i = 0; i < newStr.length; i++) {
	        	if(i==0){
	        		nombre1 = newStr[i];
	        	}else{
	        		nombre2 = nombre2 + newStr[i]+" ";	        		
	        	}
	        }
	        nombre2 = nombre2.trim();
	        
			etiqueta = new Etiqueta("02", "Primer nombre", Etiqueta.TIPO_ALFA,
					Etiqueta.FORMATO_VARIABLE, "26", nombre1, 4);
			segmentoNombre.setEtiqueta(etiqueta);

			if(!"".equals(nombre2)){
				etiqueta = new Etiqueta("03", "Segundo nombre", Etiqueta.TIPO_ALFA,
						Etiqueta.FORMATO_VARIABLE, "26", nombre2, 5);
				segmentoNombre.setEtiqueta(etiqueta);
			}
	        //////////////////////////
			
		}else{
			etiqueta = new Etiqueta("02", "Primer nombre", Etiqueta.TIPO_ALFA,
					Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
							.getPrimerNombre(), 4);
			segmentoNombre.setEtiqueta(etiqueta);
			
		}

		etiqueta = new Etiqueta("05", "RFC", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "13", autenticacionBean.getRfc(), 7);
		segmentoNombre.setEtiqueta(etiqueta);

		// SEGMENTO DIRECCION
		SegmentoDireccion segmentoDireccion = new SegmentoDireccion();

		etiqueta = new Etiqueta("PA", "Dirección", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean
						.getDireccion(), 1);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("02", "Municipio", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean
						.getMunicipio(), 4);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("03", "Ciudad", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean.getCiudad(),
				5);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("04", "Estado", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "4", autenticacionBean.getEstado(),
				6);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("05", "Código Postal", Etiqueta.TIPO_NUMERICO,
				Etiqueta.FORMATO_FIJO, "5",
				autenticacionBean.getCodigoPostal(), 7);
		segmentoDireccion.setEtiqueta(etiqueta);

//		etiqueta = new Etiqueta("13", "Pais", Etiqueta.TIPO_ALFANUMERICO,
//				Etiqueta.FORMATO_FIJO, "2",
//				autenticacionBean.getPais(), 14);
//		segmentoDireccion.setEtiqueta(etiqueta);

		
		// SEGMENTO ES
		SegmentoEs segmentoEs = new SegmentoEs();

		String trailer = AutenticaBuroUtil.longitudCadena(segmentoAu.segmentoToString()
				+ segmentoEncabezado.segmentoToString() + segmentoNombre.segmentoToString()
				+ segmentoDireccion.segmentoToString());
		etiqueta = new Etiqueta("1", "Longitud de transmisión",
				Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "9", "ES05"
						+ trailer, 1);
		segmentoEs.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("10", "Marca de fin", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_FIJO, "6", "0002**", 2);
		segmentoEs.setEtiqueta(etiqueta);

		// OBTENER CADENA PARA REALIZAR CONSULTA
		// AUTENTICACION EN LINEA
		consultaLinea.getSegmentos().add(segmentoAu);
		consultaLinea.getSegmentos().add(segmentoEncabezado);
		consultaLinea.getSegmentos().add(segmentoNombre);
		consultaLinea.getSegmentos().add(segmentoDireccion);
		consultaLinea.getSegmentos().add(segmentoEs);

		consultaLinea.parsearConsulta();
		try{
			// EJECUTAR CONSULTA
			consultaLinea.setRespuesta(ClienteSocket.enviarPeticionString(autenticacionBean.getHostServicioBuro(),autenticacionBean.getPuertoServicioBuro(),consultaLinea
					.getCadenaConsulta(),condicionalTime_out,time_out));
		}catch(FinanMadridException fme){
			log.error("Enviando consulta (en Línea) a socket de BC, " + fme.getArgs()[0]);
			consultaLinea.setRespuesta("4");
			throw fme;
		}catch(Exception e){
			log.error("Enviando consulta (en Línea) a socket de BC, "+ e.getMessage());
			consultaLinea.setRespuesta("4");
			throw new FinanMadridException("error.general", "Enviando consulta (en Línea) a socket de BC, " + e.getMessage());
		}
		
	}

	public void enviarConsultaOriginal(AutenticacionBean autenticacionBean,String condicionalTime_out,String time_out) throws FinanMadridException {
		Etiqueta etiqueta = new Etiqueta();

		// SEGMENTO DE ENCABEZADO INTL
		SegmentoEncabezado segmentoEncabezado = new SegmentoEncabezado(autenticacionBean.getUsuarioServicioBuro(),autenticacionBean.getPasswordServicioBuro());

		// SEGMENTO NOMBRE
		SegmentoNombre segmentoNombre = new SegmentoNombre();

		etiqueta = new Etiqueta("PN", "Apellido paterno", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
						.getApellidoPaterno(), 1);
		segmentoNombre.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("00", "Apellido materno", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
						.getApellidoMaterno(), 2);
		segmentoNombre.setEtiqueta(etiqueta);
		
		CatParametrosExtDAO catPar= new CatParametrosExtDAO(); 
		CatParametros catParametros =catPar.findParam(SiafaConstantes.SWITCH_NOMBRE_CLIENTE_BURO);
		if("ACTIVO".equals(catParametros.getValor())){

			/////////////////////////////

		    String str = autenticacionBean.getPrimerNombre();
		    String nombre1 = "";
		    String nombre2 = "";
		    
	        String[] newStr = str.split("\\s+");
	        for (int i = 0; i < newStr.length; i++) {
	        	if(i==0){
	        		nombre1 = newStr[i];
	        	}else{
	        		nombre2 = nombre2 + newStr[i]+" ";	        		
	        	}
	        }
	        nombre2 = nombre2.trim();
	        
			etiqueta = new Etiqueta("02", "Primer nombre", Etiqueta.TIPO_ALFA,
					Etiqueta.FORMATO_VARIABLE, "26", nombre1, 4);
			segmentoNombre.setEtiqueta(etiqueta);

			if(!"".equals(nombre2)){
				etiqueta = new Etiqueta("03", "Segundo nombre", Etiqueta.TIPO_ALFA,
						Etiqueta.FORMATO_VARIABLE, "26", nombre2, 5);
				segmentoNombre.setEtiqueta(etiqueta);				
			}
	        //////////////////////////
			
		}else{
			etiqueta = new Etiqueta("02", "Primer nombre", Etiqueta.TIPO_ALFA,
					Etiqueta.FORMATO_VARIABLE, "26", autenticacionBean
							.getPrimerNombre(), 4);
			segmentoNombre.setEtiqueta(etiqueta);
			
		}

		etiqueta = new Etiqueta("05", "RFC", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "13", autenticacionBean.getRfc(), 7);
		segmentoNombre.setEtiqueta(etiqueta);

		// SEGMENTO DIRECCION
		SegmentoDireccion segmentoDireccion = new SegmentoDireccion();

		etiqueta = new Etiqueta("PA", "Dirección", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean
						.getDireccion(), 1);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("02", "Municipio", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean
						.getMunicipio(), 4);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("03", "Ciudad", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "40", autenticacionBean.getCiudad(),
				5);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("04", "Estado", Etiqueta.TIPO_ALFANUMERICO,
				Etiqueta.FORMATO_VARIABLE, "4", autenticacionBean.getEstado(),
				6);
		segmentoDireccion.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("05", "Código Postal", Etiqueta.TIPO_NUMERICO,
				Etiqueta.FORMATO_FIJO, "5",
				autenticacionBean.getCodigoPostal(), 7);
		segmentoDireccion.setEtiqueta(etiqueta);
		
//		etiqueta = new Etiqueta("13", "Pais", Etiqueta.TIPO_ALFANUMERICO,
//				Etiqueta.FORMATO_FIJO, "2",
//				autenticacionBean.getPais(), 14);
//		segmentoDireccion.setEtiqueta(etiqueta);

		// SEGMENTO ES
		SegmentoEs segmentoEs = new SegmentoEs();

		String trailer = AutenticaBuroUtil.longitudCadena(segmentoEncabezado.segmentoToString() + segmentoNombre.segmentoToString()
				+ segmentoDireccion.segmentoToString());
		etiqueta = new Etiqueta("1", "Longitud de transmisión",
				Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "9", "ES05"
						+ trailer, 1);
		segmentoEs.setEtiqueta(etiqueta);

		etiqueta = new Etiqueta("10", "Marca de fin", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_FIJO, "6", "0002**", 2);
		segmentoEs.setEtiqueta(etiqueta);

		// OBTENER CADENA PARA REALIZAR CONSULTA
		// AUTENTICACION POR ORIGINAL
		consultaLinea.getSegmentos().add(segmentoEncabezado);
		consultaLinea.getSegmentos().add(segmentoNombre);
		consultaLinea.getSegmentos().add(segmentoDireccion);
		consultaLinea.getSegmentos().add(segmentoEs);

		consultaLinea.parsearConsulta();
		try{
			// EJECUTAR CONSULTA
			consultaLinea.setRespuesta(ClienteSocket.enviarPeticionString(autenticacionBean.getHostServicioBuro(),autenticacionBean.getPuertoServicioBuro(),consultaLinea
					.getCadenaConsulta(),condicionalTime_out,time_out));
		}catch(Exception e){
			log.error("Enviando consulta (por original) a socket de BC, " + e.getMessage());
			e.printStackTrace();
			consultaLinea.setRespuesta("4");
			throw new FinanMadridException("error.general", "Enviando consulta (por original) a socket de BC, " + e.getMessage());
		}
	}
	
	public Consulta getConsultaLinea() {
		return consultaLinea;
	}

	public void setConsultaLinea(Consulta consultaLinea) {
		this.consultaLinea = consultaLinea;
	}

}
