package br.com.fiap.missao_espacial;

import br.com.fiap.missao_espacial.model.RegistroOperacional;
import br.com.fiap.missao_espacial.model.Sensor;
import br.com.fiap.missao_espacial.model.SistemaMonitorado;
import br.com.fiap.missao_espacial.repository.RegistroOperacionalRepository;
import br.com.fiap.missao_espacial.repository.SensorRepository;
import br.com.fiap.missao_espacial.repository.SistemaMonitoradoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MissaoEspacialApplication {

	public static void main(String[] args) {
		SpringApplication.run(MissaoEspacialApplication.class, args);
	}

	@Bean
	public CommandLineRunner carregarDadosIniciais(
			SistemaMonitoradoRepository sistemaRepo,
			SensorRepository sensorRepo,
			RegistroOperacionalRepository registroRepo) {
		return args -> {
			// 1. Criação dos Sistemas Monitorados
			SistemaMonitorado sisVida = new SistemaMonitorado();
			sisVida.setNomeSistema("Suporte de Vida");
			sisVida.setResponsavel("Equipe Alpha");
			sisVida = sistemaRepo.save(sisVida);

			SistemaMonitorado sisProp = new SistemaMonitorado();
			sisProp.setNomeSistema("Propulsão e Motores");
			sisProp.setResponsavel("Equipe Bravo");
			sisProp = sistemaRepo.save(sisProp);

			SistemaMonitorado sisNav = new SistemaMonitorado();
			sisNav.setNomeSistema("Navegação Espacial");
			sisNav.setResponsavel("Equipe Charlie");
			sisNav = sistemaRepo.save(sisNav);

			// 2. Criação dos 5 Sensores
			Sensor s1 = new Sensor(); s1.setNomeSensor("Sensor de O2"); s1.setSistemaMonitorado(sisVida); sensorRepo.save(s1);
			Sensor s2 = new Sensor(); s2.setNomeSensor("Pressão da Cabine"); s2.setSistemaMonitorado(sisVida); sensorRepo.save(s2);
			Sensor s3 = new Sensor(); s3.setNomeSensor("Temperatura do Motor"); s3.setSistemaMonitorado(sisProp); sensorRepo.save(s3);
			Sensor s4 = new Sensor(); s4.setNomeSensor("Nível de Combustível"); s4.setSistemaMonitorado(sisProp); sensorRepo.save(s4);
			Sensor s5 = new Sensor(); s5.setNomeSensor("Giroscópio Principal"); s5.setSistemaMonitorado(sisNav); sensorRepo.save(s5);

			// 3. Leituras Iniciais (Para o dashboard não nascer vazio)
			RegistroOperacional r1 = new RegistroOperacional();
			r1.setDetalhesOperacionais("Níveis de O2 estabilizados na cabine principal.");
			r1.setAlertaCritico(false);
			r1.setSensor(s1);
			registroRepo.save(r1);

			RegistroOperacional r2 = new RegistroOperacional();
			r2.setDetalhesOperacionais("Aquecimento detectado no propulsor direito.");
			r2.setAlertaCritico(true);
			r2.setSensor(s3);
			registroRepo.save(r2);

			System.out.println("--- BANCO POPULADO COM SUCESSO ---");
			System.out.println("Sistemas e Sensores (IDs 1 a 5) prontos para uso.");
		};
	}
}