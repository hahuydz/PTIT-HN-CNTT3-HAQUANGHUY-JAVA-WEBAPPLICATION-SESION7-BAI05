package com.example.bai05.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

public class WebAppInitializer implements WebApplicationInitializer {

    @Override
    public void onStartup(jakarta.servlet.ServletContext servletContext) {

        AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
        context.register(WebConfig.class);

        ServletRegistration.Dynamic servlet =
                servletContext.addServlet("dispatcher", new DispatcherServlet(context));

        servlet.setLoadOnStartup(1);
        servlet.addMapping("/");

        // ✅ CONFIG FILE SIZE
        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                null,
                10 * 1024 * 1024,  // maxFileSize = 10MB
                15 * 1024 * 1024,  // maxRequestSize = 15MB
                0
        );

        servlet.setMultipartConfig(multipartConfig);
    }
}