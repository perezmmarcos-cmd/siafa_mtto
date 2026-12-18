package hildebrando.framework.ui.tags;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.BodyContent;
import javax.servlet.jsp.tagext.BodyTagSupport;

/**
 * Etiqueta JSP que soporta la asignación del formato númerico
 *
 * <p>El FormatTag se emplea para asignar formato
 * a una cadena de texto convirtiendola en una fecha valida,
 * un valor decimal o un valor monetario. El atributo de formato
 * se define para conseguir un formato especifico mientras el cuerpo de la etiqueta
 * se formatea de acuerdo a él</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

public class FormatTag extends BodyTagSupport 
{
	private static final long serialVersionUID = 1L;

/**
   * Locale objeto para la internacionalizacion del contenido
   */
  private Locale locale;

  /**
   * Tag atributo para el formateo de una cadena.
   */
  protected int format;

  /**
   * constante Static para el formateo de fecha
   */
  public final static int DATE_LONG = 0;

  /**
   * constante Static para el formateo de numeros
   */
  public final static int NUMERIC_DECIMAL = 1;

  /**
   * constante Static para el formateo de numeros
   */
  public final static int NUMERIC_ROUNDED = 2;

  /**
   * constante Static para el formateo de monedas
   */
  public final static int NUMERIC_CURRENCY = 3;

  /**
   * Constructor. Designa por default la localidad del objeto locale.
   */
  public FormatTag() {
    locale = Locale.getDefault();
  }

  /**
   * Metodo para asignar el valor de locale.
   *
   * @param locale Locale
   */
  public void setLocale(Locale locale) {
    this.locale = locale;
  }

  /**
   * Proceso para el cuerpo del Tag
   *
   * @throws JspTagException
   * @return int
   */
  public int doAfterBody() throws JspTagException {
    try {
      BodyContent body = getBodyContent();
      JspWriter out = body.getEnclosingWriter();

      /*Obtiene el valor de entrada */
      String textValue = body.getString().trim();

      /*Arroja el valor formateado  */
      out.println(formatValue(textValue));
    }
    catch (IOException e) {
      throw new JspTagException(e.toString());
    }
    return SKIP_BODY;
  }

  /**
   * Finaliza el proceso del Tag
   *
   * @throws JspTagException
   * @return int
   */
  public int doEndTag() throws JspTagException {
    return EVAL_PAGE;
  }

  /**
   * Da formato a la cadena de entrada y lo regresa con un formato numerico
   * @param _input cadena con un numero sin formato
   * @return String cadena con el valor formateado
   */
  private String formatValue (String _input)
  {
    String formattedValue = "";

    try {
      switch (format) {
        case DATE_LONG: {
          Calendar cal = Calendar.getInstance();
          cal.setTime(DateFormat.getDateInstance(DateFormat.SHORT).parse(_input));
          SimpleDateFormat df = new SimpleDateFormat("EEE, MMM d, yyyy");
          formattedValue = df.format(cal.getTime());
          break;
        }
        case NUMERIC_DECIMAL: {
          DecimalFormat dcf = (DecimalFormat) NumberFormat.getInstance(locale);
            dcf.setMinimumFractionDigits(2);
            dcf.setMaximumFractionDigits(2);
          formattedValue = dcf.format(dcf.parse(_input));
          break;
        }
        case NUMERIC_ROUNDED: {
          DecimalFormat dcf = (DecimalFormat) NumberFormat.getInstance(locale);
            dcf.setMinimumFractionDigits(0);
            dcf.setMaximumFractionDigits(0);
          formattedValue = dcf.format(dcf.parse(_input));
          break;
        }
        case NUMERIC_CURRENCY: {
          float f = Float.parseFloat(_input);
          DecimalFormat dcf = (DecimalFormat) NumberFormat.getCurrencyInstance();
          formattedValue = dcf.format(f);
          break;
        }
      }
    }
    catch (Exception e) {
      e.printStackTrace();
      Logger.log(Logger.ERROR , "Exception in FormatTag.java method formatValue()");
    }

    return formattedValue;
  }

  /**
   * Metodo para obtener el valor de format
   * @return format
   */
  public int getFormat ()
  {
    return this.format;
  }

  /**
   * Metodo para colocar el valor de format
   *
   * @param _format int
   */
  public void setFormat (int _format)
  {
    this.format = _format;
  }

}
