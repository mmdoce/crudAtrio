import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Alunos() {

  const [alunos, setAlunos] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {

    fetch("http://localhost:8080/alunos")
      .then(res => res.json())
      .then(data => setAlunos(data))
      .catch(err => console.error("Erro ao buscar alunos:", err));

  }, []);

  return (
    <div style={{ padding: "40px" }}>
      <h2>Alunos Cadastrados</h2>

      {alunos.length === 0 ? (
        <p>Nenhum aluno cadastrado.</p>
      ) : (
        <ul style={{ listStyle: "none", padding: 0 }}>
          {alunos.map(aluno => (
            <li
              key={aluno.alunoId}
              onClick={() => navigate(`/aluno/${aluno.alunoId}`)}
              style={{
                cursor: "pointer",
                color: "blue",
                marginBottom: "10px"
              }}
            >
              {aluno.alunoNome}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}