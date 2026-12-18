package view;

import java.io.Serializable;

import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

import controller.LoginController;
import dto.model.UsuarioModel;
import exception.BusinessException;
import util.MensagemUtil;

@Named(value = "loginView")
@ViewScoped
public class LoginView implements Serializable {

	private static final long serialVersionUID = 1L;

	private String login;
	private String senha;
	private boolean expirado;

	@Inject
	private LoginController loginController;

	@Inject
	private UsuarioLogadoView usuarioLogadoView;

	public String entrar() {
		try {
			UsuarioModel usuarioAutenticado = loginController.autenticar(login, senha);

			// Troca o ID da sessão (prevenção de Session Fixation)
			ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
			HttpServletRequest request = (HttpServletRequest) ec.getRequest();
			request.getSession(true);
			request.changeSessionId();

			// Armazena o usuário na sessão e redireciona
			usuarioLogadoView.setUsuario(usuarioAutenticado);

			return "/lancamentos.xhtml?faces-redirect=true";
		} catch (BusinessException e) {
			MensagemUtil.adicionar(e.getChave(), e.getParametros());
			return null;
		} finally {
			// Limpa a senha da memória imediatamente
			this.senha = null;
		}
	}

	public String sair() {
		usuarioLogadoView.limpar();
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
		return "/login.xhtml?faces-redirect=true";
	}
	
	public void verificarExpiracao() {
	    if (expirado) {
	        MensagemUtil.adicionar("msg_000_002_avs");
	    }
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public boolean isExpirado() {
		return expirado;
	}

	public void setExpirado(boolean expirado) {
		this.expirado = expirado;
	}
	
	
}
