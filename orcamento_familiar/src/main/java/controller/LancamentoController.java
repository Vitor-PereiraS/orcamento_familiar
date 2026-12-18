package controller;

import java.io.Serializable;
import java.util.List;

import javax.enterprise.context.Dependent;
import javax.inject.Inject;

import Business.LancamentoBusiness;
import dto.model.LancamentoModel;

@Dependent
public class LancamentoController implements Serializable{

	private static final long serialVersionUID = 1L;

	@Inject
	private LancamentoBusiness lancamentoBusiness;
	
	  public LancamentoModel salvar(LancamentoModel lancamento) throws Exception {
	        return lancamentoBusiness.salvar(lancamento);
	    }

	    public void excluir(LancamentoModel lancamento) throws Exception {
	    	lancamentoBusiness.excluir(lancamento);
	    }

	    public List<LancamentoModel> listarTodos() {
	        return lancamentoBusiness.findAll();
	    }
}
