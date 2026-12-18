package entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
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

import enums.EscopoEnum;
import enums.converter.EscopoConverter;

@Entity
@Table(name = "TB_SALDO_CONTROLE")
public class SaldoControle implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "saldoControle_seq_gen")
	@SequenceGenerator(name = "saldoControle_seq_gen", sequenceName = "SQ_SALDO_CONTROLE", allocationSize = 1)
	@Column(name = "ID_SALDO_CONTROLE")
	private Long id;
	
	@Convert(converter = EscopoConverter.class)
	@Column(name = "TP_ESCOPO")
	private EscopoEnum escopo;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "ID_USUARIO", nullable = false)
	private Usuario usuario;
	@Column(name = "NR_ANO_MES", nullable = false)
	private LocalDate anoMes;
	@Column(name = "VL_SALDO ", nullable = false)
	private BigDecimal saldo;

    @Version
    @Column(name = "NR_VERSAO", nullable = false)
	private Integer versao;
    
    @Column(name = "DT_ATUALIZACAO", nullable = false)
	private LocalDateTime atualizacao;

    public SaldoControle( ) {}
    
	public SaldoControle(EscopoEnum escopo, Usuario usuario, BigDecimal saldo) {
		super();
		this.escopo = escopo;
		this.usuario = usuario;
		this.saldo = saldo;
		this.versao = 0;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EscopoEnum getEscopo() {
		return escopo;
	}

	public void setEscopo(EscopoEnum escopo) {
		this.escopo = escopo;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public LocalDate getAnoMes() {
		return anoMes;
	}

	public void setAnoMes(LocalDate anoMes) {
		this.anoMes = anoMes;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	public Integer getVersao() {
		return versao;
	}

	public void setVersao(Integer versao) {
		this.versao = versao;
	}

	public LocalDateTime getAtualizacao() {
		return atualizacao;
	}

	public void setAtualizacao(LocalDateTime atualizacao) {
		this.atualizacao = atualizacao;
	}	

}
