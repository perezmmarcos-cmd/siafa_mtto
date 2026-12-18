/*
 * CatalogBean.java
 *
 * Created on September 11, 2004, 6:08 PM
 */
package finanmadrid.forms.catalogos;

public class CatalogBean
{
    private String id;
    private String label;
    private String value;
    
    /** Creates a new instance of CatalogBean */
    public CatalogBean()
    {
    }
    
    /**
     * Getter for property id.
     * @return Value of property id.
     */
    public java.lang.String getId()
    {
        return id;
    }
    
    /**
     * Setter for property id.
     * @param id New value of property id.
     */
    public void setId(java.lang.String id)
    {
        this.id = id;
    }
    
    /**
     * Getter for property label.
     * @return Value of property label.
     */
    public java.lang.String getLabel()
    {
        return label;
    }
    
    /**
     * Setter for property label.
     * @param name New value of property label.
     */
    public void setLabel(java.lang.String label)
    {
        this.label = label;
    }
    
    /**
     * Getter for property value.
     * @return Value of property value.
     */
    public java.lang.String getValue()
    {
        return value;
    }
    
    /**
     * Setter for property value.
     * @param value New value of property value.
     */
    public void setValue(java.lang.String value)
    {
        this.value = value;
    }
    
}
