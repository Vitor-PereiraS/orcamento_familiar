package controller;

import java.io.Serializable;

import javax.enterprise.context.Dependent;
import javax.inject.Inject;

import Business.LoginBusiness;
import dto.model.UsuarioModel;
import exception.BusinessException;

@Dependent
public class LoginController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private LoginBusiness loginBusiness;

    public UsuarioModel autenticar(String login, String senha) throws BusinessException {
        return loginBusiness.autenticar(login, senha);
    }

}
