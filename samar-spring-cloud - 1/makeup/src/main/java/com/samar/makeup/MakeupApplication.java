package com.samar.makeup;

import com.samar.makeup.entities.Makeup;
import com.samar.makeup.repos.MakeupRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MakeupApplication {

	public static void main(String[] args) {
		SpringApplication.run(MakeupApplication.class, args);
	}
    @Bean
    CommandLineRunner commandLineRunner(MakeupRepository makeupRepository) {
        return args -> {

            makeupRepository.save(Makeup.builder()
                    .marque("Sephora")
                    .nom("Blush")
                    .prix(22.0)
                    .type("Blush Rose")
                    .build());

            makeupRepository.save(Makeup.builder()
                    .marque("Kiko")
                    .nom("Mascara")
                    .prix(19.5)
                    .type("Mascara bleu ")
                    .build());
        };
    }

}
