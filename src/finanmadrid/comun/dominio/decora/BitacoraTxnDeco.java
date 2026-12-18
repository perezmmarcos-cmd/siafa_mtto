package finanmadrid.comun.dominio.decora;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;

public class BitacoraTxnDeco {
	
	
	public String getFechaTxn(FmatfTBitacoraTxns via) {
		if(via.getFechaTxn()== null)
			return "";
		return Parser.shDateHhMmm(via.getFechaTxn());
	}
	
	
	public String getDescripcion(FmatfTBitacoraTxns via) {
		if(via.getDescripcion()== null)
			return "";
		return via.getDescripcion();
	}
	
	public String getComportamientoInicial(FmatfTBitacoraTxns via) {
		if(via.getComportamientoInicial()== null)
			return "";
		return via.getComportamientoInicial();
	}
	
	public String getComportamientoFinal(FmatfTBitacoraTxns via) {
		if(via.getComportamientoFinal()== null)
			return "";
		return via.getComportamientoFinal();
	}
	
	public String getIdUsuario(FmatfTBitacoraTxns via) {
		if(via.getCatUsuarios()!=null){
		if(via.getCatUsuarios().getUsuario()== null)
			return "";
		return via.getCatUsuarios().getUsuario();
		}else{
			return "";
		}
		
	}
	
	public String getTipoTxn(FmatfTBitacoraTxns via) {
		if(via.getFmatfTTipoTxn() != null){
		if(via.getFmatfTTipoTxn().getDescripcion()== null)
			return "";
		return via.getFmatfTTipoTxn().getDescripcion();
		}else{
			return "";
		}
	}
	
	
	
	
}









