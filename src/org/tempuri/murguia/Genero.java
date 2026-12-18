
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Genero.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="Genero">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="Masculino"/>
 *     &lt;enumeration value="Femenino"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "Genero")
@XmlEnum
public enum Genero {

    @XmlEnumValue("Masculino")
    MASCULINO("Masculino"),
    @XmlEnumValue("Femenino")
    FEMENINO("Femenino");
    private final String value;

    Genero(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static Genero fromValue(String v) {
        for (Genero c: Genero.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
