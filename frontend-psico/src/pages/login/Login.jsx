import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login() {
const [usuario, setUsuario] = useState("");
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [erro, setErro] = useState("");

  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const response = await fetch("http://localhost:8080/auth/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({ email, senha })
      });

      if (response.ok) {
        localStorage.setItem("token", "logged");
        navigate("/dashboard");
      } else {
        setErro("Email ou senha inválidos");
      }

    } catch {
      setErro("Erro ao conectar com servidor");
    }
  };;

  return (
     <div style={{
          height: "100vh",
          display: "flex",
          justifyContent: "center",
          alignItems: "center",
          background: "linear-gradient(135deg,#e3f2fd,#e8f5e9)"
        }}>

          <div style={{
            width: "380px",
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
              🔐 Sistema Clínico
            </h2>

            {erro && (
              <p style={{
                color: "#e63946",
                textAlign: "center"
              }}>
                {erro}
              </p>
            )}

            <form onSubmit={handleLogin}>

             <input
               placeholder="Usuário"
               value={email}
               onChange={(e) => setEmail(e.target.value)}
                style={{
                  width: "100%",
                  padding: "14px",
                  marginBottom: "15px",
                  borderRadius: "10px",
                  border: "1px solid #ddd"
                }}
              />

              <input
                type="password"
                placeholder="Senha"
                value={senha}
                onChange={(e) => setSenha(e.target.value)}
                style={{
                  width: "100%",
                  padding: "14px",
                  marginBottom: "20px",
                  borderRadius: "10px",
                  border: "1px solid #ddd"
                }}
              />

              <button
                type="submit"
                style={{
                  width: "100%",
                  padding: "14px",
                  borderRadius: "10px",
                  border: "none",
                  background: "#2a9d8f",
                  color: "white",
                  fontSize: "16px",
                  cursor: "pointer"
                }}
              >
                Entrar
              </button>

            </form>

          </div>
        </div>
      );
}