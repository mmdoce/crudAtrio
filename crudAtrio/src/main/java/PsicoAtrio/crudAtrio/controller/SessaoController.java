package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.entity.Aluno;
import PsicoAtrio.crudAtrio.entity.DashboardPacienteDTO;
import PsicoAtrio.crudAtrio.entity.Sessao;
import PsicoAtrio.crudAtrio.service.PdfService;
import PsicoAtrio.crudAtrio.service.SessaoService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/sessoes")
@CrossOrigin(origins = "*")
public class SessaoController {

    private final SessaoService sessaoService;
    private final PdfService pdfService;

    public SessaoController(SessaoService sessaoService, PdfService pdfService) {
        this.sessaoService = sessaoService;
        this.pdfService = pdfService;
    }

    @PostMapping
    public Sessao criarSessao(@RequestBody Sessao sessao,
                              @RequestParam Long alunoId){
        return sessaoService.criarSessao(alunoId, sessao);
    }

    @GetMapping("/aluno/{alunoId}")
    public List<Sessao> listarSessoes(@PathVariable Long alunoId){
        return sessaoService.listarSessoesDoAluno(alunoId);
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> gerarPdf(@PathVariable Long id) {

        Sessao sessao = sessaoService.buscarPorId(id);

        byte[] pdf = pdfService.gerarPdfSessao(sessao);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    @GetMapping("/pacientes-pendentes")
    public List<Aluno> pacientesPendentes(){
        return sessaoService.listarPacientesParaAtendimento();
    }

    @GetMapping("/dashboard/pacientes")
    public DashboardPacienteDTO dashboard(){
        return sessaoService.montarDashboard();
    }
}