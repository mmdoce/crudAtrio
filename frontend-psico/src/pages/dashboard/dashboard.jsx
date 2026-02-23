import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Dashboard() {

  const [pacientesDoDia, setPacientesDoDia] = useState([]);
  const [pacientesAtrasados, setPacientesAtrasados] = useState([]);
  const [loading, setLoading] = useState(true);

  const [dashboard, setDashboard] = useState({
    pacientesDoDia: [],
    pacientesAtrasados: [],
    pacientesPendentes: []
  });

  const navigate = useNavigate();

  useEffect(() => {

    fetch("http://localhost:8080/sessoes/dashboard/pacientes")
      .then(res => res.json())
      .then(data => {

        setDashboard({
          pacientesDoDia: data.pacientesDoDia || [],
          pacientesAtrasados: data.pacientesAtrasados || [],
          pacientesPendentes: data.pacientesPendentes || []
        });

      })
      .catch(err => console.error(err));

  }, []);

  const cardStyle = {
     background: "linear-gradient(135deg,#e6f4f1,#dbeafe)",
     borderRadius: "18px",
     padding: "25px",
     boxShadow: "0 4px 12px rgba(0,0,0,0.08)",
     marginBottom: "25px"
   };

   const buttonStyle = {
     background: "#2a9d8f",
     color: "white",
     border: "none",
     padding: "12px 18px",
     borderRadius: "10px",
     cursor: "pointer",
     marginRight: "12px"
   };

   return (
     <div style={{
       padding: "40px",
       background: "#f5f8fa",
       minHeight: "100vh",
       fontFamily: "Arial"
     }}>

       <h1 style={{ color: "#1f6f78" }}>📊 Dashboard Clínico</h1>

       <div style={cardStyle}>
         <h3>📌 Navegação</h3>

         <div style={{ marginTop: "15px" }}>
           <button style={buttonStyle}
             onClick={() => navigate("/cadastrarAluno")}>
             ➕ Cadastrar Aluno
           </button>

           <button style={{ ...buttonStyle, background: "#1f6f78" }}
             onClick={() => navigate("/alunos")}>
             📋 Ver Alunos
           </button>

           <button style={{ ...buttonStyle, background: "#457b9d" }}
             onClick={() => navigate("/agenda")}>
             📅 Agenda
           </button>
         </div>
       </div>

       {/* PACIENTES DO DIA */}
       <div style={cardStyle}>
         <h3 style={{ color: "#2a9d8f" }}>🟢 Pacientes do Dia</h3>

         {dashboard.pacientesDoDia.length === 0 ? (
           <p>✅ Nenhum paciente hoje</p>
         ) : (
           <ul style={{ listStyle: "none", padding: 0 }}>
             {dashboard.pacientesDoDia.map(p => (
               <li key={p.alunoId}
                 style={{
                   padding: 12,
                   background: "white",
                   borderRadius: 8,
                   marginBottom: 8
                 }}>
                 👤 {p.alunoNome}
               </li>
             ))}
           </ul>
         )}
       </div>

       {/* ATRASADOS */}
       <div style={cardStyle}>
         <h3 style={{ color: "#e76f51" }}>🔴 Pacientes Atrasados</h3>

         {dashboard.pacientesAtrasados.length === 0 ? (
           <p>✅ Sem atrasos</p>
         ) : (
           <ul style={{ listStyle: "none", padding: 0 }}>
             {dashboard.pacientesAtrasados.map(p => (
               <li key={p.alunoId}
                 style={{
                   padding: 12,
                   background: "#fff3f0",
                   borderRadius: 8,
                   marginBottom: 8
                 }}>
                 ⚠️ {p.alunoNome}
               </li>
             ))}
           </ul>
         )}
       </div>

     </div>
   );
 }