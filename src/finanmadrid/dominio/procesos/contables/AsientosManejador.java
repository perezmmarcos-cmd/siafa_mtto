package finanmadrid.dominio.procesos.contables;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

import finanmadrid.comun.dominio.parser.Parser;

public class AsientosManejador 
{
	private String equa;
	
	private Queue<Double> opers;
	private Queue<String> operators;
	
	private List<Object> vos;
	
	public AsientosManejador()
	{
		vos = new ArrayList<Object>();
		opers =  new ArrayBlockingQueue<Double>(10);
		operators =  new ArrayBlockingQueue<String>(10);
		equa = "";
		oper1 = null;
		oper2 = null;
		operator = "";
	}

	public void classer()
	{
		String oper = "";
		boolean started = false;
		for(int i=0; i<equa.length(); i++)
		{	
			char c = equa.charAt(i);
			if(c=='+' || c=='*' || c=='-' || c=='/' || c=='(' || c==')') 
			{
				if(started == true)
				{
					vos.add(Parser.mkDouble(oper));
					oper = "";
					started = false;
				}
				vos.add(c);
				continue;
			}
			started = true;
			oper += c;
		}
		if(started == true)
		{
			vos.add(Parser.mkDouble(oper));
		}
	}
	
	private String operator;
	private Double oper1;
	private Double oper2;
	
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	
	private void complete()
	{
		if(!opers.isEmpty())
		{
			if(oper1== null)
				oper1 = opers.poll();
			if(oper2== null)
				oper2 = opers.poll();
		}
		if(!operators.isEmpty() && !Parser.isCad(operator))
			operator = operators.poll();
		if(oper1 != null && oper2 != null && Parser.isCad(operator))
			solve();
	}
	
	private void solve()
	{
		if(oper1 == null || oper2 == null || !Parser.isCad(operator))
			return;
		if(operator.equals("+"))
			oper1 += oper2;
		else if(operator.equals("*"))
			oper1 *= oper2;
		else if(operator.equals("-"))
			oper1 -= oper2;
		else if(operator.equals("/"))
			oper1 /= oper2;
		this.oper2 = null;
		this.operator = "";
	}
	
	public double redex()
	{
		for(Object vo : vos)
		{	
			if(vo == null)
				continue;
			if(vo instanceof Double)
			{
				if(oper1 != null && oper2 != null)
					solve();
				if(oper1 == null)
					oper1 = (Double)vo;
				else if(oper2 == null)
					oper2 = (Double)vo;
			} else if(((Character)vo).charValue()=='+' || ((Character)vo).charValue()=='*' || ((Character)vo).charValue()=='-' || 
				((Character)vo).charValue()=='/')
			{
				operator = "" + (Character)vo;
			} else if(((Character)vo).charValue()=='(') {
				if(oper1 != null)
				{
					opers.add(oper1);
					oper1 = null;
				}
				if(Parser.isCad(operator))
				{
					operators.add(operator);
					operator = "";
				}
			} else if(((Character)vo).charValue()==')') {
				complete();
			}
			solve();
		}
		try{
			return oper1.doubleValue();
		}catch(Exception e){
			return 0;
		}
		
	}
	public String getEqua() {
		return equa;
	}
	public void setEqua(String equa) {
		this.equa = equa;
	}

	public List<Object> getVos() {
		return vos;
	}

	public void setVos(List<Object> vos) {
		this.vos = vos;
	}
}
