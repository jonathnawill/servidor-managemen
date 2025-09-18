package com.prefeitura.servidor.config;

import com.prefeitura.servidor.model.Secretaria;
import com.prefeitura.servidor.repository.SecretariaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final SecretariaRepository secretariaRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (secretariaRepository.count() == 0) {
            Secretaria secretaria1 = new Secretaria();
            secretaria1.setNome("Secretaria de Educação");
            secretaria1.setSigla("SEDUC");
            secretariaRepository.save(secretaria1);
            
            Secretaria secretaria2 = new Secretaria();
            secretaria2.setNome("Secretaria de Saúde");
            secretaria2.setSigla("SESAU");
            secretariaRepository.save(secretaria2);
            
            Secretaria secretaria3 = new Secretaria();
            secretaria3.setNome("Secretaria de Administração");
            secretaria3.setSigla("SEAD");
            secretariaRepository.save(secretaria3);
            
            Secretaria secretaria4 = new Secretaria();
            secretaria4.setNome("Secretaria de Obras");
            secretaria4.setSigla("SEOBRAS");
            secretariaRepository.save(secretaria4);
        }
    }
}
