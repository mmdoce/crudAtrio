import FichaAluno from "./pages/aluno/FichaAluno";
import Alunos from "./pages/Alunos";

<Route path="/alunos" element={<Alunos />} />
<Route path="/aluno/:id" element={<FichaAluno />} />