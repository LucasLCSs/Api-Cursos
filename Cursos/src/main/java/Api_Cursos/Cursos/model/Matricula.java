package Api_Cursos.Cursos.model;

import Api_Cursos.Cursos.repository.SITUACAO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL)
    private Aluno aluno;

    @ManyToOne(cascade = CascadeType.ALL)
    private Curso curso;

    @CreationTimestamp
    private LocalDate dataMatricula;

    @Column(name = "nota_final")
    private Double notaFinal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SITUACAO situacao = SITUACAO.CURSANDO;
}
