package com.example.meu_dia_brumado.service;

import static com.example.meu_dia_brumado.service.Validacao.ENDERECO;
import static com.example.meu_dia_brumado.service.Validacao.NOME;
import static com.example.meu_dia_brumado.service.Validacao.TELEFONE;
import static com.example.meu_dia_brumado.service.Validacao.TEXTO_LONGO;
import static com.example.meu_dia_brumado.service.Validacao.erro;
import static com.example.meu_dia_brumado.service.Validacao.naoEncontrado;
import static com.example.meu_dia_brumado.service.Validacao.obrigatorio;
import static com.example.meu_dia_brumado.service.Validacao.opcional;

import com.example.meu_dia_brumado.model.Agente;
import com.example.meu_dia_brumado.model.Agressor;
import com.example.meu_dia_brumado.model.MedidaProtetiva;
import com.example.meu_dia_brumado.model.Ocorrencia;
import com.example.meu_dia_brumado.model.Regiao;
import com.example.meu_dia_brumado.model.Ronda;
import com.example.meu_dia_brumado.model.SensitiveDataConverter;
import com.example.meu_dia_brumado.model.Supervisor;
import com.example.meu_dia_brumado.model.UsuarioAdministrativo;
import com.example.meu_dia_brumado.model.Vitima;
import com.example.meu_dia_brumado.repository.AgenteRepository;
import com.example.meu_dia_brumado.repository.AgressorRepository;
import com.example.meu_dia_brumado.repository.MedidaProtetivaRepository;
import com.example.meu_dia_brumado.repository.OcorrenciaRepository;
import com.example.meu_dia_brumado.repository.RegiaoRepository;
import com.example.meu_dia_brumado.repository.RondaRepository;
import com.example.meu_dia_brumado.repository.SupervisorRepository;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import com.example.meu_dia_brumado.repository.VitimaRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OperacaoService {
    public static final Set<String> STATUS_MEDIDA = Set.of("VIGENTE", "VENCIDA", "REVOGADA", "ENCERRADA");
    private static final int MAX_IDENTIFICACAO = 100;

    private final VitimaRepository vitimas;
    private final AgressorRepository agressores;
    private final RegiaoRepository regioes;
    private final AgenteRepository agentes;
    private final SupervisorRepository supervisores;
    private final RondaRepository rondas;
    private final OcorrenciaRepository ocorrencias;
    private final MedidaProtetivaRepository medidas;
    private final UsuarioAdministrativoRepository usuarios;
    private final AlertasMedidaService alertas;

    public OperacaoService(VitimaRepository vitimas, AgressorRepository agressores,
            RegiaoRepository regioes, AgenteRepository agentes, SupervisorRepository supervisores,
            RondaRepository rondas, OcorrenciaRepository ocorrencias, MedidaProtetivaRepository medidas,
            UsuarioAdministrativoRepository usuarios, AlertasMedidaService alertas) {
        this.vitimas = vitimas; this.agressores = agressores; this.regioes = regioes;
        this.agentes = agentes; this.supervisores = supervisores; this.rondas = rondas;
        this.ocorrencias = ocorrencias; this.medidas = medidas; this.usuarios = usuarios;
        this.alertas = alertas;
    }


    @Transactional(readOnly = true)
    public List<Map<String, Object>> listarVitimas() {
        return vitimas.findAll().stream()
                .map(v -> resumoPessoa(v.getId(), v.getNome(), v.getCpf(), v.getTelefone()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Vitima buscarVitima(Long id) {
        return vitimas.findById(id).orElseThrow(() -> naoEncontrado("Vítima"));
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> listarAgressores() {
        return agressores.findAll().stream()
                .map(a -> resumoPessoa(a.getId(), a.getNome(), a.getCpf(), a.getTelefone()))
                .toList();
    }

    private Map<String, Object> resumoPessoa(Long id, String nome, String cpf, String telefone) {
        Map<String, Object> pessoa = new LinkedHashMap<>();
        pessoa.put("id", id);
        pessoa.put("nome", nome);
        pessoa.put("cpf", Validacao.mascararCpf(cpf));
        pessoa.put("telefone", telefone);
        return pessoa;
    }

    @Transactional(readOnly = true)
    public Agressor buscarAgressor(Long id) {
        return agressores.findById(id).orElseThrow(() -> naoEncontrado("Agressor"));
    }

    @Transactional(readOnly = true)
    public List<Ronda> listarRondas() { return rondas.findAll(); }

    @Transactional(readOnly = true)
    public List<Ocorrencia> listarOcorrencias() { return ocorrencias.findAllByOrderByDataHoraDesc(); }

    @Transactional(readOnly = true)
    public List<Regiao> listarRegioes() { return regioes.findAll(); }

    @Transactional(readOnly = true)
    public List<Agente> listarAgentes() { return agentes.findAll(); }

    @Transactional(readOnly = true)
    public List<Supervisor> listarSupervisores() { return supervisores.findAll(); }

    @Transactional(readOnly = true)
    public List<MedidaProtetiva> listarMedidas() { return medidas.findAll(); }

    @Transactional(readOnly = true)
    public List<MedidaProtetiva> listarMedidasDaVitima(Long vitimaId) {
        if (!vitimas.existsById(vitimaId)) throw naoEncontrado("Vítima");
        return medidas.findByVitimaIdOrderByDataInicioDesc(vitimaId);
    }

    @Transactional(readOnly = true)
    public List<Ocorrencia> historicoVitima(Long vitimaId) {
        if (!vitimas.existsById(vitimaId)) throw naoEncontrado("Vítima");
        return ocorrencias.findByVitimaIdOrderByDataHoraDesc(vitimaId);
    }

    @Transactional(readOnly = true)
    public List<Ocorrencia> historicoAgressor(Long agressorId) {
        if (!agressores.existsById(agressorId)) throw naoEncontrado("Agressor");
        return ocorrencias.findByAgressorIdOrderByDataHoraDesc(agressorId);
    }

    @Transactional(readOnly = true)
    public List<Ocorrencia> ocorrenciasDaRonda(Long rondaId) {
        if (!rondas.existsById(rondaId)) throw naoEncontrado("Ronda");
        return ocorrencias.findByRondaIdOrderByDataHoraDesc(rondaId);
    }


    public Vitima cadastrarVitima(String nome, String cpf, String endereco, String telefone) {
        String documento = Validacao.cpf(cpf);
        String hash = SensitiveDataConverter.fingerprint(documento);
        if (vitimas.existsByCpfHash(hash)) throw erro(HttpStatus.CONFLICT, "CPF já cadastrado");
        Vitima vitima = new Vitima(obrigatorio(nome, "nome", NOME), documento,
                obrigatorio(endereco, "endereço", ENDERECO), obrigatorio(telefone, "telefone", TELEFONE));
        vitima.setCpfHash(hash);
        return vitimas.save(vitima);
    }

    public Vitima atualizarVitima(Long id, String nome, String cpf, String endereco, String telefone) {
        Vitima item = buscarVitima(id);
        String documento = Validacao.cpf(cpf);
        String hash = SensitiveDataConverter.fingerprint(documento);
        if (!documento.equals(item.getCpf()) && vitimas.existsByCpfHash(hash)) {
            throw erro(HttpStatus.CONFLICT, "CPF já cadastrado");
        }
        item.setNome(obrigatorio(nome, "nome", NOME));
        item.setCpf(documento);
        item.setCpfHash(hash);
        item.setEndereco(obrigatorio(endereco, "endereço", ENDERECO));
        item.setTelefone(obrigatorio(telefone, "telefone", TELEFONE));
        return vitimas.save(item);
    }

    public Agressor cadastrarAgressor(String nome, String cpf, String endereco, String telefone) {
        return agressores.save(new Agressor(obrigatorio(nome, "nome", NOME), cpfOpcional(cpf),
                opcional(endereco, "endereço", ENDERECO), opcional(telefone, "telefone", TELEFONE)));
    }

    public Agressor atualizarAgressor(Long id, String nome, String cpf, String endereco, String telefone) {
        Agressor item = buscarAgressor(id);
        item.setNome(obrigatorio(nome, "nome", NOME));
        item.setCpf(cpfOpcional(cpf));
        item.setEndereco(opcional(endereco, "endereço", ENDERECO));
        item.setTelefone(opcional(telefone, "telefone", TELEFONE));
        return agressores.save(item);
    }


    public Regiao cadastrarRegiao(String nome, String municipio) {
        String n = obrigatorio(nome, "nome", 120);
        String m = obrigatorio(municipio, "município", 120);
        if (regioes.existsByNomeIgnoreCaseAndMunicipioIgnoreCase(n, m)) {
            throw erro(HttpStatus.CONFLICT, "Região já cadastrada");
        }
        return regioes.save(new Regiao(n, m));
    }

    public Regiao atualizarRegiao(Long id, String nome, String municipio) {
        Regiao regiao = regioes.findById(id).orElseThrow(() -> naoEncontrado("Região"));
        String n = obrigatorio(nome, "nome", 120);
        String m = obrigatorio(municipio, "município", 120);
        boolean mudou = !n.equalsIgnoreCase(regiao.getNome()) || !m.equalsIgnoreCase(regiao.getMunicipio());
        if (mudou && regioes.existsByNomeIgnoreCaseAndMunicipioIgnoreCase(n, m)) {
            throw erro(HttpStatus.CONFLICT, "Região já cadastrada");
        }
        regiao.setNome(n);
        regiao.setMunicipio(m);
        return regioes.save(regiao);
    }

    public Agente cadastrarAgente(Long usuarioId, String matricula, String posto, String contato) {
        UsuarioAdministrativo usuario = usuarioComPerfil(usuarioId, "AGENTE");
        String mat = obrigatorio(matricula, "matrícula", 40);
        if (agentes.existsByUsuarioId(usuario.getId())) throw erro(HttpStatus.CONFLICT, "O usuário já possui cadastro de agente");
        if (agentes.existsByMatricula(mat)) throw erro(HttpStatus.CONFLICT, "Matrícula já cadastrada");
        return agentes.save(new Agente(usuario.getId(), mat, opcional(posto, "posto", 120), opcional(contato, "contato", 40)));
    }

    public Supervisor cadastrarSupervisor(Long usuarioId, String matricula, String setor) {
        UsuarioAdministrativo usuario = usuarioComPerfil(usuarioId, "SUPERVISOR");
        String mat = obrigatorio(matricula, "matrícula", 40);
        if (supervisores.existsByUsuarioId(usuario.getId())) throw erro(HttpStatus.CONFLICT, "O usuário já possui cadastro de supervisor");
        if (supervisores.existsByMatricula(mat)) throw erro(HttpStatus.CONFLICT, "Matrícula já cadastrada");
        return supervisores.save(new Supervisor(usuario.getId(), mat, opcional(setor, "setor", 120)));
    }


    public Ronda cadastrarRonda(LocalDateTime dataHora, String local, String situacao,
                                String observacoes, Long regiaoId, Set<Long> agenteIds) {
        validarRonda(dataHora, regiaoId, agenteIds);
        return rondas.save(new Ronda(dataHora, obrigatorio(local, "local", ENDERECO),
                obrigatorio(situacao, "situação", 120), opcional(observacoes, "observações", 2000),
                regiaoId, new LinkedHashSet<>(agenteIds)));
    }

    public Ronda atualizarRonda(Long id, LocalDateTime dataHora, String local, String situacao,
            String observacoes, Long regiaoId, Set<Long> agenteIds) {
        Ronda ronda = rondas.findById(id).orElseThrow(() -> naoEncontrado("Ronda"));
        validarRonda(dataHora, regiaoId, agenteIds);
        ronda.setDataHora(dataHora);
        ronda.setLocal(obrigatorio(local, "local", ENDERECO));
        ronda.setSituacao(obrigatorio(situacao, "situação", 120));
        ronda.setObservacoes(opcional(observacoes, "observações", 2000));
        ronda.setRegiaoId(regiaoId);
        ronda.setAgentesIds(new LinkedHashSet<>(agenteIds));
        return rondas.save(ronda);
    }

    private void validarRonda(LocalDateTime dataHora, Long regiaoId, Set<Long> agenteIds) {
        validarRegiao(regiaoId);
        if (dataHora == null) throw erro(HttpStatus.BAD_REQUEST, "Data e hora da ronda são obrigatórias");
        if (agenteIds == null || agenteIds.isEmpty()) {
            throw erro(HttpStatus.BAD_REQUEST, "Informe pelo menos um agente para a ronda");
        }
        for (Long agenteId : agenteIds) {
            if (agenteId == null || !agentes.existsById(agenteId)) throw naoEncontrado("Agente");
        }
    }


    public Ocorrencia cadastrarOcorrencia(String descricao, LocalDateTime dataHora, String local,
            String situacao, String observacoes, Long vitimaId, Long agressorId, Long regiaoId,
            Long medidaId, Long rondaId, boolean descumprimento) {
        if (vitimaId == null || !vitimas.existsById(vitimaId)) throw naoEncontrado("Vítima");
        if (agressorId != null && !agressores.existsById(agressorId)) throw naoEncontrado("Agressor");
        if (rondaId != null && !rondas.existsById(rondaId)) throw naoEncontrado("Ronda");
        validarRegiao(regiaoId);
        if (dataHora == null) throw erro(HttpStatus.BAD_REQUEST, "Data e hora da ocorrência são obrigatórias");
        if (dataHora.isAfter(LocalDateTime.now().plusMinutes(10))) {
            throw erro(HttpStatus.BAD_REQUEST, "A data da ocorrência não pode estar no futuro");
        }
        if (descumprimento && medidaId == null) {
            throw erro(HttpStatus.BAD_REQUEST, "Informe a medida protetiva relacionada ao possível descumprimento");
        }
        if (medidaId != null) {
            MedidaProtetiva medida = medidas.findById(medidaId).orElseThrow(() -> naoEncontrado("Medida protetiva"));
            if (!medida.getVitimaId().equals(vitimaId)) {
                throw erro(HttpStatus.BAD_REQUEST, "A medida não pertence à vítima informada");
            }
            if (agressorId != null && medida.getAgressorId() != null && !medida.getAgressorId().equals(agressorId)) {
                throw erro(HttpStatus.BAD_REQUEST, "O agressor informado não corresponde ao da medida");
            }
        }
        Ocorrencia salva = ocorrencias.save(new Ocorrencia(obrigatorio(descricao, "descrição", TEXTO_LONGO), dataHora,
                obrigatorio(local, "local", ENDERECO), obrigatorio(situacao, "situação", 120),
                opcional(observacoes, "observações", 2000), vitimaId, agressorId, regiaoId, medidaId,
                rondaId, descumprimento));
        if (descumprimento) alertas.registrarDescumprimento(medidaId, salva.getId(), dataHora);
        return salva;
    }

    public Ocorrencia atualizarOcorrencia(Long id, String descricao, String situacao, String observacoes) {
        Ocorrencia ocorrencia = ocorrencias.findById(id).orElseThrow(() -> naoEncontrado("Ocorrência"));
        ocorrencia.setDescricao(obrigatorio(descricao, "descrição", TEXTO_LONGO));
        ocorrencia.setSituacao(obrigatorio(situacao, "situação", 120));
        ocorrencia.setObservacoes(opcional(observacoes, "observações", 2000));
        return ocorrencias.save(ocorrencia);
    }


    public MedidaProtetiva cadastrarMedida(String identificacao, String tipo, LocalDate inicio,
                                           LocalDate fim, String status, Long vitimaId, Long agressorId) {
        if (vitimaId == null || !vitimas.existsById(vitimaId)) throw naoEncontrado("Vítima");
        if (agressorId != null && !agressores.existsById(agressorId)) throw naoEncontrado("Agressor");
        if (inicio == null || (fim != null && fim.isBefore(inicio))) {
            throw erro(HttpStatus.BAD_REQUEST, "Validade da medida inválida");
        }
        return medidas.save(new MedidaProtetiva(obrigatorio(identificacao, "identificação", MAX_IDENTIFICACAO),
                obrigatorio(tipo, "tipo", NOME), inicio, fim, statusMedida(status), vitimaId, agressorId));
    }

    public MedidaProtetiva atualizarMedida(Long id, LocalDate fim, String status) {
        MedidaProtetiva medida = medidas.findById(id).orElseThrow(() -> naoEncontrado("Medida protetiva"));
        if (fim != null && fim.isBefore(medida.getDataInicio())) {
            throw erro(HttpStatus.BAD_REQUEST, "Validade da medida inválida");
        }
        medida.setDataFim(fim);
        medida.setStatus(statusMedida(status));
        return medidas.save(medida);
    }

    private String statusMedida(String status) {
        String valor = obrigatorio(status, "status", 30).toUpperCase(java.util.Locale.ROOT);
        if (!STATUS_MEDIDA.contains(valor)) {
            throw erro(HttpStatus.BAD_REQUEST, "Status da medida deve ser um de: VIGENTE, VENCIDA, REVOGADA, ENCERRADA");
        }
        return valor;
    }


    private UsuarioAdministrativo usuarioComPerfil(Long usuarioId, String perfil) {
        UsuarioAdministrativo usuario = usuarios.findById(usuarioId).orElseThrow(() -> naoEncontrado("Usuário"));
        if (!perfil.equals(usuario.getPerfil().getNome())) {
            throw erro(HttpStatus.BAD_REQUEST, "O usuário precisa ter perfil " + perfil);
        }
        return usuario;
    }

    private String cpfOpcional(String cpf) {
        return cpf == null || cpf.isBlank() ? null : Validacao.cpf(cpf);
    }

    private void validarRegiao(Long id) {
        if (id == null || !regioes.existsById(id)) throw naoEncontrado("Região");
    }
}
