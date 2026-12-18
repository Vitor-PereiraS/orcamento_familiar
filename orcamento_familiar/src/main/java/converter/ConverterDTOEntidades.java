package converter;

import dto.model.AnexoModel;
import dto.model.LancamentoModel;
import dto.model.ParametroModel;
import dto.model.UsuarioModel;
import entity.Anexo;
import entity.Lancamento;
import entity.Parametro;
import entity.Usuario;

public class ConverterDTOEntidades {

	public static Lancamento ConverterDTO(LancamentoModel lancamentoModel) {
		Lancamento lancamento = new Lancamento();
		lancamento.setDataLancamento(lancamentoModel.getData());
		lancamento.setTitulo(lancamentoModel.getTitulo());
		lancamento.setNatureza(lancamentoModel.getNatureza());
		lancamento.setFormaPagamento(lancamentoModel.getForma());
		lancamento.setEscopo(lancamentoModel.getEscopo());
		lancamento.setUsuario(ConverterDTO(lancamentoModel.getUsuario()));
		lancamento.setValorLancamento(lancamentoModel.getValor());
		lancamento.setDescricao(lancamentoModel.getDescricao());
		return lancamento;
	}
	
	public static LancamentoModel ConverterEntidade(Lancamento lancamento) {
		LancamentoModel lancamentoModel = new LancamentoModel();
		lancamentoModel.setId(lancamento.getId());
		lancamentoModel.setData(lancamento.getDataCriacao());
		lancamentoModel.setTitulo(lancamento.getTitulo());
		lancamentoModel.setNatureza(lancamento.getNatureza());
		lancamentoModel.setForma(lancamento.getFormaPagamento());
		lancamentoModel.setEscopo(lancamento.getEscopo());
		lancamentoModel.setUsuario(ConverterEntidade(lancamento.getUsuario()));
		lancamentoModel.setValor(lancamento.getValorLancamento());
		lancamentoModel.setDescricao(lancamento.getDescricao());
		return lancamentoModel;
		
	}
	public static Usuario ConverterDTO(UsuarioModel usuarioModel) {
		Usuario usuario = new Usuario();	
		usuario.setNome(usuarioModel.getNome());
		usuario.setLogin(usuarioModel.getLogin());
		usuario.setSenha(usuarioModel.getSenha());
		usuario.setAtivo(usuarioModel.isAtivo());
		usuario.setDataCriacao(usuarioModel.getDataCriacao());
		return usuario;
	}
	
	public static UsuarioModel ConverterEntidade(Usuario usuario) {
		UsuarioModel usuarioModel = new UsuarioModel();
		usuarioModel.setId(usuario.getId());
		usuarioModel.setNome(usuario.getNome());
		usuarioModel.setLogin(usuario.getLogin());
		usuarioModel.setSenha(usuarioModel.getSenha());
		usuarioModel.setAtivo(usuarioModel.isAtivo());
		usuarioModel.setDataCriacao(usuario.getDataCriacao());
		return usuarioModel;
		
	}
	
	public static Parametro ConverterDTO(ParametroModel parametroModel) {
		Parametro parametro = new Parametro();
		parametro.setValorLimiteMinimoComum(parametroModel.getValorLimiteMinimoComum());
		parametro.setValorLimiteMinimoPessoal(parametroModel.getValorLimiteMinimoPessoal());
		parametro.setDataAleteracao(parametroModel.getDataAleteracao());
		parametro.setUsuarioAlteracao(ConverterDTO(parametroModel.getUsuarioAlteracao()));
		
		
		return parametro;
	}
	
	public static ParametroModel ConverterEntidade(Parametro parametro) {
		ParametroModel parametroModel = new ParametroModel();
		parametroModel.setId(parametro.getId());
		parametroModel.setValorLimiteMinimoComum(parametro.getValorLimiteMinimoComum());
		parametroModel.setValorLimiteMinimoPessoal(parametro.getValorLimiteMinimoPessoal());
		parametroModel.setUsuarioAlteracao(ConverterEntidade(parametro.getUsuarioAlteracao()));
		return parametroModel;
		
	}
	
	public static Anexo ConverterDTO(AnexoModel anexoModel) {
		Anexo anexo = new Anexo();
		anexo.setLancamento(ConverterDTO(anexoModel.getLancamento()));
		anexo.setTipoArquivo(anexoModel.getTipoArquivo());
		anexo.setUUID(anexoModel.getUUID());
		anexo.setNomeArquivo(anexoModel.getNomeArquivo());
		anexo.setCaminhoArquivo(anexoModel.getCaminhoArquivo());
		anexo.setDataUpload(anexoModel.getDataUpload());
		anexo.setUsuarioUpload(ConverterDTO(anexoModel.getUsuarioUpload()));
		return anexo;
		
	}
	
	public static AnexoModel ConverterEntidade(Anexo anexo) {
		AnexoModel anexoModel = new AnexoModel();
		anexoModel.setId(anexo.getId());
		anexoModel.setLancamento(ConverterEntidade(anexo.getLancamento()));
		anexoModel.setTipoArquivo(anexoModel.getTipoArquivo());
		anexoModel.setUUID(anexoModel.getUUID());
		anexoModel.setNomeArquivo(anexo.getNomeArquivo());
		anexoModel.setCaminhoArquivo(anexo.getCaminhoArquivo());
		anexoModel.setDataUpload(anexo.getDataUpload());
		anexoModel.setUsuarioUpload(ConverterEntidade(anexo.getUsuarioUpload()));
		
		return anexoModel;
		
	}
	
	
}
