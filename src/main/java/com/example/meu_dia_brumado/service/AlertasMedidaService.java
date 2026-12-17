package com.example.meu_dia_brumado.service;

import com.example.meu_dia_brumado.model.AlertaMedida;
import com.example.meu_dia_brumado.model.MedidaProtetiva;
import com.example.meu_dia_brumado.repository.AlertaMedidaRepository;
import com.example.meu_dia_brumado.repository.MedidaProtetivaRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AlertasMedidaService {
    public static final String STATUS_MEDIDA_VIGENTE = "VIGENTE";
    public static final String STATUS_MEDIDA_VENCIDA = "VENCIDA";
    private static final int DIAS_ANTECEDENCIA = 30;

    private final MedidaProtetivaRepository medidas;
    private final AlertaMedidaRepository alertas;

    public AlertasMedidaService(MedidaProtetivaRepository medidas, AlertaMedidaRepository alertas) {
        this.medidas = medidas;
        this.alertas = alertas;
    }

    @Transactional
    public List<AlertaMedida> listarAlertasAtivos() {
        verificarVencimentos();
        return alertas.findByStatusOrderByDataHoraDesc(AlertaMedida.STATUS_ATIVO);
    }

    @Scheduled(cron = "0 0 6 * * *")
    @Transactional
    public void verificarVencimentos() {
        LocalDate hoje = LocalDate.now();
        List<MedidaProtetiva> candidatas = medidas.findByStatusAndDataFimIsNotNullAndDataFimLessThanEqual(
                STATUS_MEDIDA_VIGENTE, hoje.plusDays(DIAS_ANTECEDENCIA));
        for (MedidaProtetiva medida : candidatas) {
            LocalDate fim = medida.getDataFim();
            if (fim.isBefore(hoje)) {
                medida.setStatus(STATUS_MEDIDA_VENCIDA);
                medidas.save(medida);
                criarSeNovo(medida.getId(), AlertaMedida.TIPO_VENCIMENTO, "vencida:" + fim,
                        "Medida protetiva vencida em " + fim, LocalDateTime.now());
            } else {
                criarSeNovo(medida.getId(), AlertaMedida.TIPO_VENCIMENTO, "fim:" + fim,
                        "Medida protetiva próxima do vencimento em " + fim, LocalDateTime.now());
            }
        }
    }

    @Transactional
    public void registrarDescumprimento(Long medidaId, Long ocorrenciaId, LocalDateTime dataHora) {
        criarSeNovo(medidaId, AlertaMedida.TIPO_DESCUMPRIMENTO, "ocorrencia:" + ocorrenciaId,
                "Foi registrado possível descumprimento de medida protetiva.", dataHora);
    }

    @Transactional
    public AlertaMedida marcarTratado(Long id) {
        AlertaMedida alerta = alertas.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Alerta não encontrado"));
        alerta.setStatus(AlertaMedida.STATUS_TRATADO);
        return alertas.save(alerta);
    }

    private void criarSeNovo(Long medidaId, String tipo, String referencia, String mensagem, LocalDateTime dataHora) {
        if (!alertas.existsByMedidaProtetivaIdAndTipoAndReferencia(medidaId, tipo, referencia)) {
            alertas.save(new AlertaMedida(medidaId, dataHora, tipo, mensagem, AlertaMedida.STATUS_ATIVO, referencia));
        }
    }
}
