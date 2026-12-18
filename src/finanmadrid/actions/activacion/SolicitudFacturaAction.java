package finanmadrid.actions.activacion;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.Reportes.GenerarReporte;
import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

@SuppressWarnings("unchecked")
public class SolicitudFacturaAction extends SiafaAction {

	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;

	public void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ActivacionForm forma = (ActivacionForm) form;

		try {
			Map<String, String> map = new HashMap<String, String>();

            Operaciones operacion = (Operaciones) siafaManejador.findById(Long.valueOf(forma.getIdOper()), Operaciones.class);
            Long idProsOper = operacion.getProspectoOperaciones().getIdProsOper();

            SimpleDateFormat formateador = new SimpleDateFormat("EEEE ',' dd 'de' MMMM 'de' yyyy", new Locale("ES"));
            
            String fechaLugar = formateador.format(operacion.getFechaFirma()) + ". México,DF.";

            VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(idProsOper, VwClientesProspecto.class);
            TipoPersona tp = TipoPersona.getTipoPersonaById(vwClientesProspecto.getTp());
            
            Domicilios domicilio = null;
            domicilio = domiciliosManejador.consultarDomicilioFiscal(vwClientesProspecto.getProspectoOperaciones().getIdProsOper());
            if(domicilio == null){
                domicilio = domiciliosManejador.consultarDomicilioActualTitular(vwClientesProspecto.getProspectoOperaciones().getIdProsOper());
            }
            
            List<Telefonos> listTelefonos = telefonosManejador.consultarTelefonos(vwClientesProspecto.getIdProsOper(), vwClientesProspecto.getIdPersona(), tp, Long.valueOf(1));

            Prospecto prospectoF = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, TipoAccesorio.FACTURA.getIdLong(), SiafaConstantes.ACTIVO);
            String isFacturado = String.valueOf(prospectoF.getId().getIdAccesorio());

            map.put("fechaLugar", fechaLugar);
            map.put("numContrato", String.valueOf(operacion.getNumeroContrato()));
            map.put("nombre", vwClientesProspecto.getNombre());
            
            map.put("rfc", vwClientesProspecto.getRfc());
            map.put("facturado", isFacturado);

            CatEstados edo = null;

                  List<Cp> cp = (List<Cp>) siafaManejador.findByProperties(Cp.class, " catEstados.cveEstado = ? and catCiudades.cveCiudad = ? and cp = ?", domicilio.getCatEstados().getCveEstado(), domicilio.getCatCiudades().getCveCiudad(), domicilio.getCp());
                  edo = (CatEstados) siafaManejador.findById(cp.get(0).getCatEstados().getCveEstado(), CatEstados.class);
                  map.put("entidadFederativa", edo.getDescripcion());
                  map.put("municipio", cp.get(0).getMunicipio());
                  map.put("calle", domicilio.getCalle());
                  map.put("numExterior", domicilio.getNumeroExt());
                  map.put("numInterior", domicilio.getNumeroInt());
                  map.put("colonia", domicilio.getColDesc());
                  map.put("cp", domicilio.getCp());

            if (TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
                  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?",
                             idProsOper, TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), SiafaConstantes.ACTIVO, TipoPersona.MORAL.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong());
                  ProspectosMorales prospectosMorales = (ProspectosMorales) siafaManejador.findById(prospecto.getId().getIdAccesorio(), ProspectosMorales.class);
                  map.put("curp", "-------");
                  map.put("correo", prospectosMorales.getCorreo());
                  map.put("nombreCompleto", vwClientesProspecto.getNombre());
                  map.put("apPaterno", "");
                  map.put("apMaterno", "");
            }
            if (TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
                  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?",
                             idProsOper, TipoAccesorio.PROSPECTO_FISICO.getIdLong(), SiafaConstantes.ACTIVO, TipoPersona.FISICA.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong());
                  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findById(prospecto.getId().getIdAccesorio(), ProspectosFisicos.class);
                  map.put("curp", prospectosFisicos.getCurp());
                  map.put("correo", prospectosFisicos.getCorreo());
                  map.put("nombreCompleto", vwClientesProspecto.getNombre() + " " + vwClientesProspecto.getPaterno() + " " + vwClientesProspecto.getMaterno());
                  map.put("apPaterno", vwClientesProspecto.getPaterno());
                  map.put("apMaterno", vwClientesProspecto.getMaterno());
            }

            
            String telefonos = "";

            for (Telefonos telefono : listTelefonos) {
                  if (telefono.getCatTipoTelefonos().getCveTipoTelefono() == 1) {
                       telefonos = "(" + telefono.getLada() + ") " + telefono.getTelefono() + " ";
                  }
            }
            map.put("telefono", telefonos);

            ServletContext appsServletContext = (ServletContext) request.getSession().getServletContext();
            String path = appsServletContext.getRealPath(File.separator) + "reportes/jasper/solicitudFactura.jasper";
            path = path.replace("\\.\\", "\\");
            String pathImage = appsServletContext.getRealPath(File.separator) + "images/logo.gif";
            pathImage = pathImage.replace("\\.\\", "\\");
            map.put("logo", pathImage);
            GenerarReporte.developPdf(request, response, new ArrayList(), map, path, "solicitudFacturaPDF");
		} catch (Exception e) {
			e.printStackTrace();
			forma.setErrores(SiafaHandlerException.handler(e));
		}
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosService) {
		this.domiciliosManejador = domiciliosService;
	}

	public void setTelefonosManejador(TelefonosService telefonosService) {
		this.telefonosManejador = telefonosService;
	}

	
}
