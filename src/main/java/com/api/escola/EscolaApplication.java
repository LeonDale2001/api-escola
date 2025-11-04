package com.api.escola;

import com.api.escola.model.*;
import com.api.escola.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@SpringBootApplication
public class EscolaApplication implements CommandLineRunner {

	private final AlunoRepository alunoRepository;
	private final ProfessorRepository professorRepository;
	private final TurmaRepository turmaRepository;
	private final InscricaoRepository inscricaoRepository;
	private final DisciplinaRepository disciplinaRepository;

	public static void main(String[] args) {
		SpringApplication.run(EscolaApplication.class, args);
	}

	private void popularBanco(){
		// ---------------- Disciplinas ----------------
		Disciplina discMat = disciplinaRepository.save(new Disciplina(null, "Matemática", 60, null));
		Disciplina discPort = disciplinaRepository.save(new Disciplina(null, "Português", 60, null));
		Disciplina discHist = disciplinaRepository.save(new Disciplina(null, "História", 60, null));

		// ---------------- Professores ----------------
		Professor prof1 = professorRepository
				.save(new Professor(null, "Carlos Ribeiro", "carlos@email.com", "20000000001", null));
		Professor prof2 = professorRepository
				.save(new Professor(null, "Maria Oliveira", "maria@email.com", "20000000002", null));
		Professor prof3 = professorRepository
				.save(new Professor(null, "Pedro Almeida", "pedro@email.com", "20000000003", null));

		// ---------------- Turmas ----------------
		Turma turmaA001 = turmaRepository.save(new Turma(null, "A001", 2025, "Matutino", prof1, null, discMat));
		Turma turmaA002 = turmaRepository.save(new Turma(null, "A002", 2025, "Vespertino", prof2, null, discPort));
		Turma turmaA003 = turmaRepository.save(new Turma(null, "A003", 2025, "Noturno", prof3, null, discHist));

		Turma turmaB001 = turmaRepository.save(new Turma(null, "B001", 2025, "Matutino", prof2, null, discPort));
		Turma turmaB002 = turmaRepository.save(new Turma(null, "B002", 2025, "Vespertino", prof3, null, discHist));
		Turma turmaB003 = turmaRepository.save(new Turma(null, "B003", 2025, "Noturno", prof1, null, discMat));

		Turma turmaC001 = turmaRepository.save(new Turma(null, "C001", 2025, "Matutino", prof3, null, discHist));
		Turma turmaC002 = turmaRepository.save(new Turma(null, "C002", 2025, "Vespertino", prof1, null, discMat));
		Turma turmaC003 = turmaRepository.save(new Turma(null, "C003", 2025, "Noturno", prof2, null, discPort));

		// ---------------- Alunos ----------------
		Aluno aluno1 = alunoRepository.save(new Aluno(null, "João Silva", "joao@email.com", "10000000001", null));
		Aluno aluno2 = alunoRepository.save(new Aluno(null, "Ana Souza", "ana@email.com", "10000000002", null));
		Aluno aluno3 = alunoRepository.save(new Aluno(null, "Pedro Santos", "pedro@email.com", "10000000003", null));
		Aluno aluno4 = alunoRepository.save(new Aluno(null, "Mariana Lima", "mariana@email.com", "10000000004", null));
		Aluno aluno5 = alunoRepository.save(new Aluno(null, "Lucas Ferreira", "lucas@email.com", "10000000005", null));
		Aluno aluno6 = alunoRepository.save(new Aluno(null, "Carla Mendes", "carla@email.com", "10000000006", null));
		Aluno aluno7 = alunoRepository.save(new Aluno(null, "Rafael Costa", "rafael@email.com", "10000000007", null));
		Aluno aluno8 = alunoRepository
				.save(new Aluno(null, "Beatriz Oliveira", "beatriz@email.com", "10000000008", null));
		Aluno aluno9 = alunoRepository.save(new Aluno(null, "Thiago Rocha", "thiago@email.com", "10000000009", null));
		Aluno aluno10 = alunoRepository
				.save(new Aluno(null, "Juliana Martins", "juliana@email.com", "10000000010", null));
		Aluno aluno11 = alunoRepository.save(new Aluno(null, "Felipe Nunes", "felipe@email.com", "10000000011", null));
		Aluno aluno12 = alunoRepository
				.save(new Aluno(null, "Gabriela Pinto", "gabriela@email.com", "10000000012", null));
		Aluno aluno13 = alunoRepository.save(new Aluno(null, "Eduardo Lima", "eduardo@email.com", "10000000013", null));
		Aluno aluno14 = alunoRepository.save(new Aluno(null, "Vanessa Dias", "vanessa@email.com", "10000000014", null));
		Aluno aluno15 = alunoRepository.save(new Aluno(null, "Bruno Azevedo", "bruno@email.com", "10000000015", null));
		Aluno aluno16 = alunoRepository
				.save(new Aluno(null, "Patrícia Cardoso", "patricia@email.com", "10000000016", null));
		Aluno aluno17 = alunoRepository
				.save(new Aluno(null, "Roberto Silva", "roberto@email.com", "10000000017", null));
		Aluno aluno18 = alunoRepository
				.save(new Aluno(null, "Letícia Ramos", "leticia@email.com", "10000000018", null));
		Aluno aluno19 = alunoRepository
				.save(new Aluno(null, "Marcelo Moreira", "marcelo@email.com", "10000000019", null));
		Aluno aluno20 = alunoRepository
				.save(new Aluno(null, "Camila Teixeira", "camila@email.com", "10000000020", null));
		Aluno aluno21 = alunoRepository
				.save(new Aluno(null, "Gustavo Almeida", "gustavo@email.com", "10000000021", null));
		Aluno aluno22 = alunoRepository.save(new Aluno(null, "Aline Souza", "aline@email.com", "10000000022", null));
		Aluno aluno23 = alunoRepository.save(new Aluno(null, "Diego Castro", "diego@email.com", "10000000023", null));
		Aluno aluno24 = alunoRepository.save(new Aluno(null, "Renata Lima", "renata@email.com", "10000000024", null));
		Aluno aluno25 = alunoRepository
				.save(new Aluno(null, "Bruna Fernandes", "bruna@email.com", "10000000025", null));
		Aluno aluno26 = alunoRepository
				.save(new Aluno(null, "Leonardo Santos", "leonardo@email.com", "10000000026", null));
		Aluno aluno27 = alunoRepository
				.save(new Aluno(null, "Isabela Rocha", "isabela@email.com", "10000000027", null));
		Aluno aluno28 = alunoRepository
				.save(new Aluno(null, "Matheus Oliveira", "matheus@email.com", "10000000028", null));
		Aluno aluno29 = alunoRepository
				.save(new Aluno(null, "Larissa Gomes", "larissa@email.com", "10000000029", null));
		Aluno aluno30 = alunoRepository
				.save(new Aluno(null, "Rafael Martins", "rafael2@email.com", "10000000030", null));
		Aluno aluno31 = alunoRepository.save(new Aluno(null, "Sofia Almeida", "sofia@email.com", "10000000031", null));
		Aluno aluno32 = alunoRepository
				.save(new Aluno(null, "Henrique Souza", "henrique@email.com", "10000000032", null));
		Aluno aluno33 = alunoRepository.save(new Aluno(null, "Camila Rocha", "camila2@email.com", "10000000033", null));
		Aluno aluno34 = alunoRepository
				.save(new Aluno(null, "Felipe Martins", "felipe2@email.com", "10000000034", null));
		Aluno aluno35 = alunoRepository
				.save(new Aluno(null, "Patrícia Lima", "patricia2@email.com", "10000000035", null));
		Aluno aluno36 = alunoRepository
				.save(new Aluno(null, "Ricardo Fernandes", "ricardo@email.com", "10000000036", null));
		Aluno aluno37 = alunoRepository
				.save(new Aluno(null, "Larissa Oliveira", "larissa2@email.com", "10000000037", null));
		Aluno aluno38 = alunoRepository
				.save(new Aluno(null, "Gustavo Martins", "gustavo2@email.com", "10000000038", null));
		Aluno aluno39 = alunoRepository
				.save(new Aluno(null, "Juliana Rocha", "juliana2@email.com", "10000000039", null));
		Aluno aluno40 = alunoRepository.save(new Aluno(null, "Bruno Lima", "bruno2@email.com", "10000000040", null));
		Aluno aluno41 = alunoRepository
				.save(new Aluno(null, "Aline Fernandes", "aline2@email.com", "10000000041", null));
		Aluno aluno42 = alunoRepository.save(new Aluno(null, "Diego Martins", "diego2@email.com", "10000000042", null));
		Aluno aluno43 = alunoRepository
				.save(new Aluno(null, "Renata Oliveira", "renata2@email.com", "10000000043", null));
		Aluno aluno44 = alunoRepository
				.save(new Aluno(null, "Leonardo Lima", "leonardo2@email.com", "10000000044", null));
		Aluno aluno45 = alunoRepository
				.save(new Aluno(null, "Isabela Fernandes", "isabela2@email.com", "10000000045", null));

		// Lista com todos os 45 alunos
		List<Aluno> todosAlunos = Arrays.asList(
				aluno1, aluno2, aluno3, aluno4, aluno5,
				aluno6, aluno7, aluno8, aluno9, aluno10,
				aluno11, aluno12, aluno13, aluno14, aluno15,
				aluno16, aluno17, aluno18, aluno19, aluno20,
				aluno21, aluno22, aluno23, aluno24, aluno25,
				aluno26, aluno27, aluno28, aluno29, aluno30,
				aluno31, aluno32, aluno33, aluno34, aluno35,
				aluno36, aluno37, aluno38, aluno39, aluno40,
				aluno41, aluno42, aluno43, aluno44, aluno45);
		// ---------------- Inscrições ----------------

		// Turmas A
		for (Aluno a : todosAlunos.subList(0, 15)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaA001));
		}
		for (Aluno a : todosAlunos.subList(15, 30)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaA002));
		}
		for (Aluno a : todosAlunos.subList(30, 45)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaA003));
		}

		// Turmas B
		for (Aluno a : todosAlunos.subList(0, 15)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaB001));
		}
		for (Aluno a : todosAlunos.subList(15, 30)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaB002));
		}
		for (Aluno a : todosAlunos.subList(30, 45)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaB003));
		}

		// Turmas C
		for (Aluno a : todosAlunos.subList(0, 15)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaC001));
		}
		for (Aluno a : todosAlunos.subList(15, 30)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaC002));
		}
		for (Aluno a : todosAlunos.subList(30, 45)) {
			inscricaoRepository.save(new Inscricao(null, LocalDateTime.now(), a, turmaC003));
		}

		System.out.println("Banco populado com 30 alunos, 9 turmas com 10 alunos cada, 3 disciplinas e 3 professores.");
	}

	@Override
	public void run(String... args) throws Exception {
		popularBanco();
	}		
}