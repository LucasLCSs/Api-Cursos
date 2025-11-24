package Api_Cursos.Cursos.repository;

import Api_Cursos.Cursos.model.Aluno;
import Api_Cursos.Cursos.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    boolean existsByAluno(Aluno aluno);
}
