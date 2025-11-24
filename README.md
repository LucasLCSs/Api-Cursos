### 🧩 **Sistema de Gestão de Cursos**

API REST completa desenvolvida com Spring Boot 3, JPA/Hibernate, JWT, BCrypt, MapStruct, PostgreSQL e arquitetura em camadas.
Permite gerenciar Alunos, Cursos e Matrículas, com autenticação e autorização via token JWT.
---

📌 Sumário

 •  Sobre o Projeto

 •  Tecnologias Utilizadas

 •  Arquitetura

 •  Funcionalidades da API

 •  Autenticação JWT

 •  Entidades do Sistema

 •  Estrutura de Pacotes

 •  Rotas da API

 •  Como Rodar o Projeto

 •  Exemplos de Requisição

 •  Pontos de Aprendizado

 •  Contato

---

📝 Sobre o Projeto

Este projeto é uma API completa de gerenciamento acadêmico que permite:

✔ Cadastrar, listar, atualizar e deletar Alunos
✔ Cadastrar, listar, atualizar e deletar Cursos
✔ Realizar Matrículas e consultar o status
✔ Login utilizando JWT
✔ Senhas criptografadas com BCrypt
✔ Padrão DTO + Mapper (MapStruct)
✔ Exceções personalizadas e tratadas globalmente

Criado com foco em práticas reais utilizadas no mercado para vagas de Java / Spring Boot Jr.

---

🚀 Tecnologias Utilizadas
 •  Back-end

 •  Java 17+

 •  Spring Boot 3

 •  Spring Web

 •  Spring Data JPA

 •  Spring Security (JWT + BCrypt)

 •  Hibernate

 •  MapStruct

 •  Lombok

 •  Banco

 •  PostgreSQL

 •  Ferramentas

 •  IntelliJ IDEA / Spring Initializr

 •  Git e GitHub

 •  Postman

 ---

 ⚙️ Funcionalidades da API
🔐 Autenticação

 •  Login com JWT

 •  Cadastro de usuário

 •  Senhas criptografadas com BCrypt

 •  👨‍🎓 Alunos

 •  CRUD completo

 •  Validações

 •  Associação com cursos

 •  📚 Cursos

 •  CRUD completo

 •  Carga horária e descrição

 •  📝 Matrículas

 •  Cadastro de matrículas

 •  Status (Enum SITUACAO)

 •  Nota final

 •  Relacionamento Aluno ↔ Curso

 ---

 🗂 Entidades do Sistema
✔ Usuario

 •  id

 •  username

 •  email

 •  password

✔ Aluno

 •  id

 •  nome

 •  email

 •  cpf

 •  dataNascimento

 •  curso

✔ Curso

 •  id

 •  nome

 •  descricao

 •  cargaHoraria

✔ Matricula

 •  aluno

 •  curso

 •  dataMatricula

 •  situacao

 •  notaFinal

 ---

 👨‍🎓 Alunos

**GET**	/alunos
**GET**	/alunos/{id}
**POST**	/alunos
**PUT**	/alunos/{id}
**DELETE**	/alunos/{id}

📚 Cursos

**GET**	/cursos
**GET**	/cursos/{id}
**POST**	/cursos
**PUT**	/cursos/{id}
**DELETE**	/cursos/{id}

📝 Matrículas

**GET**	/matriculas
**GET**	/matriculas/{id}
**POST**	/matriculas
**PUT**	/matriculas/{id}
**DELETE**	/matriculas/{id}

 ---

 📎 Contato

João Lucas Xavier Pereira
Desenvolvedor Back End
📧 lucaslcs999@outlook.com
🔗 GitHub: [sua-url](https://github.com/LucasLCSs)
🔗 LinkedIn: [sua-url](https://www.linkedin.com/in/joão-lucas-82190a305)
