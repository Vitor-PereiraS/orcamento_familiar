package Business;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.Dependent;
import javax.inject.Inject;

import converter.ConverterDTOEntidades;
import dao.UsuarioDAO;
import dto.model.UsuarioModel;
import entity.Usuario;

@Dependent
public class UsuarioBusiness implements Serializable {

	private static final long serialVersionUID = 1L;
	@Inject
	private UsuarioDAO usuarioDAO;

	public UsuarioModel salvar(UsuarioModel usuarioModel) throws Exception {

		Usuario usuario = ConverterDTOEntidades.ConverterDTO(usuarioModel);
		usuarioDAO.salvar(usuario);
		return ConverterDTOEntidades.ConverterEntidade(usuario);
	}

	public UsuarioModel findById(Long id) {
		Usuario usuario = usuarioDAO.findById(id);
		UsuarioModel usuarioModel = ConverterDTOEntidades.ConverterEntidade(usuario);

		if (usuario == null) {
		}

		return usuarioModel;
	}

	public void excluir(UsuarioModel usuarioModel) {
		Usuario usuario = usuarioDAO.findById(usuarioModel.getId());
		if (usuario == null) {
		}

		usuarioDAO.deleteById(usuario.getId());
	}

	public List<UsuarioModel> findAll() {
		List<UsuarioModel> listaUsuarioModel = new ArrayList<>();

		List<Usuario> listaUsuario = usuarioDAO.findAll();

		for (Usuario user : listaUsuario) {
			listaUsuarioModel.add(ConverterDTOEntidades.ConverterEntidade(user));
		}

		return listaUsuarioModel;
	}

	private void validarUsuario(UsuarioModel usuario) {

	}

}
