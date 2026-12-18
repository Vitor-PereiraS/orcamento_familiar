package entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import converter.SimNaoConverter;

@Entity
@Table(name = "TB_PARAMETRO")
public class Parametro implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "parametro_seq_gen")
	@SequenceGenerator(name = "parametro_seq_gen", sequenceName = "ID_PARAMETRO", allocationSize = 1)
	@Column(name = "ID_PARAMETRO")
	private Long id;
	@Column(name = "VL_LIMITE_MINIMO_COMUM")
	private BigDecimal valorLimiteMinimoComum;
	@Column(name = "VL_LIMITE_MINIMO_PESSOAL")
	private BigDecimal valorLimiteMinimoPessoal;
	@Column(name = "NR_VERSAO")
	private Integer versao;
	@Convert(converter = SimNaoConverter.class)
	@Column(name = "FL_ATIVO")
	private boolean ativo;
	@Column(name = "DT_ALTERACAO")
	private LocalDateTime dataAleteracao;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_USUARIO_ALTERACAO")
	private Usuario usuarioAlteracao;
	
	public Parametro() {}
	
	public Parametro(BigDecimal valorLimiteMinimoComum, BigDecimal valorLimiteMinimoPessoal, Integer versao,
			Usuario usuarioAlteracao) {
		super();
		this.valorLimiteMinimoComum = valorLimiteMinimoComum;
		this.valorLimiteMinimoPessoal = valorLimiteMinimoPessoal;
		this.versao = 0;
		this.usuarioAlteracao = usuarioAlteracao;
		this.ativo = true;
	}

	
	


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((versao == null) ? 0 : versao.hashCode());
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
		Parametro other = (Parametro) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (versao == null) {
			if (other.versao != null)
				return false;
		} else if (!versao.equals(other.versao))
			return false;
		return true;
	}





	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public BigDecimal getValorLimiteMinimoComum() {
		return valorLimiteMinimoComum;
	}


	public void setValorLimiteMinimoComum(BigDecimal valorLimiteMinimoComum) {
		this.valorLimiteMinimoComum = valorLimiteMinimoComum;
	}


	public BigDecimal getValorLimiteMinimoPessoal() {
		return valorLimiteMinimoPessoal;
	}


	public void setValorLimiteMinimoPessoal(BigDecimal valorLimiteMinimoPessoal) {
		this.valorLimiteMinimoPessoal = valorLimiteMinimoPessoal;
	}


	public Integer getVersao() {
		return versao;
	}


	public void setVersao(Integer versao) {
		this.versao = versao;
	}


	public boolean isAtivo() {
		return ativo;
	}


	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}


	public LocalDateTime getDataAleteracao() {
		return dataAleteracao;
	}


	public void setDataAleteracao(LocalDateTime dataAleteracao) {
		this.dataAleteracao = dataAleteracao;
	}


	public Usuario getUsuarioAlteracao() {
		return usuarioAlteracao;
	}


	public void setUsuarioAlteracao(Usuario usuarioAlteracao) {
		this.usuarioAlteracao = usuarioAlteracao;
	}	
	
}
