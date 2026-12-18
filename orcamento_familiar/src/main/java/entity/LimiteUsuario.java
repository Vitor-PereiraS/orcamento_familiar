package entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Version;

@Entity
@Table(name = "TB_LIMITE_USUARIO")
public class LimiteUsuario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "limiteUsuario_seq_gen")
	@SequenceGenerator(name = "limiteUsuario_seq_gen", sequenceName = "TB_LIMITE_USUARIO", allocationSize = 1)
	private Long id;
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "ID_USUARIO", unique = true, nullable = false)
	private Usuario usuario;
	@Column(name = "NR_ANO_MES_INICIO")
	private Integer AnoMesInicio;
	@Column(name = "VL_LIMITE_PESSOAL")
	private BigDecimal valorLimitePessoal;
	@Version
	@Column(name = "NR_VERSAO")
	private Integer versao;
	@Column(name = "DT_ALTERACAO")
	private LocalDateTime dataAleteracao;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_USUARIO_ALTERACAO")
	
	private Usuario usuarioAlteracao;
	
	public LimiteUsuario() {}
	
	public LimiteUsuario(Usuario usuario, Integer anoMesInicio, BigDecimal valorLimitePessoal) {
		super();
		this.usuario = usuario;
		AnoMesInicio = anoMesInicio;
		this.valorLimitePessoal = valorLimitePessoal;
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
		LimiteUsuario other = (LimiteUsuario) obj;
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
	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public Integer getAnoMesInicio() {
		return AnoMesInicio;
	}
	public void setAnoMesInicio(Integer anoMesInicio) {
		AnoMesInicio = anoMesInicio;
	}
	public BigDecimal getValorLimitePessoal() {
		return valorLimitePessoal;
	}
	public void setValorLimitePessoal(BigDecimal valorLimitePessoal) {
		this.valorLimitePessoal = valorLimitePessoal;
	}
	public Integer getVersao() {
		return versao;
	}
	public void setVersao(Integer versao) {
		this.versao = versao;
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
