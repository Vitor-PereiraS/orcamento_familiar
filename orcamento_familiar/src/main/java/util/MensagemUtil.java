package util;

import java.text.MessageFormat;
import java.util.ResourceBundle;

import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;
import javax.faces.context.FacesContext;

import exception.BusinessException;

public class MensagemUtil {

	 private static final String BUNDLE_VAR = "msg";

	    private static ResourceBundle getBundle() {
	        FacesContext context = FacesContext.getCurrentInstance();
	        return context.getApplication().getResourceBundle(context, BUNDLE_VAR);
	    }

	    public static String getTexto(String chave, Object... parametros) {
	        String mensagem = getBundle().getString(chave);
	        if (parametros != null && parametros.length > 0) {
	            return MessageFormat.format(mensagem, parametros);
	        }
	        return mensagem;
	    }

	    public static void adicionar(String chave, Object... parametros) {
	        String texto = getTexto(chave, parametros);
	        Severity severidade = resolverSeveridade(chave);
	        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidade, "Aviso! ", texto));
	    }

	    public static void adicionar(BusinessException e) {
	        adicionar(e.getChave(), e.getParametros());
	    }

	    private static Severity resolverSeveridade(String chave) {
	        if (chave == null) {
	            return FacesMessage.SEVERITY_INFO;
	        }
	        if (chave.endsWith("_err")) {
	            return FacesMessage.SEVERITY_ERROR;
	        }
	        if (chave.endsWith("_avs")) {
	            return FacesMessage.SEVERITY_WARN;
	        }
	        if (chave.endsWith("_ftl")) {
	            return FacesMessage.SEVERITY_FATAL;
	        }
	        return FacesMessage.SEVERITY_INFO;
	    }
	}
