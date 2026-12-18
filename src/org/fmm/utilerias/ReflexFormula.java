package org.fmm.utilerias;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

import org.apache.commons.lang.StringUtils;
import org.fmm.utilerias.Expression.Expressions;

public class ReflexFormula {
	
	private List<Expression> equation;
	private Queue<Number> opers;
	private Queue<String> operators;
	private String equa;
	private Number oper1;
	private Number oper2;
	private String operator;

	public void assignValue(String name, Number value) {
		for (Expression exp : equation) {
			switch (exp.getTp()) {
			case OPERADOR:
				continue;
			case OPERANDO:
				if (exp.getName().equals(name)) {
					exp.setValue(value);
				}
				break;
			}
		}
	}

	private void classExpressions() {
		String oper = "";
		for (int i = 0; i < equa.length(); i++) {
			char c = equa.charAt(i);
			if (c == '+' || c == '*' || c == '-' || c == '/' || c == '(' || c == ')') {
				if (oper.length() > 0) {
					Expression exp = new Expression();
					exp.setTp(Expressions.OPERANDO);
					exp.setName(oper);
					equation.add(exp);
					oper = "";
				}
				Expression exp = new Expression();
				exp.setTp(Expressions.OPERADOR);
				exp.setOperador(c);
				equation.add(exp);
				continue;
			}
			if (c != ' ')
				oper += c;
		}
		if (oper.length() > 0) {
			Expression exp = new Expression();
			exp.setTp(Expressions.OPERANDO);
			exp.setName(oper);
			equation.add(exp);
		}
	}

	public ReflexFormula() {
		equation = new ArrayList<Expression>();
		opers = new ArrayBlockingQueue<Number>(10);
		operators = new ArrayBlockingQueue<String>(10);
		equa = "";
		oper1 = null;
		oper2 = null;
		operator = "";
	}

	private void complete() {
		if (!opers.isEmpty()) {
			if (oper1 == null)
				oper1 = opers.poll();
			if (oper2 == null)
				oper2 = opers.poll();
		}
		//if (!operators.isEmpty() && !Parser.isCad(operator)) {
		if (!operators.isEmpty() && StringUtils.isBlank(operator) ) {
			operator = operators.poll();
		}
//		if (oper1 != null && oper2 != null && Parser.isCad(operator)) {
		if (oper1 != null && oper2 != null && StringUtils.isNotBlank(operator)) {
			solve();
		}
	}

	private void solve() {
//		if (oper1 == null || oper2 == null || !Parser.isCad(operator))
		if (oper1 != null && oper2 != null && StringUtils.isBlank(operator)) 
			return;
		if (operator.equals("+"))
			oper1 = oper1.doubleValue() + oper2.doubleValue();
		else if (operator.equals("*"))
			oper1 = oper1.doubleValue() * oper2.doubleValue();
		else if (operator.equals("-"))
			oper1 = oper1.doubleValue() - oper2.doubleValue();
		else if (operator.equals("/"))
			oper1 = oper1.doubleValue() / oper2.doubleValue();
		this.oper2 = null;
		this.operator = "";
	}

	public double redex() {
		for (Expression exp : equation) {
			if (exp == null)
				continue;

			switch (exp.getTp()) {
			case OPERADOR:
				if (exp.getOperador() == '+' || exp.getOperador() == '*' || exp.getOperador() == '-' || exp.getOperador() == '/') {
					operator = "" + exp.getOperador();
				} else if (exp.getOperador() == '(') {
					if (oper1 != null) {
						opers.add(oper1);
						oper1 = null;
					}
//					if (Parser.isCad(operator)) {
					if (StringUtils.isNotBlank(operator)) { 
						operators.add(operator);
						operator = "";
					}
				} else if (exp.getOperador() == ')') {
					complete();
				}
				break;
			case OPERANDO:
				if (oper1 != null && oper2 != null)
					solve();
				if (oper1 == null)
					oper1 = exp.getValue();
				else if (oper2 == null)
					oper2 = exp.getValue();
				break;
			}
			solve();
		}
		try {
			return oper1.doubleValue();
		} catch (Exception e) {
			return 0;
		}
	}

	public String getEqua() {
		return equa;
	}

	public void setEqua(String equa) {
		this.equa = equa;
		classExpressions();
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}
}
