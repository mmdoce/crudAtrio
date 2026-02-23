import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./pages/login/Login";
import Dashboard from "./pages/dashboard/dashboard";
import CadastrarAluno from "./pages/dashboard/cadastrarAluno";
import Alunos from "./pages/dashboard/aluno";
import Agenda from "./pages/dashboard/agenda";
import FichaAluno from "./pages/aluno/FichaAluno";
import FormAnamnese from "./pages/anaminese/FormAnamnese";
import FormSessao from "./pages/sessao/FormSessao";

import ProtectedRoute from "./components/ProtectedRoute";

function App() {
  return (
    <BrowserRouter>
      <Routes>

        <Route path="/" element={<Login />} />

        <Route
          path="/dashboard"
          element={
            <ProtectedRoute>
              <Dashboard />
            </ProtectedRoute>
          }
        />

        <Route path="/cadastrarAluno" element={<CadastrarAluno />} />
        <Route path="/alunos" element={<Alunos />} />
        <Route path="/agenda" element={<Agenda />} />

        {/* ⭐ ROTA DA FICHA DO ALUNO */}
        <Route path="/aluno/:id" element={<FichaAluno />} />
       <Route path="/anamnese/cadastrar/:alunoId" element={<FormAnamnese />} />
       <Route path="/sessao/cadastrar/:alunoId" element={<FormSessao />} />

      </Routes>
    </BrowserRouter>
  );
}

export default App;