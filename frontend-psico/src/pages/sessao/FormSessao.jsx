import { useState } from "react";
import { useParams, useNavigate, useLocation } from "react-router-dom";

export default function FormSessao() {

  const { alunoId } = useParams();
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [sucesso, setSucesso] = useState("");
  const [erro, setErro] = useState("");

  const [form, setForm] = useState({
    dataSessao: "",
    dataProximaSessao: "",
    atendimentoPsicologico: "",
    evolucaoVinculoFamiliar: "",
    atividadesLaborterapicas: "",
    acompanhamentoMedico: "",
    acompanhamentoEspiritual: "",
    possiveisQueixas: ""
  });

  function handleChange(e) {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  }

  async function handleSubmit(e) {
    e.preventDefault();

    setErro("");
    setSucesso("");
    setLoading(true);

    try {

      const response = await fetch(
        `http://localhost:8080/sessoes?alunoId=${alunoId}`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(form)
        }
      );

      if (response.ok) {
        setSucesso("Sessão cadastrada com sucesso!");

        setTimeout(() => {
          navigate(`/aluno/${alunoId}`);
        }, 1200);

      } else {
        setErro("Erro ao cadastrar sessão");
      }

    } catch {
      setErro("Erro de conexão com servidor");
    }

    setLoading(false);
  }

  return (
    <div style={{
      padding: 40,
      background: "linear-gradient(135deg,#e3f2fd,#e8f5e9)",
      minHeight: "100vh"
    }}>

      <h2>📚 Nova Sessão</h2>

      {erro && <p style={{ color: "red" }}>{erro}</p>}
      {sucesso && <p style={{ color: "green" }}>{sucesso}</p>}

      <form onSubmit={handleSubmit} style={{
        background: "white",
        padding: 30,
        borderRadius: 16,
        boxShadow: "0 5px 20px rgba(0,0,0,0.08)",
        maxWidth: 700
      }}>

        <input
          type="date"
          name="dataSessao"
          value={form.dataSessao}
          onChange={handleChange}
          placeholder="Data da Sessão"
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <input
          type="date"
          name="dataProximaSessao"
          value={form.dataProximaSessao}
          onChange={handleChange}
          placeholder="Próxima Sessão"
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <textarea
          name="atendimentoPsicologico"
          placeholder="Atendimento psicológico"
          value={form.atendimentoPsicologico}
          onChange={handleChange}
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <textarea
          name="evolucaoVinculoFamiliar"
          placeholder="Evolução vínculo familiar"
          value={form.evolucaoVinculoFamiliar}
          onChange={handleChange}
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <textarea
          name="atividadesLaborterapicas"
          placeholder="Atividades laborterapêuticas"
          value={form.atividadesLaborterapicas}
          onChange={handleChange}
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <textarea
          name="acompanhamentoMedico"
          placeholder="Acompanhamento médico"
          value={form.acompanhamentoMedico}
          onChange={handleChange}
          style={{ width: "100%", padding: 12, marginBottom: 15 }}
        />

        <textarea
          name="acompanhamentoEspiritual"
          placeholder="Acompanhamento espiritual"
          value={form.acompanhamentoEspiritual}
          onChange={handleChange}
          style={{ width: "100%", marginBottom: 15, padding: 12 }}
        />

        <textarea
          name="possiveisQueixas"
          placeholder="Possíveis queixas"
          value={form.possiveisQueixas}
          onChange={handleChange}
          style={{ width: "100%", padding: 12, marginBottom: 20 }}
        />

        <button
          type="submit"
          disabled={loading}
          style={{
            width: "100%",
            padding: 14,
            background: "#2a9d8f",
            color: "white",
            border: "none",
            borderRadius: 10,
            cursor: "pointer"
          }}
        >
          {loading ? "Salvando..." : "Salvar Sessão"}
        </button>

      </form>
    </div>
  );
}