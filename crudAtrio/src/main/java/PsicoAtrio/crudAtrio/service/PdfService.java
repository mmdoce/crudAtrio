package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.entity.Sessao;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
@Service
public class PdfService {


    public byte[] gerarPdfSessao(Sessao sessao) {

        try {

            Document document = new Document();
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            PdfWriter.getInstance(document, out);
            document.open();

            Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font subTituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            /* ===== LOGO ===== */
            try {
                String logoPath = getClass()
                        .getResource("/static/images/logo.png")
                        .getPath();

                Image logo = Image.getInstance(logoPath);
                logo.scaleToFit(120, 120);
                logo.setAlignment(Image.ALIGN_CENTER);

                document.add(logo);
                document.add(new Paragraph(" "));
            } catch (Exception ignored){}

            /* ===== TÍTULO ===== */
            document.add(new Paragraph("RELATÓRIO MÉDICO", tituloFont));
            document.add(new Paragraph("Sistema PAS"));
            document.add(new Paragraph(" "));

            /* ===== PACIENTE ===== */
            document.add(new Paragraph("PACIENTE", subTituloFont));

            if(sessao.getAluno() != null){

                document.add(new Paragraph("Nome: " +
                        optional(sessao.getAluno().getAlunoNome())));

                document.add(new Paragraph("Documento: " +
                        optional(sessao.getAluno().getAlunoDocumento())));
            }

            document.add(new Paragraph(" "));

            /* ===== DADOS DA SESSÃO ===== */
            document.add(new Paragraph("DADOS DA SESSÃO", subTituloFont));

            document.add(new Paragraph("Data: " +
                    optional(sessao.getDataSessao())));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Atendimento Psicológico", subTituloFont));
            document.add(new Paragraph(optional(sessao.getAtendimentoPsicologico())));

            document.add(new Paragraph("Evolução do Vínculo Familiar", subTituloFont));
            document.add(new Paragraph(optional(sessao.getEvolucaoVinculoFamiliar())));

            document.add(new Paragraph("Atividades Laborterápicas", subTituloFont));
            document.add(new Paragraph(optional(sessao.getAtividadesLaborterapicas())));

            document.add(new Paragraph("Acompanhamento Médico", subTituloFont));
            document.add(new Paragraph(optional(sessao.getAcompanhamentoMedico())));

            document.add(new Paragraph("Acompanhamento Espiritual", subTituloFont));
            document.add(new Paragraph(optional(sessao.getAcompanhamentoEspiritual())));

            document.add(new Paragraph("Queixas", subTituloFont));
            document.add(new Paragraph(optional(sessao.getPossiveisQueixas())));

            document.add(new Paragraph(" "));

            /* ===== ASSINATURA ===== */
            document.add(new Paragraph("___________________________"));
            if(sessao.getPsicologo() != null){

                document.add(new Paragraph("Psicólogo: " +
                        optional(sessao.getPsicologo().getNome()), normalFont));

                document.add(new Paragraph("CRP: " +
                        optional(sessao.getPsicologo().getCrp()), normalFont));
            }

            document.close();

            return out.toByteArray();

        } catch (Exception e){
            throw new RuntimeException("Erro ao gerar PDF", e);
        }
    }

    private String optional(Object value){
        return value != null ? value.toString() : "";
    }


}


