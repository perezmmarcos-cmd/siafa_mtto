package finanmadrid.persistencia.ext.dao;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import oracle.jdbc.driver.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.criterion.Projections;

import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class ProspectoOperacionesExtDAO extends ProspectoOperacionesDAO implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(ProspectoOperacionesDAO.class);
 
    public int maxIdProspectoOperaciones() {
    	log.debug("finding maxId ProspectoOperaciones");
    	Criteria cite = getSession().createCriteria(ProspectoOperaciones.class);
    	cite.setProjection(Projections.max("id"));
    	Long maxId = (Long) cite.uniqueResult();
    	if(maxId == null)
    		return 1;
    	return maxId.intValue() + 1;
    }
    
    public String traeAvalMor(int n, long id){
  	  String datos[] = new String[20];
  	  
  	  Connection con = getSession().connection();
  	  
  	  try {
  	   CallableStatement cs = con.prepareCall("{? = call fmatf_f_avales_morales(?)}");
  	   cs.registerOutParameter(1, OracleTypes.CURSOR);
  	   cs.setFloat(2, id);
  	   cs.executeQuery();
  	   Object o = cs.getObject(1);
  	   ResultSet rs = (ResultSet)o;
  	   while(rs.next()){
  		  
  		   datos[0]= rs.getString(1);    		   
  		   datos[1]= rs.getString(2);
  		   datos[2]= rs.getString(3);
  		   datos[3]= rs.getString(4);
  		   datos[4]= rs.getString(5);
  		   datos[5]= rs.getString(6);
  		   datos[6]= rs.getString(7);
  		   datos[7]= rs.getString(8);
  		   datos[8]= rs.getString(9);
  		   datos[9]= rs.getString(10);
  		   datos[10]= rs.getString(11);
  		   datos[11]= rs.getString(12);
  		   datos[12]= rs.getString(13);
  		   datos[13]= rs.getString(14);
  		   datos[14]= rs.getString(15);
  		   datos[15]= rs.getString(16);
  		   datos[16]= rs.getString(17);
  		   datos[17]= rs.getString(18);
  		   datos[18]= rs.getString(19);
  		   datos[19]= rs.getString(20);
  		
  	
  	   }
  	   rs.close(); 
  	   cs.close();
  	   
  	  } catch (SQLException e) {
  	   e.printStackTrace();
  	  } 

  	  String idoper = datos[0];
  	  String operMoral = String.valueOf(id);

  	  if(idoper != null)
  	  {
  		if (idoper.equalsIgnoreCase(operMoral))
  		   {
  		    return  datos[n];
  	       }else 
  		  return "";
  	  }else
  	   	return "";      	  
  	  }    

   public String cargarDatos(Long oper)
   {		
		 String id= null;
		  Connection con = getSession().connection();
		  
		  try {
	   CallableStatement cs = con.prepareCall("{? = call fmatf_f_avales_morales(?)}");
	   cs.registerOutParameter(1, OracleTypes.CURSOR);
	   cs.setFloat(2, oper);
	   cs.executeQuery();
	   Object o = cs.getObject(1);
	   ResultSet rs = (ResultSet)o;
	   while(rs.next()){
		   
		   id = rs.getString(1);
		
	    }

	   rs.close(); 
	   cs.close();
	  
	   return id; 

		 
    } catch (SQLException e) {
     	   e.printStackTrace();
    	  }    	   	    	  
    	  return id;
    	 }

	public ProspectoOperaciones attachDirty(ProspectoOperaciones instance) {
		log.debug("attaching dirty ProspectoOperaciones instance");
		try {
			if 	(instance.getIdProsOper() == null){
				instance.setIdProsOper(new Long(maxIdProspectoOperaciones()));
			}
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
			return instance;
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	
	public BigDecimal obtenerSeguroAutoExterno(Long idProsOper){	
		return (BigDecimal)getSession().createSQLQuery(
		" select coo.plazo from prospecto_operaciones o  "+
		" inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper  "+
		" inner join cotizaciones coo on vw.id_cotizacion = coo.id_cotizacion "+
		" where o.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public String obtenerTipoPolizaProspecto(Long idProsOper){	
		return (String)getSession().createSQLQuery(
		" select cat.descripcion from prospecto_operaciones pro  "+
		" inner join fmatf_t_cat_tipo_poliza cat on pro.id_tipo_poliza = cat.id_tipo_poliza   "+
		" where pro.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public BigDecimal obtenerTipoIdBroker(Long idProsOper){	
		return (BigDecimal)getSession().createSQLQuery(
		" select pro.id_tipo_broker from prospecto_operaciones pro  "+
		" where  pro.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	
} 