package matheusGabrielSoutoLiraFreitas;

import java.math.BigDecimal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class MatriculaTest {

    private Matricula criarMatricula(
        String numero_matricula, 
        String nome, 
        String professor, 
        String siape, 
        String codigoDisciplina, 
        String nomeDisciplina
        ) {
        Discente discente = new Discente();
        discente.setMatricula(Integer.valueOf(numero_matricula));
        discente.setNome(nome);

        Docente docente = new Docente();
        docente.setNome(professor);
        docente.setSiape(Integer.valueOf(siape));

        Disciplina disciplina = new Disciplina();
        disciplina.setCodigo(codigoDisciplina);
        disciplina.setNome(nomeDisciplina);

        Turma turma = new Turma(docente, disciplina);

        return new Matricula(discente, turma);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test.csv", numLinesToSkip = 1)
    @DisplayName("Testar consolidação de matrícula com diferentes cenários")
    public void testarConsolidacaoMatricula(
        String numero_matricula, 
        String nome, 
        String professor, 
        String siape, 
        String codigoDisciplina, 
        String nomeDisciplina, 
        String nota1, 
        String nota2, 
        String nota3, 
        String frequencia, 
        String statusEsperado
        ) {
        Matricula matricula = criarMatricula(numero_matricula, nome, professor, siape, codigoDisciplina, nomeDisciplina);

        matricula.cadastrarNotas(
            BigDecimal.valueOf(Double.parseDouble(nota1)),
            BigDecimal.valueOf(Double.parseDouble(nota2)),
            BigDecimal.valueOf(Double.parseDouble(nota3))
        );
        matricula.cadastrarFrequencia(Integer.valueOf(frequencia));

        matricula.consolidarParcialmente();

        Assertions.assertEquals(StatusAprovacao.valueOf(statusEsperado), matricula.getStatus());
    }

    @ParameterizedTest
    @CsvSource({
        "-1, 5, 5",
        "11, 5, 5", 
        "5, -1, 5",
        "5, 11, 5",
        "5, 5, -1",
        "5, 5, 11"
    })
    @DisplayName("Validar exceção ao cadastrar notas inválidas")
    public void validarNotas(String nota1, String nota2, String nota3) {
        // Criar uma matrícula simples para teste
        Matricula matricula = criarMatricula("12345", "Teste", "Professor", "123", "TST001", "Teste");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            matricula.cadastrarNotas(
                BigDecimal.valueOf(Double.parseDouble(nota1)),
                BigDecimal.valueOf(Double.parseDouble(nota2)),
                BigDecimal.valueOf(Double.parseDouble(nota3))
            );
        });
    }

    @ParameterizedTest
    @CsvSource({
        "-1",
        "101"
    })
    @DisplayName("Validar exceção ao cadastrar frequência inválida")
    public void validarFrequencia(String frequencia) {
        // Criar uma matrícula simples para teste
        Matricula matricula = criarMatricula("12345", "Teste", "Professor", "123", "TST001", "Teste");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            matricula.cadastrarFrequencia(Integer.valueOf(frequencia));
        });
    }
}
