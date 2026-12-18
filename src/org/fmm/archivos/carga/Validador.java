package org.fmm.archivos.carga;

import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.Valid;
import javax.validation.Validation;
import javax.validation.ValidationException;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
/**
 * 
 * @author AMARROQUIN
 *
 */
public class Validador<T> {

	protected final String SEPARADOR = "|";
	
	private Validator validator;
	
	@Valid
	private T objetoAValidar;
	
	
	
	public Validador() {
		super();
		ValidatorFactory factoryValidator = Validation.buildDefaultValidatorFactory();
		this.validator = factoryValidator.getValidator();
		
	}

	/**
	 * 
	 * @throws ValidationException
	 */
	public  void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		
	}
	
	public void aplicarValidacionesTipoDato(T objetoAValidar) throws ValidationException {
		this.objetoAValidar = objetoAValidar;
		
		Set<ConstraintViolation<T>> constraintViolations = validator.validate(objetoAValidar);
		if (!constraintViolations.isEmpty()){
			StringBuilder mensajesError = new  StringBuilder();
			for (ConstraintViolation<T> constraintViolation : constraintViolations) {
				mensajesError.append(constraintViolation.getPropertyPath());
				mensajesError.append(" | ");
				mensajesError.append(constraintViolation.getMessage());
				mensajesError.append("; ");
			}
			throw new ValidationException(mensajesError.toString());
		}
	}


}
