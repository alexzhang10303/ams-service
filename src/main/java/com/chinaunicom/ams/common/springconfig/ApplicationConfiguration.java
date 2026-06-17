package com.chinaunicom.ams.common.springconfig;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.chinaunicom.ams.common.component.json.JacksonMapperEnhance;
import com.chinaunicom.ams.common.interceptor.JwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.client.reactive.ReactorResourceFactory;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.util.ResourceUtils;
import org.springframework.validation.beanvalidation.MethodValidationPostProcessor;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.*;
import tk.mybatis.spring.annotation.MapperScan;
import tk.mybatis.spring.mapper.MapperScannerConfigurer;

import java.net.*;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;

/**
 * Spring的核心配置文件, 实现WebMvcConfigurer
 * 在该类中重写WebMvcConfigurer中方法后会覆盖掉SpringBoot的自动配置
 */
@Configuration
@EnableWebMvc
@EnableAsync
@EnableTransactionManagement
@EnableScheduling
@EnableAspectJAutoProxy
@EnableCaching
@MapperScan(basePackages = "com.chinaunicom.ams.mapper")
public class ApplicationConfiguration implements WebMvcConfigurer {

    @Autowired
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;

    /**
     * 注入自定义的MessageConverter
     *
     * @return
     */
    @Bean
    protected MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
        MappingJackson2HttpMessageConverter jackson2HttpMessageConverter = new MappingJackson2HttpMessageConverter();
        jackson2HttpMessageConverter.setPrettyPrint(true);
        JacksonMapperEnhance objectMapper = objectMapper();
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        jackson2HttpMessageConverter.setObjectMapper(objectMapper);
        return jackson2HttpMessageConverter;
    }

    /**
     * 自定义的图片Convert
     *
     * @return
     */
    @Bean
    public ByteArrayHttpMessageConverter byteArrayHttpMessageConverter() {
        ByteArrayHttpMessageConverter byteArrayHttpMessageConverter = new ByteArrayHttpMessageConverter();
//        List<org.springframework.http.MediaType> mediaTypes = new LinkedList<MediaType>();
//        mediaTypes.add(org.springframework.http.MediaType.IMAGE_JPEG);
//        mediaTypes.add(org.springframework.http.MediaType.IMAGE_PNG);
//        mediaTypes.add(org.springframework.http.MediaType.IMAGE_GIF);
//        byteArrayHttpMessageConverter.setSupportedMediaTypes(mediaTypes);
        return byteArrayHttpMessageConverter;
    }

    @Bean
    public JacksonMapperEnhance objectMapper() {
        return new JacksonMapperEnhance();
    }

    /**
     * jwt支持
     *
     * @return
     */
    @Bean
    public JwtInterceptor jwtInterceptor() {
        return new JwtInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor()).addPathPatterns("/API/**");
    }


    /**
     * 添加跨域支持
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("*");
        config.setAllowCredentials(true);
        config.addAllowedMethod("*");
        config.addAllowedHeader("*");
        config.setMaxAge(3600L);
        UrlBasedCorsConfigurationSource configSource = new UrlBasedCorsConfigurationSource();
        configSource.registerCorsConfiguration("/**", config);
        return new CorsFilter(configSource);
    }

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(mappingJackson2HttpMessageConverter());
        converters.add(byteArrayHttpMessageConverter());
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
    }

    /**
     * 添加视图映射
     *
     * @param registry
     */
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
    }

    /**
     * 添加静态文件支持
     *
     * @param registry
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 解决 swagger-ui.html 404报错
        registry.addResourceHandler("/swagger-ui.html").addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
        registry.addResourceHandler("/dist/**").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/static/");
        registry.addResourceHandler("/static/**").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/static/");
        registry.addResourceHandler("/templates/**").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/templates/");
        registry.addResourceHandler("/health/**").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/health/");
        registry.addResourceHandler("/**/*.xlsx").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/templates/");
        registry.addResourceHandler("/Privacy.pdf").addResourceLocations(ResourceUtils.CLASSPATH_URL_PREFIX + "/templates/");
    }

    /**
     * 增加异步任务支持
     *
     * @param configurer
     */
    @Override
    public void configureAsyncSupport(AsyncSupportConfigurer configurer) {
        configurer.setTaskExecutor(threadPoolTaskExecutor);
    }

    /**
     * POST方法增加参数验证
     *
     * @return
     */
    @Bean
    public MethodValidationPostProcessor methodValidationPostProcessor() {
        return new MethodValidationPostProcessor();
    }


    /**
     * 定制化ReactorhttpClient工厂
     *
     * @return
     */
    @Bean
    public ReactorResourceFactory reactorResourceFactory() {
        ReactorResourceFactory reactorResourceFactory = new ReactorResourceFactory();
        // 默认为true, 可以不写（共享连接池和事件线程）
        reactorResourceFactory.setUseGlobalResources(true);
        return reactorResourceFactory;
    }

    /**
     * 本机的IP地址
     *
     * @return
     */
    @Bean(value = "localInetAddress")
    public InetAddress localInetAddress() throws UnknownHostException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = networkInterfaces.nextElement();
                Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddress = inetAddresses.nextElement();
                    if (inetAddress instanceof Inet4Address) {
                        return inetAddress;
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return Inet4Address.getLocalHost();
    }
}
