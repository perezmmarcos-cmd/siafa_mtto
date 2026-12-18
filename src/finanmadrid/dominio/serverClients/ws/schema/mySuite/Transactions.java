package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for Transactions.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * <p>
 * 
 * <pre>
 * &lt;simpleType name="Transactions"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="BASE"/&gt;
 *     &lt;enumeration value="NO_TRANSACTION"/&gt;
 *     &lt;enumeration value="CONVERT_NATIVE_XML"/&gt;
 *     &lt;enumeration value="GET_MTE_BATCH"/&gt;
 *     &lt;enumeration value="PROCESS_BATCH"/&gt;
 *     &lt;enumeration value="SYSTEM_REQUEST"/&gt;
 *     &lt;enumeration value="RECEIVE_BATCH"/&gt;
 *     &lt;enumeration value="ENROLL_CERT"/&gt;
 *     &lt;enumeration value="GET_XML"/&gt;
 *     &lt;enumeration value="GET_HTML"/&gt;
 *     &lt;enumeration value="GET_XML_AND_HTML"/&gt;
 *     &lt;enumeration value="CANCEL_XML"/&gt;
 *     &lt;enumeration value="MARK_XML_AS_PAID"/&gt;
 *     &lt;enumeration value="MARK_XML_AS_UNPAID"/&gt;
 *     &lt;enumeration value="SEARCH_BASIC"/&gt;
 *     &lt;enumeration value="GET_MONTHLY_REPORT"/&gt;
 *     &lt;enumeration value="GET_MONTHLY_REPORT_FOR_PROVIDER"/&gt;
 *     &lt;enumeration value="GET_FOLIOS_BY_RFC"/&gt;
 *     &lt;enumeration value="DOES_ASSIGNMENT_EXIST"/&gt;
 *     &lt;enumeration value="CANCEL_XML_BY_INTERNAL_ID"/&gt;
 *     &lt;enumeration value="ACTIVATE_ASSIGNMENT"/&gt;
 *     &lt;enumeration value="COUNT_ACTIVE_ASSIGNMENTS"/&gt;
 *     &lt;enumeration value="GET_DOCUMENT"/&gt;
 *     &lt;enumeration value="GET_DOCUMENT_RETENCIONES"/&gt;
 *     &lt;enumeration value="AUTHENTICATE_USER"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT"/&gt;
 *     &lt;enumeration value="DISTRIBUTE"/&gt;
 *     &lt;enumeration value="QUEUE_FOR_DISTRIBUTION"/&gt;
 *     &lt;enumeration value="GET_EFFECTIVE_RIGHTS"/&gt;
 *     &lt;enumeration value="EXEC_STORED_PROC"/&gt;
 *     &lt;enumeration value="GET_USER_INFO"/&gt;
 *     &lt;enumeration value="RECEIVE"/&gt;
 *     &lt;enumeration value="GET_PREVIEW"/&gt;
 *     &lt;enumeration value="RETRIEVE_DOCUMENT"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_PAID"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_NOT_PAID"/&gt;
 *     &lt;enumeration value="CANCEL_DOCUMENT"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_DELETED"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_NOT_DELETED"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_CANCELLED"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENT_AS_NOT_CANCELLED"/&gt;
 *     &lt;enumeration value="GET_ADDENDA_RECEIVERS"/&gt;
 *     &lt;enumeration value="REQUEST_PASSWORD_CHANGE"/&gt;
 *     &lt;enumeration value="CHANGE_DOCUMENT_SUCURSAL"/&gt;
 *     &lt;enumeration value="CREATE_ACCOUNT_AS_OWNER"/&gt;
 *     &lt;enumeration value="CREATE_PASSWORD"/&gt;
 *     &lt;enumeration value="PASSWORD_FORGOT"/&gt;
 *     &lt;enumeration value="CREATE_USER"/&gt;
 *     &lt;enumeration value="INCREMENT_BUNDLE_SIZE"/&gt;
 *     &lt;enumeration value="TIMBRAR"/&gt;
 *     &lt;enumeration value="LOOKUP_ISSUED_INTERNAL_ID"/&gt;
 *     &lt;enumeration value="VALIDATE_CERT"/&gt;
 *     &lt;enumeration value="BATCH_SERIAL_OPERATIONS"/&gt;
 *     &lt;enumeration value="PROCESS_LCO"/&gt;
 *     &lt;enumeration value="ENROLL_THIRD_PARTY_CERT"/&gt;
 *     &lt;enumeration value="CANCEL_CFDI"/&gt;
 *     &lt;enumeration value="UPDATE_ACCOUNT_DATA"/&gt;
 *     &lt;enumeration value="ASSIGN_ACCOUNT_REQUESTOR"/&gt;
 *     &lt;enumeration value="UPDATE_USER_DATA"/&gt;
 *     &lt;enumeration value="UPDATE_ADMIN_USER_DATA"/&gt;
 *     &lt;enumeration value="CREATE_ADMIN_USER"/&gt;
 *     &lt;enumeration value="UPSERT_GRAPHIC_REPRESENTATION"/&gt;
 *     &lt;enumeration value="LOOKUP_ISSUED_BATCH_AND_SERIAL"/&gt;
 *     &lt;enumeration value="CREATE_TIMBRAR_ACCOUNT"/&gt;
 *     &lt;enumeration value="CREATE_TIMBRAR_ISSUER_ACCOUNT"/&gt;
 *     &lt;enumeration value="LOOKUP_GUATEMALIAN_ISSUED"/&gt;
 *     &lt;enumeration value="CLOSE_MONTH"/&gt;
 *     &lt;enumeration value="SYSTEM_REQUEST1"/&gt;
 *     &lt;enumeration value="GET_ACUSE"/&gt;
 *     &lt;enumeration value="GRAPH_REQUEST"/&gt;
 *     &lt;enumeration value="CANCEL_SINGLE_CFDI"/&gt;
 *     &lt;enumeration value="CONFIG_REFRESH"/&gt;
 *     &lt;enumeration value="GET_TIMBRAR_ACCOUNT"/&gt;
 *     &lt;enumeration value="GET_TIMBRAR_ISSUER_ACCOUNTS"/&gt;
 *     &lt;enumeration value="CONTRACT_ACCEPTANCE"/&gt;
 *     &lt;enumeration value="CREATE_FACT_RENEWAL"/&gt;
 *     &lt;enumeration value="CREATE_TIMB_RENEWAL"/&gt;
 *     &lt;enumeration value="DELETE_FACT_RENEWAL"/&gt;
 *     &lt;enumeration value="DELETE_TIMB_RENEWAL"/&gt;
 *     &lt;enumeration value="MODIFY_FACT_RENEWAL"/&gt;
 *     &lt;enumeration value="MODIFY_TIMB_RENEWAL"/&gt;
 *     &lt;enumeration value="RECOVER_FACT_RENEWAL"/&gt;
 *     &lt;enumeration value="RECOVER_TIMB_RENEWAL"/&gt;
 *     &lt;enumeration value="SELECT_FACT_RENEWAL"/&gt;
 *     &lt;enumeration value="SELECT_TIMB_RENEWAL"/&gt;
 *     &lt;enumeration value="PREINVOICE_SELECT"/&gt;
 *     &lt;enumeration value="PREINVOICE_DELETE"/&gt;
 *     &lt;enumeration value="PREINVOICE_UPSERT"/&gt;
 *     &lt;enumeration value="VALIDATE_DOCUMENT"/&gt;
 *     &lt;enumeration value="ACTIVATE_ACCOUNT"/&gt;
 *     &lt;enumeration value="INACTIVATE_ACCOUNT"/&gt;
 *     &lt;enumeration value="DELETE_ACCOUNT"/&gt;
 *     &lt;enumeration value="ACTIVATE_TIMBRAR_ACCOUNT"/&gt;
 *     &lt;enumeration value="INACTIVATE_TIMBRAR_ACCOUNT"/&gt;
 *     &lt;enumeration value="DELETE_TIMBRAR_ACCOUNT"/&gt;
 *     &lt;enumeration value="GET_ACCOUNTS_CHANGES"/&gt;
 *     &lt;enumeration value="GET_TIMBRAR_ACCOUNTS_CHANGES"/&gt;
 *     &lt;enumeration value="GET_ACCOUNTSSALES_CHANGES"/&gt;
 *     &lt;enumeration value="GET_TIMBRAR_ACCOUNTSSALES_CHANGES"/&gt;
 *     &lt;enumeration value="SET_PASS_POLICY"/&gt;
 *     &lt;enumeration value="RECEIVE_EX"/&gt;
 *     &lt;enumeration value="VALIDATE_DOCUMENT_EX"/&gt;
 *     &lt;enumeration value="RETRIEVE_OBSERVATIONS"/&gt;
 *     &lt;enumeration value="TIMBRAR_RETENCIONES"/&gt;
 *     &lt;enumeration value="TIMBRAR_RETENCION"/&gt;
 *     &lt;enumeration value="CANCEL_SINGLE_RETENCIONES"/&gt;
 *     &lt;enumeration value="CANCEL_SINGLE_RETENCION"/&gt;
 *     &lt;enumeration value="CANCELAR_RETENCION"/&gt;
 *     &lt;enumeration value="FIRMAR_RETENCION"/&gt;
 *     &lt;enumeration value="END_SESSION_LOG"/&gt;
 *     &lt;enumeration value="CANCELAR_RETENCION_MYSUITE"/&gt;
 *     &lt;enumeration value="CANCELAR_RETENCION_SINGLE_MYSUITE"/&gt;
 *     &lt;enumeration value="AUTHENTICATE"/&gt;
 *     &lt;enumeration value="GET_WEB_SCREEN_MAINFRAME"/&gt;
 *     &lt;enumeration value="GET_HOME_CONTENT"/&gt;
 *     &lt;enumeration value="OBTAIN_TEMPLATE"/&gt;
 *     &lt;enumeration value="GET_USER_CREDENTIALS_HTML"/&gt;
 *     &lt;enumeration value="OBTAIN_TEMPLATE_COUNT"/&gt;
 *     &lt;enumeration value="RETRIEVE_DOCUMENT_HTML"/&gt;
 *     &lt;enumeration value="GET_DOC_DETAILS"/&gt;
 *     &lt;enumeration value="CANCEL_XML_BATCH"/&gt;
 *     &lt;enumeration value="GET_REPORTS"/&gt;
 *     &lt;enumeration value="GET_REPORT_DATA"/&gt;
 *     &lt;enumeration value="EXECUTE_REPORT"/&gt;
 *     &lt;enumeration value="PAY_XML"/&gt;
 *     &lt;enumeration value="PAY_XML_BATCH"/&gt;
 *     &lt;enumeration value="REDISTRIBUTE"/&gt;
 *     &lt;enumeration value="GET_EXCEL_LIST"/&gt;
 *     &lt;enumeration value="OBTAIN_TEMPLATE_CONFIG"/&gt;
 *     &lt;enumeration value="OBTAIN_TEMPLATE_FOR_PAYMENT"/&gt;
 *     &lt;enumeration value="USER_FORGOT"/&gt;
 *     &lt;enumeration value="GET_CLIENT_LIST"/&gt;
 *     &lt;enumeration value="GET_CLIENT_COUNT"/&gt;
 *     &lt;enumeration value="GET_BRANCH_LIST"/&gt;
 *     &lt;enumeration value="GET_BRANCH_COUNT"/&gt;
 *     &lt;enumeration value="SEND_XML_MAIL"/&gt;
 *     &lt;enumeration value="GET_PAYMENTS"/&gt;
 *     &lt;enumeration value="DELETE_PAYMENT"/&gt;
 *     &lt;enumeration value="GET_FISCAL_DATA"/&gt;
 *     &lt;enumeration value="SAVE_TEMPLATE_CONFIG"/&gt;
 *     &lt;enumeration value="UPSERT_BANK_ACCOUNTS"/&gt;
 *     &lt;enumeration value="DELETE_BANK_ACCOUNTS"/&gt;
 *     &lt;enumeration value="GET_USER_CREDENTIALS"/&gt;
 *     &lt;enumeration value="UPSERT_BRANCH"/&gt;
 *     &lt;enumeration value="INSERT_FISCAL_R"/&gt;
 *     &lt;enumeration value="UPDATE_FISCAL_R"/&gt;
 *     &lt;enumeration value="REMOVE_FISCAL_R"/&gt;
 *     &lt;enumeration value="RETRIEVE_ALL_FISCAL_R"/&gt;
 *     &lt;enumeration value="UPSERT_CLIENT"/&gt;
 *     &lt;enumeration value="DELETE_CLIENT"/&gt;
 *     &lt;enumeration value="GET_DESTINATION_LIST"/&gt;
 *     &lt;enumeration value="GET_DESTINATION_COUNT"/&gt;
 *     &lt;enumeration value="UPSERT_DESTINATION"/&gt;
 *     &lt;enumeration value="UPSERT_FISCAL_DATA"/&gt;
 *     &lt;enumeration value="GET_EMPLOYEE_LIST"/&gt;
 *     &lt;enumeration value="GET_EMPLOYEE_COUNT"/&gt;
 *     &lt;enumeration value="UPSERT_EMPLOYEE"/&gt;
 *     &lt;enumeration value="DELETE_EMPLOYEE"/&gt;
 *     &lt;enumeration value="GET_ASSOCIATED_ACCOUNTS_LIST"/&gt;
 *     &lt;enumeration value="GET_ASSOCIATED_ACCOUNTS_COUNT"/&gt;
 *     &lt;enumeration value="SET_ACCOUNT_ACTIVE_STATUS"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_DATA"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_RENEW_INFO"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_SERIAL_INFO"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_CERT_INFO"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_USER_LIST"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_USER_COUNT"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_BRANCH_ASSIGNMENT_LIST"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_BRANCH_ASSIGNMENT_COUNT"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_BY_OWNER"/&gt;
 *     &lt;enumeration value="CREATE_ACCOUNT"/&gt;
 *     &lt;enumeration value="GET_CLIENT_LIST_AUTOCOMPLETE"/&gt;
 *     &lt;enumeration value="GET_BRANCH_LIST_AUTOCOMPLETE"/&gt;
 *     &lt;enumeration value="GET_DESTINATION_LIST_AUTOCOMPLETE"/&gt;
 *     &lt;enumeration value="GET_CLIENT_BY_ID"/&gt;
 *     &lt;enumeration value="GET_BRANCH_BY_ID"/&gt;
 *     &lt;enumeration value="GET_DESTINATION_BY_ID"/&gt;
 *     &lt;enumeration value="GET_PRODUCT_LIST"/&gt;
 *     &lt;enumeration value="GET_PRODUCT_COUNT"/&gt;
 *     &lt;enumeration value="GET_PRODUCT_LIST_AUTOCOMPLETE"/&gt;
 *     &lt;enumeration value="GET_PRODUCT_BY_ID"/&gt;
 *     &lt;enumeration value="DELETE_PRODUCT"/&gt;
 *     &lt;enumeration value="UPSERT_PRODUCT"/&gt;
 *     &lt;enumeration value="CHANGE_USER_PASSWORD"/&gt;
 *     &lt;enumeration value="GET_FACTS"/&gt;
 *     &lt;enumeration value="GET_FACTS_COUNT"/&gt;
 *     &lt;enumeration value="RETRIEVE_BANK_ACCOUNT"/&gt;
 *     &lt;enumeration value="AMOUNT_TO_STRING"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENTS_AS_READ"/&gt;
 *     &lt;enumeration value="GET_UNREAD_COUNT"/&gt;
 *     &lt;enumeration value="GET_PAYMENTS_JSON"/&gt;
 *     &lt;enumeration value="CONVERT_NATIVE_XML_HTML"/&gt;
 *     &lt;enumeration value="MARK_DOCUMENTS_AS_READ_HTML"/&gt;
 *     &lt;enumeration value="GET_UNREAD_COUNT_HTML"/&gt;
 *     &lt;enumeration value="GET_ACUSE_RETENCIONES"/&gt;
 *     &lt;enumeration value="CANCEL_XML_HTML"/&gt;
 *     &lt;enumeration value="GET_ACCOUNT_INFO"/&gt;
 *     &lt;enumeration value="PROCESA_FACTURAS"/&gt;
 *     &lt;enumeration value="PROCESA_NOMINA"/&gt;
 *     &lt;enumeration value="DOCUMENT_ZIP"/&gt;
 *     &lt;enumeration value="AUTHENTICATE_FIEL"/&gt;
 *     &lt;enumeration value="UPDATE_ACCOUNT_OWNER"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "Transactions")
