package com.chinaunicom.ams.common.component;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.http.client.reactive.ReactorResourceFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import javax.annotation.PostConstruct;
import java.time.Duration;
import java.util.Map;
import java.util.function.Function;

/**
 * HTTP请求工具类
 * 封装SpringWebFlux Webclient
 */
@Component
public class HttpWebClient {

    /**
     * 引入默认ReactorResourceFactory, 表示Reactor对应事件线程与线程池共享
     */
    @Autowired
    private ReactorResourceFactory reactorResourceFactory;
    @Autowired
    private WebClient.Builder webClientBuilder;

    /**
     * 通用的WebClient, 连接超时60s、读取超时60s、写入超时60s
     *
     * @return
     */
    private WebClient commonWebClient;

    @PostConstruct
    public void initCommonWebClient() {
        Function<HttpClient, HttpClient> mapper = client -> {
            HttpClient httpClient = HttpClient.create()
                    .tcpConfiguration(tcpClient ->
                            // 连接超时为60秒
                            tcpClient.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 1 * 60 * 1000)
                                    .doOnConnected(conn -> conn
                                            // 读取超时为60秒
                                            .addHandlerLast(new ReadTimeoutHandler(60))
                                            // 写入超时为60秒
                                            .addHandlerLast(new WriteTimeoutHandler(60))));
            return httpClient;
        };
        commonWebClient = webClientBuilder.clientConnector(new ReactorClientHttpConnector(reactorResourceFactory, mapper)).build();
    }

    /**
     * 发送Post json请求
     *
     * @param requestUrl
     * @param requestParam
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postJson(String requestUrl, Object requestParam, Class<T> returnClazz) {
        return postJson(requestUrl, requestParam, returnClazz, 0L);
    }

    /**
     * 发送Post json请求
     *
     * @param requestUrl
     * @param requestParam
     * @param returnClazz
     * @param <T>
     * @param timeOut      超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postJson(String requestUrl, Object requestParam, Class<T> returnClazz, long timeOut) {
        return postJson(requestBodySpec(requestUrl, HttpMethod.POST), requestParam, returnClazz, timeOut);
    }

    /**
     * 发送Post Json请求, 请求参数为json字符串
     *
     * @param requestUrl
     * @param jsonStr
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postRawJson(String requestUrl, String jsonStr, Class<T> returnClazz) {
        return postRawJson(requestUrl, jsonStr, returnClazz, 0L);
    }

    /**
     * 发送Post Json请求, 请求参数为json字符串
     *
     * @param requestUrl
     * @param jsonStr
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postRawJson(String requestUrl, String jsonStr, Class<T> returnClazz, long timeOut) {
        return postRawJson(requestBodySpec(requestUrl, HttpMethod.POST), jsonStr, returnClazz, timeOut);
    }

    /**
     * 发送Post form请求
     *
     * @param requestUrl
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postForm(String requestUrl, MultiValueMap<String, String> formParams, Class<T> returnClazz) {
        return postForm(requestUrl, formParams, returnClazz, 0L);
    }

    /**
     * 发送Post form请求
     *
     * @param requestUrl
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postForm(String requestUrl, MultiValueMap<String, String> formParams, Class<T> returnClazz, long timeOut) {
        return postForm(requestBodySpec(requestUrl, HttpMethod.POST), formParams, returnClazz, timeOut);
    }

    /**
     * 发送POST请求, 带头信息
     *
     * @param requestParam
     * @param url
     * @param header
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postJson(Object requestParam, String url, Map<String, String> header, Class<T> returnClazz) {
        return postJson(requestParam, url, header, returnClazz, 0L);
    }

    /**
     * 发送POST请求, 带头信息
     *
     * @param requestParam
     * @param url
     * @param header
     * @param returnClazz
     * @param <T>
     * @param timeOut      超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postJson(Object requestParam, String url, Map<String, String> header, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.POST);
        addHeader(header, requestBodySpec);
        return postJson(requestBodySpec, requestParam, returnClazz, timeOut);
    }

    /**
     * 发送Post Json请求, 请求参数为json字符串
     *
     * @param requestUrl
     * @param header
     * @param jsonStr
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postRawJson(String requestUrl, Map<String, String> header, String jsonStr, Class<T> returnClazz) {
        return postRawJson(requestUrl, header, jsonStr, returnClazz, 0L);
    }

    /**
     * 发送Post Json请求, 请求参数为json字符串
     *
     * @param requestUrl
     * @param header
     * @param jsonStr
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postRawJson(String requestUrl, Map<String, String> header, String jsonStr, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(requestUrl, HttpMethod.POST);
        addHeader(header, requestBodySpec);
        return postRawJson(requestBodySpec, jsonStr, returnClazz, timeOut);
    }

    /**
     * 发送POST请求, 带头信息
     *
     * @param formParams
     * @param url
     * @param header
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postForm(MultiValueMap<String, String> formParams, String url, Map<String, String> header, Class<T> returnClazz) {
        return postForm(formParams, url, header, returnClazz, 0L);
    }

    /**
     * 发送POST请求, 带头信息
     *
     * @param formParams
     * @param url
     * @param header
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postForm(MultiValueMap<String, String> formParams, String url, Map<String, String> header, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.POST);
        addHeader(header, requestBodySpec);
        return postForm(requestBodySpec, formParams, returnClazz, timeOut);
    }

    /**
     * 发送Post JSON请求
     *
     * @param requestBodySpec
     * @param paramter
     * @param returnClazz
     * @param <T>
     * @param timeOut         超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    private <T> T postJson(WebClient.RequestBodySpec requestBodySpec, Object paramter, Class<T> returnClazz, long timeOut) {
        Mono<T> bodyToMono = requestBodySpec
                .contentType(MediaType.APPLICATION_JSON_UTF8)
                .body(Mono.just(paramter), Object.class)
                .retrieve()
                .bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }

    /**
     * 发送Post raw JSON请求
     *
     * @param requestBodySpec
     * @param jsonStr
     * @param returnClazz
     * @param <T>
     * @param timeOut         超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    private <T> T postRawJson(WebClient.RequestBodySpec requestBodySpec, String jsonStr, Class<T> returnClazz, long timeOut) {
        Mono<T> bodyToMono = requestBodySpec
                .contentType(MediaType.APPLICATION_JSON_UTF8)
                .body(BodyInserters.fromObject(jsonStr))
                .retrieve()
                .bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }


    /**
     * 发送Post 字符串请求, 请求参数为字符串
     *
     * @param requestUrl
     * @param header
     * @param rowString
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postRawString(String requestUrl, Map<String, String> header, String rowString, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(requestUrl, HttpMethod.POST);
        addHeader(header, requestBodySpec);
        return postRawString(requestBodySpec, rowString, returnClazz, timeOut);
    }


    /**
     * 发送Post raw JSON请求
     *
     * @param requestBodySpec
     * @param rowString
     * @param returnClazz
     * @param <T>
     * @param timeOut         超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    private <T> T postRawString(WebClient.RequestBodySpec requestBodySpec, String rowString, Class<T> returnClazz, long timeOut) {
        Mono<T> bodyToMono = requestBodySpec
                .body(BodyInserters.fromObject(rowString))
                .retrieve()
                .bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }

    /**
     * 发送Post Form请求
     *
     * @param requestBodySpec
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @param timeOut         超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    private <T> T postForm(WebClient.RequestBodySpec requestBodySpec, MultiValueMap<String, String> formParams, Class<T> returnClazz, long timeOut) {
        Mono<T> bodyToMono = requestBodySpec
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(formParams))
                .retrieve()
                .bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }

    /**
     * 发送Post 上传文件请求
     *
     * @param requestUrl
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @return
     */
    public <T> T postMultipartForm(String requestUrl, MultiValueMap<String, String> formParams, Class<T> returnClazz) {
        return postMultipartForm(requestUrl, formParams, returnClazz, 0L);
    }

    /**
     * 发送Post 上传文件请求
     *
     * @param requestUrl
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postMultipartForm(String requestUrl, MultiValueMap<String, String> formParams, Class<T> returnClazz, long timeOut) {
        return postMultipartForm(requestBodySpec(requestUrl, HttpMethod.POST), formParams, returnClazz, timeOut);
    }

    /**
     * 发送POST请求, 上传文件请求
     *
     * @param formParams
     * @param url
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postMultipartForm(MultiValueMap<String, String> formParams, String url, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.POST);
        return postMultipartForm(requestBodySpec, formParams, returnClazz, timeOut);
    }

    /**
     * 发送POST请求, 上传文件请求
     *
     * @param formParams
     * @param url
     * @param header
     * @param returnClazz
     * @param <T>
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T postMultipartForm(MultiValueMap<String, String> formParams, String url, Map<String, String> header, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.POST);
        addHeader(header, requestBodySpec);
        return postMultipartForm(requestBodySpec, formParams, returnClazz, timeOut);
    }

    /**
     * 发送Post 上传文件请求
     *
     * @param requestBodySpec
     * @param formParams
     * @param returnClazz
     * @param <T>
     * @param timeOut         超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    private <T> T postMultipartForm(WebClient.RequestBodySpec requestBodySpec, MultiValueMap<String, String> formParams, Class<T> returnClazz, long timeOut) {
        Mono<T> bodyToMono = requestBodySpec
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(formParams))
                .retrieve()
                .bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }

    /**
     * @param url         请求路径
     * @param returnClazz 返回结果类型
     * @return
     */
    public <T> T get(String url, Class<T> returnClazz) {
        return get(url, returnClazz, 0L);
    }

    /**
     * @param url         请求路径
     * @param returnClazz 返回结果类型
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T get(String url, Class<T> returnClazz, long timeOut) {
        return get(url, null, returnClazz, timeOut);
    }

    /**
     * @param url         请求路径
     * @param header      请求头
     * @param returnClazz 返回结果类型
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public <T> T get(String url, Map<String, String> header, Class<T> returnClazz, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.GET);
        addHeader(header, requestBodySpec);
        Mono<T> bodyToMono = requestBodySpec.retrieve().bodyToMono(returnClazz);
        if (timeOut > 0) {
            return bodyToMono.block(Duration.ofSeconds(timeOut));
        } else {
            return bodyToMono.block();
        }
    }

    /**
     * @param url         请求路径
     * @return
     */
    public ResponseEntity<byte[]> downFile(String url) {
        return downFile(url, 0L);
    }

    /**
     * @param url         请求路径
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public ResponseEntity<byte[]> downFile(String url, long timeOut) {
        return downFile(url, null, timeOut);
    }

    /**
     * @param url         请求路径
     * @param header      请求头
     * @param timeOut     超时时间：如果不设置默认为commonWebClient的超时时间
     * @return
     */
    public ResponseEntity<byte[]> downFile(String url, Map<String, String> header, long timeOut) {
        WebClient.RequestBodySpec requestBodySpec = requestBodySpec(url, HttpMethod.GET);
        addHeader(header, requestBodySpec);
        Mono<ClientResponse> exchange = requestBodySpec.exchange();
        if (timeOut > 0) {
            return exchange.block(Duration.ofSeconds(timeOut)).toEntity(byte[].class).block();
        } else {
            return exchange.block().toEntity(byte[].class).block();
        }
    }

    /**
     * 添加Header参数
     *
     * @param header
     * @param requestBodySpec
     */
    private void addHeader(Map<String, String> header, WebClient.RequestBodySpec requestBodySpec) {
        if (!CollectionUtils.isEmpty(header)) {
            header.forEach((name, value) -> requestBodySpec.header(name, value));
        }
    }

    /**
     * 组装RequestBodySpec
     *
     * @param url
     * @param method
     * @return
     */
    private WebClient.RequestBodySpec requestBodySpec(String url, HttpMethod method) {
        return commonWebClient.method(method).uri(url);
    }
}
