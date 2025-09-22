package matheusGabrielSoutoLiraFreitas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Matricula {
	private final Discente discente;
	private final Turma turma;
	private BigDecimal nota1;
	private BigDecimal nota2;
	private BigDecimal nota3;
	private Integer frequencia;
	private StatusAprovacao status;

	Matricula(Discente discente, Turma turma) {
		this.discente = discente;
		this.turma = turma;
	}

	public BigDecimal getNota1() {
		return nota1;
	}

	private void cadastrarNota1(BigDecimal nota1) {
		this.nota1 = nota1;
	}

	public BigDecimal getNota2() {
		return nota2;
	}

	private void cadastrarNota2(BigDecimal nota2) {
		this.nota2 = nota2;
	}

	public BigDecimal getNota3() {
		return nota3;
	}

	private void cadastrarNota3(BigDecimal nota3) {
		this.nota3 = nota3;
	}

	public void cadastrarNotas(BigDecimal nota1, BigDecimal nota2, BigDecimal nota3) {
		if (nota1.compareTo(new BigDecimal(10)) > 0 || nota1.compareTo(new BigDecimal(0)) < 0 ||
				nota2.compareTo(new BigDecimal(10)) > 0 || nota2.compareTo(new BigDecimal(0)) < 0 ||
				nota3.compareTo(new BigDecimal(10)) > 0 || nota3.compareTo(new BigDecimal(0)) < 0
			) {
			throw new IllegalArgumentException("Nota inválida");
		}
		this.cadastrarNota1(nota1);
		this.cadastrarNota2(nota2);
		this.cadastrarNota3(nota3);
	}

	public Integer getFrequencia() {
		return frequencia;
	}

	public void cadastrarFrequencia(Integer frequencia) {
		if (frequencia < 0 || frequencia > 100) {
			throw new IllegalArgumentException("Frequência inválida");
		}
		this.frequencia = frequencia;
	}

	public Discente getDiscente() {
		return discente;
	}

	public Turma getTurma() {
		return turma;
	}
	
	public StatusAprovacao getStatus() {
		return status;
	}

	private void setStatus(StatusAprovacao status) {
		this.status = status;
	}

	private BigDecimal calcularMedia() {
		return (nota1.add(nota2).add(nota3)).divide(new BigDecimal(3), 2, RoundingMode.HALF_UP);
	}

	public void consolidarParcialmente() {
		Boolean reprovou = this.verificarReprovacao();
		if (reprovou) {
			return;
		}
		this.verificarAprovacao();
	}

	private Boolean verificarReprovacao() {
		BigDecimal media = this.calcularMedia();
		
		if (frequencia < 75 && media.compareTo(new BigDecimal(3)) < 0) {
			this.setStatus(StatusAprovacao.REPMF);
			return true;
		}
		else if (media.compareTo(new BigDecimal(3)) < 0) {
			this.setStatus(StatusAprovacao.REP);
			return true;
		}
		else if (frequencia < 75) {
			this.setStatus(StatusAprovacao.REPF);
			return true;
		}

		return false;
	}

	private void verificarAprovacao() {
		BigDecimal media = this.calcularMedia();

		if (this.validarNotas()) {
			this.setStatus(StatusAprovacao.REC);
			return;
		} else if (media.compareTo(new BigDecimal(3)) >= 0 && media.compareTo(new BigDecimal(6)) < 0) {
			this.setStatus(StatusAprovacao.REC);
			return;
		}

		this.setStatus(StatusAprovacao.APR);
	}

	private Boolean validarNotas() {
		return nota1.compareTo(new BigDecimal(4)) < 0 
				|| nota2.compareTo(new BigDecimal(4)) < 0 
				|| nota3.compareTo(new BigDecimal(4)) < 0;
	}
}