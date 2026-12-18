package entity;

import java.io.Serializable;
import java.time.LocalDateTime;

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
import javax.persistence.Version;

import converter.SimNaoConverter;

@Entity
@Table(name = "TB_TB_PARAMETRO_ANEXO")
public class ParametroAnexo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "parametro_seq_gen")
	@SequenceGenerator(name = "parametro_seq_gen", sequenceName = "ID_PARAMETRO_ANEXO", allocationSize = 1)
	@Column(name = "ID_PARAMETRO_ANEXO")
	private Long id;
	
	@Column(name = "QT_MAX_ANEXOS")
	private Integer quantidadeMaxAnexos;
	
	@Column(name = "NR_TAMANHO_MAX_KB")
	private Integer tamanhoMaxKb;
	
	@Column(name = "FL_ANEXO_OBRIG_DESPESA")
	private boolean anexoObrigatorioDespesa;
	
	@Version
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
	
	public ParametroAnexo() {}
	
	public ParametroAnexo(Integer quantidadeMaxAnexos, Integer tamanhoMaxKb, Usuario usuarioAlteracao) {
		super();
		this.quantidadeMaxAnexos = quantidadeMaxAnexos;
		this.tamanhoMaxKb = tamanhoMaxKb;
		this.usuarioAlteracao = usuarioAlteracao;
		this.anexoObrigatorioDespesa = false;
		this.versao = 0;
		this.ativo = true;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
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
		ParametroAnexo other = (ParametroAnexo) obj;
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

	public Integer getQuantidadeMaxAnexos() {
		return quantidadeMaxAnexos;
	}

	public void setQuantidadeMaxAnexos(Integer quantidadeMaxAnexos) {
		this.quantidadeMaxAnexos = quantidadeMaxAnexos;
	}

	public Integer getTamanhoMaxKb() {
		return tamanhoMaxKb;
	}

	public void setTamanhoMaxKb(Integer tamanhoMaxKb) {
		this.tamanhoMaxKb = tamanhoMaxKb;
	}

	public boolean isAnexoObrigatorioDespesa() {
		return anexoObrigatorioDespesa;
	}

	public void setAnexoObrigatorioDespesa(boolean anexoObrigatorioDespesa) {
		this.anexoObrigatorioDespesa = anexoObrigatorioDespesa;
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
