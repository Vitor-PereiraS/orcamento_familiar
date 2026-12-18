package Business;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.enterprise.context.Dependent;
import javax.inject.Inject;

import converter.ConverterDTOEntidades;
import dao.UsuarioDAO;
import dto.model.UsuarioModel;
import entity.Usuario;
import exception.BusinessException;

@Dependent
public class LoginBusiness  implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private UsuarioDAO usuarioDAO;
	
	 public UsuarioModel autenticar(String login, String senhaPura) throws BusinessException {
		 
		   if (login == null || login.trim().isEmpty() || senhaPura == null || senhaPura.isEmpty()) {
		        throw new BusinessException("msg_000_003_err");
		    }

		    Usuario usuario = usuarioDAO.buscarPorLogin(login);
		    byte[] hashDigitado = gerarHashSha512(senhaPura);

		    if (usuario == null || usuario.getSenha() == null) {
		        // Comparação dummy para manter o tempo parecido e evitar descobrir se o login existe
		        MessageDigest.isEqual(hashDigitado, new byte[64]);
		        throw new BusinessException("msg_000_003_err");
		    }

		    byte[] hashBanco = hexParaBytes(usuario.getSenha());

		    if (!MessageDigest.isEqual(hashDigitado, hashBanco)) {
		        throw new BusinessException("msg_000_003_err");
		    }
		 
	        UsuarioModel usuarioModel = ConverterDTOEntidades.ConverterEntidade(usuario);
	        return usuarioModel;
	    }

	    private byte[] gerarHashSha512(String texto) {
	        try {
	            MessageDigest md = MessageDigest.getInstance("SHA-512");
	            return md.digest(texto.getBytes(StandardCharsets.UTF_8));
	        } catch (NoSuchAlgorithmException e) {
	            throw new IllegalStateException("Algoritmo SHA-512 indisponível na JVM", e);
	        }
	    }

	    private byte[] hexParaBytes(String hex) {
	        int len = hex.length();
	        if (len % 2 != 0) {
	            return new byte[0];
	        }
	        byte[] data = new byte[len / 2];
	        for (int i = 0; i < len; i += 2) {
	            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
	                                 + Character.digit(hex.charAt(i + 1), 16));
	        }
	        return data;
	    }
	}