package fr.alten.productservice;

import fr.alten.productservice.infrastructure.adapter.out.persistence.ProductRepository;
import fr.alten.productservice.infrastructure.adapter.out.persistence.entity.ProductEntity;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
@OpenAPIDefinition(info = @Info(title = "Product API"))
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }


    @Bean
    @Profile("!test")
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        log.info("================= Initialization ================");
        return args -> {
            List<ProductEntity> productEntities = List.of(
                    ProductEntity.builder()
                            .code("123").description("Alten_computer").price(Double.valueOf(900))
                            .build(),
                    ProductEntity.builder()
                            .code("456)'").description("Alten_printer").price(Double.valueOf(300))
                            .build(),
                    ProductEntity.builder()
                            .code("789").description("Alten_desk").price(Double.valueOf(200))
                            .build()
            );
            productRepository.saveAll(productEntities);
        };
    }


}




