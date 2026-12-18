package org.fmm.validaciones;

import java.math.BigDecimal;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DecimalSizeValidator implements ConstraintValidator<DecimalSize, Number> {

    final static public String message = "error.min";
    
    private Integer min;
    private Integer max;

    public DecimalSizeValidator() {}
    
    
    public DecimalSizeValidator(int min, int max) {
        this.min = min;
        this.max = max;
    }

    @Override
    public void initialize(DecimalSize constraintAnnotation) {
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }

	@Override
	public boolean isValid(Number arg0, ConstraintValidatorContext arg1) {
		if (arg0 == null) {
			return true;
		}
		
		BigDecimal numero = null;
		if (arg0 instanceof Double) {
			numero = BigDecimal.valueOf((Double)arg0);
		} else if (arg0 instanceof Float) {
			numero = BigDecimal.valueOf((Float)arg0);
		} else if (arg0 instanceof Long) {
			numero = BigDecimal.valueOf((Long)arg0);
		} else if (arg0 instanceof Integer) {
			numero = BigDecimal.valueOf((Integer)arg0);
		} else {
			numero = BigDecimal.valueOf((Long)arg0);
		}
		
		String doubleString = numero.toPlainString();

		String[] doubleStringArray = doubleString.split("\\.");

		if (doubleStringArray.length == 2) {

			String decimal = doubleStringArray[1];

			if (decimal.length() < min) {
				return false;
			} else {
				if (decimal.length() > max) {
					return false;
				}
			}
		}

		return true;
	}

}
