package finanmadrid.beans.solicitud.fisica;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class ConyugeBean 
{
	private Prospecto accCony = null;
	private Fisicas fisicas = null;
	private ProspectosFisicos prospectosFisicos = null;
	private Prospecto accProsFisico = null;
	private Empleos empleos = null;
	private Prospecto accEmpleo = null;
	private InfEconomicaFisica infEconomicaFisica = null;
	private Prospecto accInfEconFisica = null;
	private String edadConyuge;
	
	public Fisicas getFisicas() {
		return fisicas;
	}
	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}
	public ProspectosFisicos getProspectosFisicos() {
		return prospectosFisicos;
	}
	public void setProspectosFisicos(ProspectosFisicos prospectosFisicos) {
		this.prospectosFisicos = prospectosFisicos;
	}
	public Prospecto getAccProsFisico() {
		return accProsFisico;
	}
	public void setAccProsFisico(Prospecto accProsFisico) {
		this.accProsFisico = accProsFisico;
	}
	public Empleos getEmpleos() {
		return empleos;
	}
	public void setEmpleos(Empleos empleos) {
		this.empleos = empleos;
	}
	public Prospecto getAccEmpleo() {
		return accEmpleo;
	}
	public void setAccEmpleo(Prospecto accEmpleo) {
		this.accEmpleo = accEmpleo;
	}
	public InfEconomicaFisica getInfEconomicaFisica() {
		return infEconomicaFisica;
	}
	public void setInfEconomicaFisica(InfEconomicaFisica infEconomicaFisica) {
		this.infEconomicaFisica = infEconomicaFisica;
	}
	public Prospecto getAccInfEconFisica() {
		return accInfEconFisica;
	}
	public void setAccInfEconFisica(Prospecto accInfEconFisica) {
		this.accInfEconFisica = accInfEconFisica;
	}
	public Prospecto getAccCony() {
		return accCony;
	}
	public void setAccCony(Prospecto accCony) {
		this.accCony = accCony;
	}
	public String getEdadConyuge(){
		edadConyuge = String.valueOf(Parser.calcularEdad(fisicas.getFechaNacimiento())) + " años";
		return edadConyuge;
	}
}
