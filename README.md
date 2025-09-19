## Consolidação Parcial de Notas e Cálculo de Status de Aprovação

Este projeto implementa a consolidação parcial das notas de uma turma de graduação, calculando o status de aprovação dos alunos conforme o regulamento institucional.

### Critérios de Aprovação

#### 1. Aprovação Direta
O aluno é considerado **aprovado** se atender a todos os requisitos abaixo:
- Média parcial nas unidades avaliativas **≥ 6,0**;
- Nenhuma nota de unidade avaliativa inferior a **4,0**;
- Frequência mínima de **75%** da carga horária.

**Média final:** igual à média parcial. O aluno está dispensado da avaliação de reposição.

#### 2. Avaliação de Reposição
O aluno terá direito à **avaliação de reposição** se:
- Cumprir o critério de frequência mínima (**≥ 75%**);
- Média parcial **≥ 3,0** e **< 6,0**.

A nota da avaliação de reposição substituirá a menor nota entre as unidades avaliativas do aluno.

#### 3. Reprovação
O aluno será **reprovado** se:
- Média parcial **< 3,0**;
- Não atingir a frequência mínima (**< 75%**);
- Não atender aos critérios para realizar a avaliação de reposição.

**Média final:** igual à média parcial.

---

### Exemplo de Fluxo

1. Calcule a média parcial das unidades avaliativas do aluno.
2. Verifique a frequência do aluno.
3. Aplique as regras acima para determinar o status de aprovação.

---

### Observações
- A avaliação de reposição é opcional e só pode ser realizada por alunos que atendam aos critérios.
- O projeto pode ser expandido para incluir outros critérios conforme o regulamento.