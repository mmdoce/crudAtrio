import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";



export default function FichaAluno() {

 const { alunoId } = useParams();
  const navigate = useNavigate();

  const [aluno, setAluno] = useState(null);
  const [anamnese, setAnamnese] = useState(null);
  const [loading, setLoading] = useState(true);

  const [form, setForm] = useState({
    queixaInicial: "",
    descricaoSessao: "",
    analiseSessao: "",
    crpPsicologo: "",
    nomePsicologo: "",
    dataSessao: "",
    numeroSessao: "",
    diaSemana: "",
    horario: "",
    sala: ""
  });

  useEffect(() => {

    Promise.all([
      fetch(`http://localhost:8080/alunos/${alunoId}`),
      fetch(`http://localhost:8080/anamnese/aluno/${alunoId}`)
    ])
    .then(async ([alunoRes, anamneseRes]) => {

      if (alunoRes.ok) setAluno(await alunoRes.json());

      if (anamneseRes.ok) {
        setAnamnese(await anamneseRes.json());
      }

      setLoading(false);
    })
    .catch(() => setLoading(false));

  }, [alunoId]);

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const salvarAnamnese = async () => {

    try {

      await fetch(`http://localhost:8080/anamnese/${alunoId}`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify(form)
      });

      alert("Anamnese salva!");

      window.location.reload();

    } catch {
      alert("Erro ao salvar anamnese");
    }
  };

  if (loading) return <p style={{ padding: 40 }}>Carregando...</p>;

  if (!aluno) return <p style={{ padding: 40 }}>Aluno não encontrado</p>;

  return (
    <div style={{ padding: 40 }}>

      <h2>Ficha do Aluno</h2>

      <p><b>Nome:</b> {aluno.alunoNome}</p>
      <p><b>Documento:</b> {aluno.alunoDocumento}</p>

      <hr />

      {!anamnese ? (

        <div>

          <h3>Preencher Anamnese</h3>

          <textarea
            name="queixaInicial"
            placeholder="Queixa inicial"
            onChange={handleChange}
            style={{ width: "100%", padding: 8, marginTop: 10 }}
          />

          <textarea
            name="descricaoSessao"
            placeholder="Descrição da sessão"
            onChange={handleChange}
            style={{ width: "100%", padding: 8, marginTop: 10 }}
          />

          <textarea
            name="analiseSessao"
            placeholder="Análise da sessão"
            onChange={handleChange}
            style={{ width: "100%", padding: 8, marginTop: 10 }}
          />

          <input
            name="nomePsicologo"
            placeholder="Nome do psicólogo"
            onChange={handleChange}
            style={{ width: "100%", padding: 8, marginTop: 10 }}
          />

          <input
            name="crpPsicologo"
            placeholder="CRP"
            onChange={handleChange}
            style={{ width: "100%", padding: 8, marginTop: 10 }}
          />

          <button
            onClick={salvarAnamnese}
            style={{
              padding: 12,
              marginTop: 20,
              cursor: "pointer"
            }}
          >
            💾 Salvar Anamnese
          </button>

        </div>

      ) : (

        <div>

          <h3>Relatório de Anamnese</h3>

          <p><b>Queixa inicial:</b> {anamnese.queixaInicial}</p>
          <p><b>Descrição:</b> {anamnese.descricaoSessao}</p>
          <p><b>Análise:</b> {anamnese.analiseSessao}</p>
          <p><b>Psicólogo:</b> {anamnese.nomePsicologo}</p>
          <p><b>CRP:</b> {anamnese.crpPsicologo}</p>

          <button
            onClick={() => navigate(`/anamnese/cadastrar/${alunoId}`)}
            style={{ padding: 10, marginTop: 20 }}
          >
            ✏️ Editar Anamnese
          </button>

        </div>

      )}

    </div>
  );
}