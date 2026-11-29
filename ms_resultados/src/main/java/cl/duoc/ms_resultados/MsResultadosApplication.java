package cl.duoc.ms_resultados;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsResultadosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsResultadosApplication.class, args);
	}

}
