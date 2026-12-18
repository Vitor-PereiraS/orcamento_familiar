package dto.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import entity.Usuario;

public class ParametroModel implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long id;
	
	private BigDecimal valorLimiteMinimoComum;
	private BigDecimal valorLimiteMinimoPessoal;
	private LocalDateTime dataAleteracao;
	private UsuarioModel usuarioAlteracao;
	
	public ParametroModel() {
		super();
	}

	public ParametroModel(BigDecimal valorLimiteMinimoComum, BigDecimal valorLimiteMinimoPessoal, UsuarioModel usuarioAlteracao) {
		super();
		this.valorLimiteMinimoComum = valorLimiteMinimoComum;
		this.valorLimiteMinimoPessoal = valorLimiteMinimoPessoal;
		this.usuarioAlteracao = usuarioAlteracao;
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

	public LocalDateTime getDataAleteracao() {
		return dataAleteracao;
	}

	public void setDataAleteracao(LocalDateTime dataAleteracao) {
		this.dataAleteracao = dataAleteracao;
	}

	public UsuarioModel getUsuarioAlteracao() {
		return usuarioAlteracao;
	}

	public void setUsuarioAlteracao(UsuarioModel usuarioAlteracao) {
		this.usuarioAlteracao = usuarioAlteracao;
	}
	
	
}
