package dto.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import entity.Lancamento;
import entity.TipoArquivo;
import entity.Usuario;

public class AnexoModel implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long id;
	private LancamentoModel lancamento;
	private TipoArquivo tipoArquivo;
	private String UUID;
	private String nomeArquivo;
	private String caminhoArquivo;
	private LocalDateTime dataUpload;
	private UsuarioModel usuarioUpload;
	
	
	public AnexoModel() {
		super();
	}
	
	public AnexoModel(LancamentoModel lancamento, TipoArquivo tipoArquivo, String uUID, String nomeArquivo,
			String caminhoArquivo, UsuarioModel usuarioUpload) {
		super();
		this.lancamento = lancamento;
		this.tipoArquivo = tipoArquivo;
		UUID = uUID;
		this.nomeArquivo = nomeArquivo;
		this.caminhoArquivo = caminhoArquivo;
		this.usuarioUpload = usuarioUpload;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LancamentoModel getLancamento() {
		return lancamento;
	}

	public void setLancamento(LancamentoModel lancamento) {
		this.lancamento = lancamento;
	}

	public TipoArquivo getTipoArquivo() {
		return tipoArquivo;
	}

	public void setTipoArquivo(TipoArquivo tipoArquivo) {
		this.tipoArquivo = tipoArquivo;
	}

	public String getUUID() {
		return UUID;
	}

	public void setUUID(String uUID) {
		UUID = uUID;
	}

	public String getNomeArquivo() {
		return nomeArquivo;
	}

	public void setNomeArquivo(String nomeArquivo) {
		this.nomeArquivo = nomeArquivo;
	}

	public String getCaminhoArquivo() {
		return caminhoArquivo;
	}

	public void setCaminhoArquivo(String caminhoArquivo) {
		this.caminhoArquivo = caminhoArquivo;
	}

	public LocalDateTime getDataUpload() {
		return dataUpload;
	}

	public void setDataUpload(LocalDateTime dataUpload) {
		this.dataUpload = dataUpload;
	}

	public UsuarioModel getUsuarioUpload() {
		return usuarioUpload;
	}

	public void setUsuarioUpload(UsuarioModel usuarioUpload) {
		this.usuarioUpload = usuarioUpload;
	}
}
