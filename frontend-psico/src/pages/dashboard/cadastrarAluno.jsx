import { useState } from "react";

export default function CadastrarAluno() {

  const [nome, setNome] = useState("");
  const [dataNascimento, setDataNascimento] = useState("");
  const [documento, setDocumento] = useState("");

  const [sucesso, setSucesso] = useState("");
  const [erro, setErro] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    setErro("");
    setSucesso("");

    if (!nome || !dataNascimento || !documento) {
      setErro("Preencha todos os campos");
      return;
    }

    try {
      const response = await fetch("http://localhost:8080/alunos", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          alunoNome: nome,
          alunoDataNascimento: dataNascimento,
          alunoDocumento: documento
        })
      });

      if (response.ok) {
        setSucesso("Aluno cadastrado com sucesso!");

        setNome("");
        setDataNascimento("");
        setDocumento("");

      } else {
        setErro("Erro ao cadastrar aluno");
      }

    } catch {
      setErro("Erro ao conectar com servidor");
    }
  };

  return (
    <div style={{
      height: "100vh",
      display: "flex",
      justifyContent: "center",
      alignItems: "center",
      background: "linear-gradient(135deg,#e3f2fd,#e8f5e9)"
    }}>

      <div style={{
        width: "420px",
        padding: "35px",
        borderRadius: "18px",
        background: "white",
        boxShadow: "0 8px 25px rgba(0,0,0,0.08)"
      }}>

        <h2 style={{
          textAlign: "center",
          color: "#1f6f78",
          marginBottom: "25px"
        }}>
          🧾 Cadastrar Aluno
        </h2>

        {erro && (
          <p style={{
            color: "#e63946",
            textAlign: "center"
          }}>
            {erro}
          </p>
        )}

        {sucesso && (
          <p style={{
            color: "#2a9d8f",
            textAlign: "center"
          }}>
            {sucesso}
          </p>
        )}

        <form onSubmit={handleSubmit}>

          <input
            placeholder="Nome completo"
            value={nome}
            onChange={(e) => setNome(e.target.value)}
            style={inputStyle}
          />

          <input
            type="date"
            value={dataNascimento}
            onChange={(e) => setDataNascimento(e.target.value)}
            style={inputStyle}
          />

          <input
            placeholder="Documento"
            value={documento}
            onChange={(e) => setDocumento(e.target.value)}
            style={inputStyle}
          />

          <button style={buttonStyle} type="submit">
            Cadastrar Aluno
          </button>

        </form>

      </div>
    </div>
  );
}

/* Styles */

const inputStyle = {
  width: "100%",
  padding: "14px",
  marginBottom: "15px",
  borderRadius: "10px",
  border: "1px solid #ddd",
  outline: "none",
  fontSize: "15px"
};

const buttonStyle = {
  width: "100%",
  padding: "14px",
  borderRadius: "10px",
  border: "none",
  background: "#2a9d8f",
  color: "white",
  fontSize: "16px",
  cursor: "pointer",
  transition: "0.3s"
};