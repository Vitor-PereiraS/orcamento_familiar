package view;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

import controller.LancamentoController;
import dao.LancamentoDAO;
import dto.model.LancamentoModel;
import dto.model.UsuarioModel;
import entity.Lancamento;
import enums.EscopoEnum;
import enums.FormaPagamentoEnum;
import enums.NaturezaEnum;
import util.MensagemUtil;

@Named(value = "lancamentoView")
@ViewScoped
public class LancamentoView implements Serializable {


	private static final long serialVersionUID = 1L;
	
	@Inject
	private LancamentoDAO lancamentoDAO;
	
	@Inject
	private LancamentoController lancamentoController;
	
	private UsuarioModel usuario;
	private UsuarioModel usuario2;
	
	private LancamentoModel lancamento;
	private LancamentoModel lancamentoSelecionado;
	
	private List<LancamentoModel> lancamentos;
	private List<Lancamento> lancamentosTeste;
	
	public LancamentoView() {
	}
	
	@PostConstruct
	public void inicializar() {
		
		
		this.lancamentos = lancamentoController.listarTodos();
		
		/*
		this.lancamentosTeste = lancamentoDAO.findAll();
		usuario = new UsuarioModel("Usuário A", "usuarioA@gmail.com", "adm123");
		usuario2 = new UsuarioModel("Usuário B", "usuarioB@gmail.com", "adm123");
		
		lancamentos = new ArrayList<>(Arrays.asList(
				new LancamentoModel("conta de luz", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal(200.00), "conta mensal de luz"),
				new LancamentoModel("conta de agua", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal(100.00),"conta mensal de água"),
				new LancamentoModel("conta de telefone", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal(150.00), "conta mensal de telefone"),
				
				
				new LancamentoModel("supermercado", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.COMUM, usuario, new BigDecimal("650.40"), "compras do mês no mercado"),
				new LancamentoModel("internet fibra", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario2, new BigDecimal("129.90"), "mensalidade banda larga"),
				new LancamentoModel("aluguel", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal("1800.00"), "aluguel do apartamento"),
				new LancamentoModel("salário", NaturezaEnum.RECEITA, FormaPagamentoEnum.DEBITO, EscopoEnum.PESSOAL, usuario, new BigDecimal("4500.00"), "pagamento mensal salário"),
				new LancamentoModel("salário", NaturezaEnum.RECEITA, FormaPagamentoEnum.DEBITO, EscopoEnum.PESSOAL, usuario2, new BigDecimal("4200.00"), "pagamento mensal salário"),
				new LancamentoModel("academia", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.PESSOAL, usuario2, new BigDecimal("110.00"), "mensalidade da academia"),
				new LancamentoModel("streaming", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.COMUM, usuario, new BigDecimal("55.90"), "assinatura de filmes e séries"),
				new LancamentoModel("farmácia", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.PESSOAL, usuario2, new BigDecimal("85.50"), "compra de medicamentos"),
				new LancamentoModel("restaurante", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.COMUM, usuario2, new BigDecimal("180.00"), "jantar de fim de semana"),
				new LancamentoModel("combustível", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal("220.00"), "abastecimento do carro"),
				new LancamentoModel("freelance", NaturezaEnum.RECEITA, FormaPagamentoEnum.CREDITO, EscopoEnum.PESSOAL, usuario2, new BigDecimal("950.00"), "projeto extra de design"),
				new LancamentoModel("condomínio", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario, new BigDecimal("480.00"), "taxa mensal do condomínio"),
				new LancamentoModel("livraria", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.PESSOAL, usuario, new BigDecimal("94.00"), "compra de livros técnicos"),
				new LancamentoModel("pet shop", NaturezaEnum.DESPESA, FormaPagamentoEnum.DEBITO, EscopoEnum.COMUM, usuario2, new BigDecimal("140.00"), "ração e banho do cachorro"),
				new LancamentoModel("padaria", NaturezaEnum.DESPESA, FormaPagamentoEnum.CREDITO, EscopoEnum.COMUM, usuario, new BigDecimal("32.50"), "café da manhã")

				));
		*/
	}
	
	public void lancarMensagem () {
		
		try {
	        // lógica para salvar...
	        MensagemUtil.adicionar("msg_000_002_avs");
	    } catch (Exception e) {
	        
	    }
		
	}
	
	public void dispararMensagem(String chave, String parametro) {
	    MensagemUtil.adicionar(chave, parametro);
	}

	public void dispararMensagem(String chave, Object parametro, Object parametro2) {
	    MensagemUtil.adicionar(chave, parametro, parametro2);
	}
	
	public void pegarLancamento(LancamentoModel lancamentoSelecionado) {
		this.lancamento = sellerService.findById(vendedorSelecionado.getId());
		if (this.novoSeller.getDepartment() != null) {
			this.idDepartamentoSelecionado = this.novoSeller.getDepartment().getId();
		}
	}

	public void pegarVendedorSelecionado() {
		if (this.lancamentoSelecionado != null) {
			// Reutiliza a lógica que você já tinha passando o objeto selecionado
			this.pegarLancamento(this.lancamentoSelecionado);
		}
	}
	
	public void habilitarLinhaSelecionada(SelectEvent event) {
		// Força o Java a atribuir o objeto vindo do evento de clique da tabela
		this.lancamentoSelecionado = (LancamentoModel) event.getObject();
	}

	public void desabilitarLinhaSelecionada(UnselectEvent event) {
		this.lancamentoSelecionado = null; // Força o Java a zerar a seleção
	}
	
	
	public UsuarioModel getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioModel usuario) {
		this.usuario = usuario;
	}

	public List<LancamentoModel> getLancamentos() {
		return lancamentos;
	}

	public LancamentoModel getLancamento() {
		return lancamento;
	}

	public void setLancamento(LancamentoModel lancamento) {
		this.lancamento = lancamento;
	}

	public LancamentoModel getLancamentoSelecionado() {
		return lancamentoSelecionado;
	}

	public void setLancamentoSelecionado(LancamentoModel lancamentoSelecionado) {
		this.lancamentoSelecionado = lancamentoSelecionado;
	}

	public List<Lancamento> getLancamentosTeste() {
		return lancamentosTeste;
	}
	
}
