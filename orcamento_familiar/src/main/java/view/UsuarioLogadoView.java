package view;

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

import dto.model.UsuarioModel;

@Named(value = "usuarioLogadoView")
@SessionScoped
public class UsuarioLogadoView implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private UsuarioModel usuario;

    public boolean isLogado() {
        return usuario != null && usuario.getId() != null;
    }

    public void limpar() {
        this.usuario = null;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }
}