@XmlEnum
public enum Transactions {

	BASE("BASE"), NO_TRANSACTION("NO_TRANSACTION"), CONVERT_NATIVE_XML("CONVERT_NATIVE_XML"), GET_MTE_BATCH("GET_MTE_BATCH"), PROCESS_BATCH("PROCESS_BATCH"), SYSTEM_REQUEST("SYSTEM_REQUEST"), RECEIVE_BATCH(
			"RECEIVE_BATCH"), ENROLL_CERT("ENROLL_CERT"), GET_XML("GET_XML"), GET_HTML("GET_HTML"), GET_XML_AND_HTML("GET_XML_AND_HTML"), CANCEL_XML("CANCEL_XML"), MARK_XML_AS_PAID("MARK_XML_AS_PAID"), MARK_XML_AS_UNPAID(
			"MARK_XML_AS_UNPAID"), SEARCH_BASIC("SEARCH_BASIC"), GET_MONTHLY_REPORT("GET_MONTHLY_REPORT"), GET_MONTHLY_REPORT_FOR_PROVIDER("GET_MONTHLY_REPORT_FOR_PROVIDER"), GET_FOLIOS_BY_RFC(
			"GET_FOLIOS_BY_RFC"), DOES_ASSIGNMENT_EXIST("DOES_ASSIGNMENT_EXIST"), CANCEL_XML_BY_INTERNAL_ID("CANCEL_XML_BY_INTERNAL_ID"), ACTIVATE_ASSIGNMENT("ACTIVATE_ASSIGNMENT"), COUNT_ACTIVE_ASSIGNMENTS(
			"COUNT_ACTIVE_ASSIGNMENTS"), GET_DOCUMENT("GET_DOCUMENT"), GET_DOCUMENT_RETENCIONES("GET_DOCUMENT_RETENCIONES"), AUTHENTICATE_USER("AUTHENTICATE_USER"), GET_ACCOUNT("GET_ACCOUNT"), DISTRIBUTE(
			"DISTRIBUTE"), QUEUE_FOR_DISTRIBUTION("QUEUE_FOR_DISTRIBUTION"), GET_EFFECTIVE_RIGHTS("GET_EFFECTIVE_RIGHTS"), EXEC_STORED_PROC("EXEC_STORED_PROC"), GET_USER_INFO("GET_USER_INFO"), RECEIVE(
			"RECEIVE"), GET_PREVIEW("GET_PREVIEW"), RETRIEVE_DOCUMENT("RETRIEVE_DOCUMENT"), MARK_DOCUMENT_AS_PAID("MARK_DOCUMENT_AS_PAID"), MARK_DOCUMENT_AS_NOT_PAID("MARK_DOCUMENT_AS_NOT_PAID"), CANCEL_DOCUMENT(
			"CANCEL_DOCUMENT"), MARK_DOCUMENT_AS_DELETED("MARK_DOCUMENT_AS_DELETED"), MARK_DOCUMENT_AS_NOT_DELETED("MARK_DOCUMENT_AS_NOT_DELETED"), MARK_DOCUMENT_AS_CANCELLED(
			"MARK_DOCUMENT_AS_CANCELLED"), MARK_DOCUMENT_AS_NOT_CANCELLED("MARK_DOCUMENT_AS_NOT_CANCELLED"), GET_ADDENDA_RECEIVERS("GET_ADDENDA_RECEIVERS"), REQUEST_PASSWORD_CHANGE(
			"REQUEST_PASSWORD_CHANGE"), CHANGE_DOCUMENT_SUCURSAL("CHANGE_DOCUMENT_SUCURSAL"), CREATE_ACCOUNT_AS_OWNER("CREATE_ACCOUNT_AS_OWNER"), CREATE_PASSWORD("CREATE_PASSWORD"), PASSWORD_FORGOT(
			"PASSWORD_FORGOT"), CREATE_USER("CREATE_USER"), INCREMENT_BUNDLE_SIZE("INCREMENT_BUNDLE_SIZE"), TIMBRAR("TIMBRAR"), LOOKUP_ISSUED_INTERNAL_ID("LOOKUP_ISSUED_INTERNAL_ID"), VALIDATE_CERT(
			"VALIDATE_CERT"), BATCH_SERIAL_OPERATIONS("BATCH_SERIAL_OPERATIONS"), PROCESS_LCO("PROCESS_LCO"), ENROLL_THIRD_PARTY_CERT("ENROLL_THIRD_PARTY_CERT"), CANCEL_CFDI("CANCEL_CFDI"), UPDATE_ACCOUNT_DATA(
			"UPDATE_ACCOUNT_DATA"), ASSIGN_ACCOUNT_REQUESTOR("ASSIGN_ACCOUNT_REQUESTOR"), UPDATE_USER_DATA("UPDATE_USER_DATA"), UPDATE_ADMIN_USER_DATA("UPDATE_ADMIN_USER_DATA"), CREATE_ADMIN_USER(
			"CREATE_ADMIN_USER"), UPSERT_GRAPHIC_REPRESENTATION("UPSERT_GRAPHIC_REPRESENTATION"), LOOKUP_ISSUED_BATCH_AND_SERIAL("LOOKUP_ISSUED_BATCH_AND_SERIAL"), CREATE_TIMBRAR_ACCOUNT(
			"CREATE_TIMBRAR_ACCOUNT"), CREATE_TIMBRAR_ISSUER_ACCOUNT("CREATE_TIMBRAR_ISSUER_ACCOUNT"), LOOKUP_GUATEMALIAN_ISSUED("LOOKUP_GUATEMALIAN_ISSUED"), CLOSE_MONTH("CLOSE_MONTH"), @XmlEnumValue("SYSTEM_REQUEST1")
	SYSTEM_REQUEST_1("SYSTEM_REQUEST1"), GET_ACUSE("GET_ACUSE"), GRAPH_REQUEST("GRAPH_REQUEST"), CANCEL_SINGLE_CFDI("CANCEL_SINGLE_CFDI"), CONFIG_REFRESH("CONFIG_REFRESH"), GET_TIMBRAR_ACCOUNT(
			"GET_TIMBRAR_ACCOUNT"), GET_TIMBRAR_ISSUER_ACCOUNTS("GET_TIMBRAR_ISSUER_ACCOUNTS"), CONTRACT_ACCEPTANCE("CONTRACT_ACCEPTANCE"), CREATE_FACT_RENEWAL("CREATE_FACT_RENEWAL"), CREATE_TIMB_RENEWAL(
			"CREATE_TIMB_RENEWAL"), DELETE_FACT_RENEWAL("DELETE_FACT_RENEWAL"), DELETE_TIMB_RENEWAL("DELETE_TIMB_RENEWAL"), MODIFY_FACT_RENEWAL("MODIFY_FACT_RENEWAL"), MODIFY_TIMB_RENEWAL(
			"MODIFY_TIMB_RENEWAL"), RECOVER_FACT_RENEWAL("RECOVER_FACT_RENEWAL"), RECOVER_TIMB_RENEWAL("RECOVER_TIMB_RENEWAL"), SELECT_FACT_RENEWAL("SELECT_FACT_RENEWAL"), SELECT_TIMB_RENEWAL(
			"SELECT_TIMB_RENEWAL"), PREINVOICE_SELECT("PREINVOICE_SELECT"), PREINVOICE_DELETE("PREINVOICE_DELETE"), PREINVOICE_UPSERT("PREINVOICE_UPSERT"), VALIDATE_DOCUMENT("VALIDATE_DOCUMENT"), ACTIVATE_ACCOUNT(
			"ACTIVATE_ACCOUNT"), INACTIVATE_ACCOUNT("INACTIVATE_ACCOUNT"), DELETE_ACCOUNT("DELETE_ACCOUNT"), ACTIVATE_TIMBRAR_ACCOUNT("ACTIVATE_TIMBRAR_ACCOUNT"), INACTIVATE_TIMBRAR_ACCOUNT(
			"INACTIVATE_TIMBRAR_ACCOUNT"), DELETE_TIMBRAR_ACCOUNT("DELETE_TIMBRAR_ACCOUNT"), GET_ACCOUNTS_CHANGES("GET_ACCOUNTS_CHANGES"), GET_TIMBRAR_ACCOUNTS_CHANGES("GET_TIMBRAR_ACCOUNTS_CHANGES"), GET_ACCOUNTSSALES_CHANGES(
			"GET_ACCOUNTSSALES_CHANGES"), GET_TIMBRAR_ACCOUNTSSALES_CHANGES("GET_TIMBRAR_ACCOUNTSSALES_CHANGES"), SET_PASS_POLICY("SET_PASS_POLICY"), RECEIVE_EX("RECEIVE_EX"), VALIDATE_DOCUMENT_EX(
			"VALIDATE_DOCUMENT_EX"), RETRIEVE_OBSERVATIONS("RETRIEVE_OBSERVATIONS"), TIMBRAR_RETENCIONES("TIMBRAR_RETENCIONES"), TIMBRAR_RETENCION("TIMBRAR_RETENCION"), CANCEL_SINGLE_RETENCIONES(
			"CANCEL_SINGLE_RETENCIONES"), CANCEL_SINGLE_RETENCION("CANCEL_SINGLE_RETENCION"), CANCELAR_RETENCION("CANCELAR_RETENCION"), FIRMAR_RETENCION("FIRMAR_RETENCION"), END_SESSION_LOG(
			"END_SESSION_LOG"), CANCELAR_RETENCION_MYSUITE("CANCELAR_RETENCION_MYSUITE"), CANCELAR_RETENCION_SINGLE_MYSUITE("CANCELAR_RETENCION_SINGLE_MYSUITE"), AUTHENTICATE("AUTHENTICATE"), GET_WEB_SCREEN_MAINFRAME(
			"GET_WEB_SCREEN_MAINFRAME"), GET_HOME_CONTENT("GET_HOME_CONTENT"), OBTAIN_TEMPLATE("OBTAIN_TEMPLATE"), GET_USER_CREDENTIALS_HTML("GET_USER_CREDENTIALS_HTML"), OBTAIN_TEMPLATE_COUNT(
			"OBTAIN_TEMPLATE_COUNT"), RETRIEVE_DOCUMENT_HTML("RETRIEVE_DOCUMENT_HTML"), GET_DOC_DETAILS("GET_DOC_DETAILS"), CANCEL_XML_BATCH("CANCEL_XML_BATCH"), GET_REPORTS("GET_REPORTS"), GET_REPORT_DATA(
			"GET_REPORT_DATA"), EXECUTE_REPORT("EXECUTE_REPORT"), PAY_XML("PAY_XML"), PAY_XML_BATCH("PAY_XML_BATCH"), REDISTRIBUTE("REDISTRIBUTE"), GET_EXCEL_LIST("GET_EXCEL_LIST"), OBTAIN_TEMPLATE_CONFIG(
			"OBTAIN_TEMPLATE_CONFIG"), OBTAIN_TEMPLATE_FOR_PAYMENT("OBTAIN_TEMPLATE_FOR_PAYMENT"), USER_FORGOT("USER_FORGOT"), GET_CLIENT_LIST("GET_CLIENT_LIST"), GET_CLIENT_COUNT("GET_CLIENT_COUNT"), GET_BRANCH_LIST(
			"GET_BRANCH_LIST"), GET_BRANCH_COUNT("GET_BRANCH_COUNT"), SEND_XML_MAIL("SEND_XML_MAIL"), GET_PAYMENTS("GET_PAYMENTS"), DELETE_PAYMENT("DELETE_PAYMENT"), GET_FISCAL_DATA("GET_FISCAL_DATA"), SAVE_TEMPLATE_CONFIG(
			"SAVE_TEMPLATE_CONFIG"), UPSERT_BANK_ACCOUNTS("UPSERT_BANK_ACCOUNTS"), DELETE_BANK_ACCOUNTS("DELETE_BANK_ACCOUNTS"), GET_USER_CREDENTIALS("GET_USER_CREDENTIALS"), UPSERT_BRANCH(
			"UPSERT_BRANCH"), INSERT_FISCAL_R("INSERT_FISCAL_R"), UPDATE_FISCAL_R("UPDATE_FISCAL_R"), REMOVE_FISCAL_R("REMOVE_FISCAL_R"), RETRIEVE_ALL_FISCAL_R("RETRIEVE_ALL_FISCAL_R"), UPSERT_CLIENT(
			"UPSERT_CLIENT"), DELETE_CLIENT("DELETE_CLIENT"), GET_DESTINATION_LIST("GET_DESTINATION_LIST"), GET_DESTINATION_COUNT("GET_DESTINATION_COUNT"), UPSERT_DESTINATION("UPSERT_DESTINATION"), UPSERT_FISCAL_DATA(
			"UPSERT_FISCAL_DATA"), GET_EMPLOYEE_LIST("GET_EMPLOYEE_LIST"), GET_EMPLOYEE_COUNT("GET_EMPLOYEE_COUNT"), UPSERT_EMPLOYEE("UPSERT_EMPLOYEE"), DELETE_EMPLOYEE("DELETE_EMPLOYEE"), GET_ASSOCIATED_ACCOUNTS_LIST(
			"GET_ASSOCIATED_ACCOUNTS_LIST"), GET_ASSOCIATED_ACCOUNTS_COUNT("GET_ASSOCIATED_ACCOUNTS_COUNT"), SET_ACCOUNT_ACTIVE_STATUS("SET_ACCOUNT_ACTIVE_STATUS"), GET_ACCOUNT_DATA(
			"GET_ACCOUNT_DATA"), GET_ACCOUNT_RENEW_INFO("GET_ACCOUNT_RENEW_INFO"), GET_ACCOUNT_SERIAL_INFO("GET_ACCOUNT_SERIAL_INFO"), GET_ACCOUNT_CERT_INFO("GET_ACCOUNT_CERT_INFO"), GET_ACCOUNT_USER_LIST(
			"GET_ACCOUNT_USER_LIST"), GET_ACCOUNT_USER_COUNT("GET_ACCOUNT_USER_COUNT"), GET_ACCOUNT_BRANCH_ASSIGNMENT_LIST("GET_ACCOUNT_BRANCH_ASSIGNMENT_LIST"), GET_ACCOUNT_BRANCH_ASSIGNMENT_COUNT(
			"GET_ACCOUNT_BRANCH_ASSIGNMENT_COUNT"), GET_ACCOUNT_BY_OWNER("GET_ACCOUNT_BY_OWNER"), CREATE_ACCOUNT("CREATE_ACCOUNT"), GET_CLIENT_LIST_AUTOCOMPLETE("GET_CLIENT_LIST_AUTOCOMPLETE"), GET_BRANCH_LIST_AUTOCOMPLETE(
			"GET_BRANCH_LIST_AUTOCOMPLETE"), GET_DESTINATION_LIST_AUTOCOMPLETE("GET_DESTINATION_LIST_AUTOCOMPLETE"), GET_CLIENT_BY_ID("GET_CLIENT_BY_ID"), GET_BRANCH_BY_ID("GET_BRANCH_BY_ID"), GET_DESTINATION_BY_ID(
			"GET_DESTINATION_BY_ID"), GET_PRODUCT_LIST("GET_PRODUCT_LIST"), GET_PRODUCT_COUNT("GET_PRODUCT_COUNT"), GET_PRODUCT_LIST_AUTOCOMPLETE("GET_PRODUCT_LIST_AUTOCOMPLETE"), GET_PRODUCT_BY_ID(
			"GET_PRODUCT_BY_ID"), DELETE_PRODUCT("DELETE_PRODUCT"), UPSERT_PRODUCT("UPSERT_PRODUCT"), CHANGE_USER_PASSWORD("CHANGE_USER_PASSWORD"), GET_FACTS("GET_FACTS"), GET_FACTS_COUNT(
			"GET_FACTS_COUNT"), RETRIEVE_BANK_ACCOUNT("RETRIEVE_BANK_ACCOUNT"), AMOUNT_TO_STRING("AMOUNT_TO_STRING"), MARK_DOCUMENTS_AS_READ("MARK_DOCUMENTS_AS_READ"), GET_UNREAD_COUNT(
			"GET_UNREAD_COUNT"), GET_PAYMENTS_JSON("GET_PAYMENTS_JSON"), CONVERT_NATIVE_XML_HTML("CONVERT_NATIVE_XML_HTML"), MARK_DOCUMENTS_AS_READ_HTML("MARK_DOCUMENTS_AS_READ_HTML"), GET_UNREAD_COUNT_HTML(
			"GET_UNREAD_COUNT_HTML"), GET_ACUSE_RETENCIONES("GET_ACUSE_RETENCIONES"), CANCEL_XML_HTML("CANCEL_XML_HTML"), GET_ACCOUNT_INFO("GET_ACCOUNT_INFO"), PROCESA_FACTURAS("PROCESA_FACTURAS"), PROCESA_NOMINA(
			"PROCESA_NOMINA"), DOCUMENT_ZIP("DOCUMENT_ZIP"), AUTHENTICATE_FIEL("AUTHENTICATE_FIEL"), UPDATE_ACCOUNT_OWNER("UPDATE_ACCOUNT_OWNER");
	private final String value;

	Transactions(String v) {
		value = v;
	}

	public String value() {
		return value;
	}

	public static Transactions fromValue(String v) {
		for (Transactions c : Transactions.values()) {
			if (c.value.equals(v)) {
				return c;
			}
		}
		throw new IllegalArgumentException(v);
	}

}
