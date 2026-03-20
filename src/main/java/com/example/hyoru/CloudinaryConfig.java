package com.example.hyoru;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dguycixd2",
                "api_key", "588854373982789",
                "api_secret", "96NFV9-wHDSPGTTtnEXKl4wbwPk"
        ));
    }
}
