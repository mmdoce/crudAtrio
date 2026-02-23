import { useEffect, useState } from "react";

export default function Agenda() {

  const [agenda, setAgenda] = useState([]);

  useEffect(() => {

    fetch("http://localhost:8080/sessoes/dashboard/pacientes")
      .then(res => res.json())
      .then(data => {

        const proximos = [
          ...(data.pacientesDoDia || []),
          ...(data.pacientesPendentes || [])
        ];

        setAgenda(proximos);

      });

  }, []);

  return (
    <div style={{
      padding: 40,
      background: "#f5f8fa",
      minHeight: "100vh"
    }}>
      <h2 style={{ color: "#1f6f78" }}>
        📅 Agenda de Próximos Atendimentos
      </h2>

      {agenda.length === 0 ? (
        <p>✅ Nenhum atendimento próximo</p>
      ) : (
        <ul style={{ listStyle: "none", padding: 0 }}>
          {agenda.map(p => (
            <li key={p.alunoId}
              style={{
                background: "white",
                padding: 15,
                borderRadius: 10,
                marginBottom: 10,
                boxShadow: "0 2px 6px rgba(0,0,0,0.05)"
              }}>
              👤 {p.alunoNome}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}