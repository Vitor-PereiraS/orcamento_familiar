package entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import converter.SimNaoConverter;
import enums.EscopoEnum;
import enums.FormaPagamentoEnum;
import enums.NaturezaEnum;
import enums.converter.EscopoConverter;
import enums.converter.FormaPagamentoConverter;
import enums.converter.NaturezaConverter;

@Entity
@Table(name = "TB_LANCAMENTO ")
public class Lancamento implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lancamento_seq_gen")
	@SequenceGenerator(name = "lancamento_seq_gen", sequenceName = "SQ_LANCAMENTO ", allocationSize = 1)
	@Column(name = "ID_LANCAMENTO")
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY) // LAZY evita carregar o usuário sem necessidade
    @JoinColumn(name = "ID_USUARIO", nullable = false)
	private Usuario usuario;
	
	@Convert(converter = NaturezaConverter.class)
	@Column(name = "TP_NATUREZA")
	private NaturezaEnum natureza;
	
	@Convert(converter = FormaPagamentoConverter.class)
	@Column(name = "TP_FORMA_PAGAMENTO")
	private FormaPagamentoEnum formaPagamento;
	
	@Convert(converter = EscopoConverter.class)
	@Column(name = "TP_ESCOPO")
	private EscopoEnum escopo;
	
	@Column(name = "DS_TITULO")
	private String titulo;
	@Column(name = "VL_LANCAMENTO ")
	private BigDecimal valorLancamento;
	@Column(name = "DS_DESCRICAO")
	private String descricao;
	@Column(name = "DT_LANCAMENTO")
	private LocalDateTime dataLancamento;
	@Column(name = "DT_EFETIVACAO")
	private LocalDateTime dataEfetivacao;
	@Column(name = "NR_VERSAO")
	private Integer versao;
	
	@Convert(converter = SimNaoConverter.class)
	@Column(name = "FL_ATIVO")
	private boolean ativo;
	@Column(name = "DT_CRIACAO")
	private LocalDateTime dataCriacao;
	@Column(name = "DT_ALTERACAO")
	private LocalDateTime dataAlteracao;
	
	@ManyToOne(fetch = FetchType.LAZY) // LAZY evita carregar o usuário sem necessidade
    @JoinColumn(name = "ID_USUARIO_ALTERACAO", nullable = false)
	private Usuario usuario_alteracao;

	@OneToMany(mappedBy = "lancamento", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Anexo> anexos = new ArrayList<>();

	public Lancamento() {
    }
	
	public Lancamento(Usuario usuario, NaturezaEnum natureza, FormaPagamentoEnum formaPagamento, EscopoEnum escopo,
			String titulo, BigDecimal valorLancamento) {
		super();
		this.usuario = usuario;
		this.natureza = natureza;
		this.formaPagamento = formaPagamento;
		this.escopo = escopo;
		this.titulo = titulo;
		this.valorLancamento = valorLancamento;
		this.ativo = true;
		this.dataCriacao = LocalDateTime.ofInstant(Instant.now(), ZoneId.of("America/Sao_Paulo"));
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Lancamento other = (Lancamento) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Usuario getUsuario_alteracao() {
		return usuario_alteracao;
	}

	public void setUsuario_alteracao(Usuario usuario_alteracao) {
		this.usuario_alteracao = usuario_alteracao;
	}

	public NaturezaEnum getNatureza() {
		return natureza;
	}

	public void setNatureza(NaturezaEnum natureza) {
		this.natureza = natureza;
	}

	public FormaPagamentoEnum getFormaPagamento() {
		return formaPagamento;
	}

	public void setFormaPagamento(FormaPagamentoEnum formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	public EscopoEnum getEscopo() {
		return escopo;
	}

	public void setEscopo(EscopoEnum escopo) {
		this.escopo = escopo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public BigDecimal getValorLancamento() {
		return valorLancamento;
	}

	public void setValorLancamento(BigDecimal valorLancamento) {
		this.valorLancamento = valorLancamento;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public LocalDateTime getDataLancamento() {
		return dataLancamento;
	}

	public void setDataLancamento(LocalDateTime dataLancamento) {
		this.dataLancamento = dataLancamento;
	}

	public LocalDateTime getDataEfetivacao() {
		return dataEfetivacao;
	}

	public void setDataEfetivacao(LocalDateTime dataEfetivacao) {
		this.dataEfetivacao = dataEfetivacao;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}

	public LocalDateTime getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDateTime dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public LocalDateTime getDataAlteracao() {
		return dataAlteracao;
	}

	public void setDataAlteracao(LocalDateTime dataAlteracao) {
		this.dataAlteracao = dataAlteracao;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}


}
