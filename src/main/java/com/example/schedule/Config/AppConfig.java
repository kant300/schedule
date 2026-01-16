package com.example.schedule.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    //ModelMapper는 자동 생성이 안된다.
    //ModelMapper 자동생성이 가능하게 생성자를 등록
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
