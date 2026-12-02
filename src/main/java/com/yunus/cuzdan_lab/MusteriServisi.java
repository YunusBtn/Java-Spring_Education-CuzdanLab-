package com.yunus.cuzdan_lab;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;// 1) Stereotype annotation: component scan bunları bulur
@Service
public class MusteriServisi { }

// 2) @Bean: scan'in bulamayacağı (kendimizin yazmadığı) sınıfı elle tanıtma
@Configuration
public class ZamanAyari {
    @Bean
    public java.time.Clock saat() {
        return java.time.Clock.systemUTC();
    }
}

// 3) Container'dan nesne almak (genelde gerekmez, Adım 7'de constructor injection göreceğiz)
var context = SpringApplication.run(CuzdanLabApplication.class, args);
SaglikController c = context.getBean(SaglikController.class);
