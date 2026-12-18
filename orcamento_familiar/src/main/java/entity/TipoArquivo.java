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

import converter.SimNaoConverter;


@Entity
@Table(name = "TB_TIPO_ARQUIVO")
public class TipoArquivo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tipoArquivo_seq_gen")
	@SequenceGenerator(name = "tipoArquivo_seq_gen", sequenceName = "SQ_TIPO_ARQUIVO", allocationSize = 1)
	@Column(name = "ID_TIPO_ARQUIVO")
	private Long id;
	
	@Column(name = "DS_EXTENSAO")
	private String extensao;
	
	@Convert(converter = SimNaoConverter.class)
	@Column(name = "FL_ATIVO")
	private boolean ativo;
	
	@Column(name = "DT_ALTERACAO")
	private LocalDateTime dataAleteracao;
	
	@ManyToOne(fetch = FetchType.LAZY) // LAZY evita carregar o usuário sem necessidade
    @JoinColumn(name = "ID_USUARIO_ALTERACAO", nullable = false)
	private Usuario usuarioAlteracao;
	
	public TipoArquivo() {}
	
	public TipoArquivo(String extensao) {
		super();
		this.extensao = extensao;
		this.ativo = true;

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
		TipoArquivo other = (TipoArquivo) obj;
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


	public String getExtensao() {
		return extensao;
	}


	public void setExtensao(String extensao) {
		this.extensao = extensao;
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
