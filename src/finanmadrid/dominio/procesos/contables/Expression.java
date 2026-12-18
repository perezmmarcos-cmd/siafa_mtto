package finanmadrid.dominio.procesos.contables;

import finanmadrid.comun.dominio.parser.Parser;


public class Expression 
{
	public enum Expressions{OPERADOR,OPERANDO};
	
	private Expressions tp;
	private String name;
	private Number value;
	private char operador;
	
	public Expressions getTp() {
		return tp;
	}
	public void setTp(Expressions tp) {
		this.tp = tp;
	}
	public char getOperador() {
		return operador;
	}
	public void setOperador(char operador) {
		this.operador = operador;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
		value = Parser.mkDouble(getName());
	}
	public Number getValue() {
		return value;
	}
	public void setValue(Number value) {
		this.value = value;
	}
	
	
}
