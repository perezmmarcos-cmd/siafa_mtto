package finanmadrid.persistencia.ext.pojo;

import java.text.SimpleDateFormat;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class ProspectosFisicosExt 
{
	private ProspectosFisicos pFis = null;
	private SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	
	public String getCargoPublicoSN()
	{
		if(Parser.isCad(pFis.getCargoPublico())) {
			return "(x)SI   ( )NO";
		}
		return     "( )SI   (X)NO";
	}
	
	public String getCargoPublico()
	{
		if(Parser.isCad(pFis.getCargoPublico()))
			return pFis.getCargoPublico();
		return "";
	}
	
	public ProspectosFisicosExt (ProspectosFisicos pFis)
	{
		this.pFis = pFis;
	}
	public ProspectosFisicos getPFis() {
		return pFis;
	}
	public void setPFis(ProspectosFisicos fis) {
		pFis = fis;
	}
	public String getNacionDesc()
	{
		if(pFis.getCatNacionalidades() == null || pFis.getCatNacionalidades().getDescripcion() == null)
			return "";
		return pFis.getCatNacionalidades().getDescripcion();
		
	}
	public String getSexo()
	{
		if(pFis.getSexo() == null)
			return "";
		if(pFis.getSexo().equals("M"))
			return "MASCULINO";
		return "FEMENINO";			
	}
	
	public String getSexoSeg()
	{
		if(pFis.getSexo() == null)
			return "";
		if(pFis.getSexo().equals("M"))
			return "1";
		return "0";			
	}

	public String getEdoCiv()
	{
		if(pFis.getCatEstadosCivil() == null)
			return "";
		return pFis.getCatEstadosCivil().getDescripcion();
	}
	public String getSitVive()
	{
		if(pFis.getCatSituacionVivienda() == null)
			return "";
		return pFis.getCatSituacionVivienda().getDescripcion();
	}
	public String getFIniContra()
	{
		if(pFis.getContratoActual() == null)
			return "";
		return sFormat.format(pFis.getContratoActual());
	}
	public Long getTiempoTrabajandoEmpresa()
	{
		if(pFis.getContratoActual() == null)
			return 0L;
		return Parser.getAge(pFis.getContratoActual());
	}
	public Long getTiempoTrabajandoEmpresaMeses()
	{
		if(pFis.getContratoActual() == null)
			return 0L;
		return Parser.getMeses(pFis.getContratoActual());
	}
	
	public Long getAniosTrabajando()
	{
		if(pFis.getInicioLaboral() == null)
			return 0L;
		return Parser.getAge(pFis.getInicioLaboral());
	}
	
	public Long getMesesTrabajando()
	{
		if(pFis.getInicioLaboral() == null)
			return 0L;
		return Parser.getMeses(pFis.getInicioLaboral());
	}	
	
	public String getFIniLabora()
	{
		if(pFis.getInicioLaboral() == null)
			return "";
		return sFormat.format(pFis.getInicioLaboral());
	}
	public String getCorreo()
	{
		if(pFis.getCorreo() == null)
			return "";
		return pFis.getCorreo();
	}
	public String getProfesion()
	{
		if(pFis.getCatProfesiones() == null)
			return "";
		return pFis.getCatProfesiones().getDescripcion();
	}
	public String getDescNac()
	{
		if(pFis.getCatEstados() != null)
			return pFis.getCatEstados().getDescripcion();
		return "";
	}
	public String getCurp()
	{
		if(pFis.getCurp() == null)
			return "";
		return pFis.getCurp();
	}
	
	public String getEstudios()
	{
		if(pFis.getCatEstudios() == null || pFis.getCatEstudios().getDescripcion() == null)
			return "";
		return pFis.getCatEstudios().getDescripcion();
	}
}
