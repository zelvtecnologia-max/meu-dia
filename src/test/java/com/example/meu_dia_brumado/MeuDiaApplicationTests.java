package com.example.meu_dia_brumado;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.meu_dia_brumado.model.Administrador;
import com.example.meu_dia_brumado.model.PerfilAcesso;
import com.example.meu_dia_brumado.model.SensitiveDataConverter;
import com.example.meu_dia_brumado.repository.UsuarioAdministrativoRepository;
import com.example.meu_dia_brumado.service.RelatorioEstatisticoService;
import com.example.meu_dia_brumado.repository.PerfilAcessoRepository;
import com.example.meu_dia_brumado.service.UsuarioAdministrativoService;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MeuDiaApplicationTests {
	@Autowired
	private PerfilAcessoRepository perfis;

	@Autowired
	private RelatorioEstatisticoService relatorios;

	@Autowired
	private UsuarioAdministrativoService usuarios;

	@Autowired
	private UsuarioAdministrativoRepository usuariosRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void perfisIniciaisCarregamPermissoesDoDiagrama() {
		PerfilAcesso administrador = perfis.findByNomeIgnoreCase("ADMINISTRADOR").orElseThrow();
		PerfilAcesso agente = perfis.findByNomeIgnoreCase("AGENTE").orElseThrow();

		assertThat(administrador.verificarAcesso("GERENCIAR_USUARIOS")).isTrue();
		assertThat(agente.verificarAcesso("OPERAR_ATENDIMENTOS")).isTrue();
		assertThat(agente.verificarAcesso("GERENCIAR_USUARIOS")).isFalse();
	}

	@Test
	void relatorioGeradoPodeSerConsultadoPorId() {
		var criado = relatorios.gerar(LocalDate.now().withDayOfMonth(1), LocalDate.now());
		var consultado = relatorios.consultar(criado.getIdRelatorio());

		assertThat(consultado.getPeriodo()).isEqualTo(criado.getPeriodo());
		assertThat(consultado.getIndicadoresAnonimizados()).contains("rondas", "ocorrencias");
	}

	@Test
	void contaAdministrativaUsaSubclasseEAutoridadesDoPerfil() {
		String email = "admin-" + UUID.randomUUID() + "@example.com";
		usuarios.cadastrar("Admin de teste", email, "SenhaForteCom12!", "ADMINISTRADOR");

		var entidade = usuariosRepository.findByEmailHash(SensitiveDataConverter.fingerprint(email)).orElseThrow();
		var autenticacao = usuarios.loadUserByUsername(email);

		assertThat(entidade).isInstanceOf(Administrador.class);
		assertThat(autenticacao.getAuthorities()).extracting("authority")
				.contains("ROLE_ADMINISTRADOR", "GERENCIAR_USUARIOS", "CONSULTAR_AUDITORIA");
	}

}
