package com.sentinel.ssp.service;

import com.sentinel.ssp.DTO.ProductCreateRequest;
import com.sentinel.ssp.DTO.ProductResponse;
import com.sentinel.ssp.entity.Product;
import com.sentinel.ssp.enums.ProductStatus;
import com.sentinel.ssp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {  //permite que o service salve dados no banco
        this.productRepository = productRepository;
    }

    public ProductResponse create(ProductCreateRequest request) {   // recebe um record  vindo do Controller
        Product p = new Product();  //cria o objeto que será salvo no banco

        p.setName(request.name());              // pega os dados do ProductResponse e coloca na entidade
        p.setUrl(request.url());
        p.setTargetPrice(request.targetPrice());
        p.setEmail(request.notificationEmail());
        p.setStatus(ProductStatus.MONITORING);  // seta status

        p.setCreatedAt(Instant.now()); // registra o momento da criação
        p.setUpdatedAt(Instant.now());  // registra quando há update no product

        Product saved = productRepository.save(p);  //productRepository envia product ciado para o banco

        return new ProductResponse(   //Product -> ProductResponse
                saved.getId(),
                saved.getName(),
                saved.getUrl(),
                saved.getTargetPrice(),
                saved.getEmail(),
                saved.getStatus(),
                saved.getCreatedAt(),
                saved.getUpdatedAt()
        );
    }
}


