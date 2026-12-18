package finanmadrid.actions.apertura.pmorales.accionistas;

import finanmadrid.comun.dominio.parser.Parser;

public class MenuAccionistaWrapper {
	private Long idAccionista;
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;
	private String cargoPublico;
	private Long participacion;
	private String regimen;
	
	public String getRegimen() {
		return regimen;
	}

	public void setRegimen(String regimen) {
		this.regimen = regimen;
	}

	public String getCargoPublicoSN()
	{
		if(Parser.isCad(this.getCargoPublico())) {
			return "(x)SI   ( )NO";
		}
		return     "( )SI   (X)NO";
	}
	
	public String getFullName(){
		StringBuilder fullName =  new StringBuilder();
		
		fullName.append(nombre);
		fullName.append(" ");
		fullName.append(paterno);
		fullName.append(" ");
		fullName.append(materno);
		
		return fullName.toString();
	}
	
	public String getFullNameParternFirst(){
		StringBuilder fullName =  new StringBuilder();
		
		fullName.append(paterno);
		fullName.append(" ");
		fullName.append(materno);
		fullName.append(" ");
		fullName.append(nombre);
		
		return fullName.toString();
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Long getParticipacion() {
		return participacion;
	}
	public void setParticipacion(Long participacion) {
		this.participacion = participacion;
	}
	public Long getIdAccionista() {
		return idAccionista;
	}
	public void setIdAccionista(Long idAccionista) {
		this.idAccionista = idAccionista;
	}
	public String getCargoPublico() {
		return cargoPublico;
	}
	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}
	
	
}
