import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

export default function FichaAluno() {

  const { id } = useParams();
  const navigate = useNavigate();

  const [ficha, setFicha] = useState(null);
  const [anamnese, setAnamnese] = useState(null);
  const [sessoes, setSessoes] = useState([]);
  const [loading, setLoading] = useState(true);

 useEffect(() => {

   fetch(`http://localhost:8080/alunos/${id}/ficha`)
     .then(res => {
       if (!res.ok) throw new Error();
       return res.json();
     })
     .then(data => {
       setFicha(data);
       setAnamnese(data?.anamnese || null);
       setSessoes(data?.historicoSessoes || data?.sessoes || []);
     })
     .catch(() => {
       setFicha(null);
       setAnamnese(null);
       setSessoes([]);
     })
     .finally(() => setLoading(false));

 }, [id]);

  if (loading) return <p style={{ padding: 40 }}>Carregando...</p>;

  if (!ficha) return <p style={{ padding: 40 }}>Aluno não encontrado.</p>;

  return (
    <div style={{
      padding: 40,
      background: "linear-gradient(135deg,#e3f2fd,#e8f5e9)",
      minHeight: "100vh"
    }}>

      <h2 style={{ color: "#1f6f78" }}>📋 Ficha do Aluno</h2>

      {/* Dados do aluno */}
      <div style={{
        background: "white",
        padding: 25,
        borderRadius: 16,
        boxShadow: "0 5px 20px rgba(0,0,0,0.08)",
        marginBottom: 30
      }}>
        <p><b>Nome:</b> {ficha?.aluno?.alunoNome}</p>
        <p><b>Documento:</b> {ficha?.aluno?.alunoDocumento}</p>
      </div>

      {/* ANAMNESE */}
      <div style={{
        background: "white",
        padding: 25,
        borderRadius: 16,
        boxShadow: "0 5px 20px rgba(0,0,0,0.08)",
        marginBottom: 30
      }}>
        <h3>🧠 Anamnese</h3>

        {!anamnese ? (
          <button
            onClick={() => navigate(`/anamnese/cadastrar/${id}`)}
            style={{
              padding: 12,
              borderRadius: 10,
              border: "none",
              background: "#2a9d8f",
              color: "white",
              cursor: "pointer"
            }}
          >
            ➕ Fazer Anamnese
          </button>
        ) : (
          <>
            <p><b>Queixa inicial:</b> {anamnese.queixaInicial}</p>
            <p><b>Descrição:</b> {anamnese.descricaoSessao}</p>
            <p><b>Análise:</b> {anamnese.analiseSessao}</p>
          </>
        )}
      </div>

      {/* SESSÕES */}
      <div style={{
        background: "white",
        padding: 25,
        borderRadius: 16,
        boxShadow: "0 5px 20px rgba(0,0,0,0.08)"
      }}>
        <div style={{
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          marginBottom: 20
        }}>
          <h3>📚 Sessões</h3>

          <button
            onClick={() => navigate(`/sessao/cadastrar/${id}`)}
            style={{
              padding: "10px 14px",
              borderRadius: 8,
              border: "none",
              background: "#1f6f78",
              color: "white",
              cursor: "pointer"
            }}
          >
            ➕ Nova Sessão
          </button>
        </div>

        {sessoes && sessoes.length === 0 ? (
          <p>Nenhuma sessão registrada.</p>
        ) : (
          <ul style={{ listStyle: "none", padding: 0 }}>
            {sessoes?.map(s => (
              <li key={s.id} style={{
                border: "1px solid #eee",
                padding: 12,
                borderRadius: 10,
                marginBottom: 10
              }}>
                <p>
                  <b>Data:</b> {s.dataSessao}
                </p>

                <p>
                  <b>Queixas:</b> {s.possiveisQueixas}
                </p>

                <button
                  onClick={() => {
                    if (!s?.id) {
                      alert("Sessão inválida");
                      return;
                    }

                    window.open(
                      `http://localhost:8080/sessoes/${s.id}/pdf`,
                      "_blank"
                    );
                  }}
                  style={{
                    marginTop: 8,
                    padding: 8,
                    borderRadius: 6,
                    border: "none",
                    background: "#e76f51",
                    color: "white",
                    cursor: "pointer"
                  }}
                >
                📄 PDF
                </button>
              </li>
            ))}
          </ul>
        )}
      </div>
    </div>
  );
}