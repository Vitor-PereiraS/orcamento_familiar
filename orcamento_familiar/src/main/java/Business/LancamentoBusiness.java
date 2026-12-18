package Business;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.Dependent;
import javax.inject.Inject;

import converter.ConverterDTOEntidades;
import dao.LancamentoDAO;
import dao.UsuarioDAO;
import dto.model.LancamentoModel;
import entity.Lancamento;
import entity.Usuario;

@Dependent
public class LancamentoBusiness implements Serializable {

	private static final long serialVersionUID = 1L;
	@Inject
	private LancamentoDAO lancamentoDAO;
	@Inject
	private UsuarioDAO usuarioDAO;

	public LancamentoModel salvar(LancamentoModel lancamentoModel) throws Exception {

		Lancamento lancamento = ConverterDTOEntidades.ConverterDTO(lancamentoModel);
		lancamentoDAO.salvar(lancamento);
		return ConverterDTOEntidades.ConverterEntidade(lancamento);
	}

	public LancamentoModel findById(Long id) {
		Lancamento lancamento = lancamentoDAO.findById(id);
		LancamentoModel lancamentoModel = ConverterDTOEntidades.ConverterEntidade(lancamento);

		if (lancamento == null) {
		}

		return lancamentoModel;
	}

	public void excluir(LancamentoModel lancamentoModel) {
		Lancamento lancamento = lancamentoDAO.findById(lancamentoModel.getId());
		if (lancamento == null) {
		}

		lancamentoDAO.deleteById(lancamento.getId());
	}

	public List<LancamentoModel> findAll() {
		List<LancamentoModel> listaLancamentoModel = new ArrayList<>();

		List<Lancamento> listaLancamento = lancamentoDAO.findAll();

		for (Lancamento lanc : listaLancamento) {
			
			if(lanc.getUsuario() != null) {
				/*
				Usuario user = usuarioDAO.findById(lanc.getUsuario().getId());
				
				lanc.setUsuario(user);
				*/
				
			listaLancamentoModel.add(ConverterDTOEntidades.ConverterEntidade(lanc));
			
			}	else {
                System.err.println("ALERTA: Lancamento ID " + lanc.getId() + " está com a referência de usuario nula.");
            }
            
		}

		return listaLancamentoModel;
	}

	private void validarLancamento(LancamentoModel lancamento) {

	}

}
