package com.marketplace.photo;

import com.marketplace.photo.model.Photo;
import com.marketplace.photo.repository.PhotoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PhotoMarketApplication {

	public static void main(String[] args) {

		SpringApplication.run(PhotoMarketApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(PhotoRepository photoRepository) {
		return args -> {

			Photo p1 = new Photo();
			p1.setTitle("Plage");
			p1.setDescription("Mer plage été sable");
			p1.setUrl("/images/plage.png");
			p1.setWatermarkUrl("/images/plage_watermark.png");

			photoRepository.save(p1);

			Photo p2 = new Photo();
			p2.setTitle("Montagne");
			p2.setDescription("Neige montagne hiver");
			p2.setUrl("/images/montagne.png");
			p2.setWatermarkUrl("/images/montagne_watermark.png");

			photoRepository.save(p2);

			Photo p3 = new Photo();
			p3.setTitle("Ville");
			p3.setDescription("Ville nuit lumieres");
			p3.setUrl("/images/ville.png");
			p3.setWatermarkUrl("/images/ville_watermark.png");

			photoRepository.save(p3);

			System.out.println("Données initialisées :)");
		};
	}
}
