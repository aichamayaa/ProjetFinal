package com.clinique.config;

import com.clinique.dto.response.ApiResponse;
import com.clinique.i18n.MessageTranslator;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Traduit en anglais le message (et les erreurs de validation) de chaque ApiResponse
 * lorsque le client envoie l'en-tête Accept-Language: en. Sans cet en-tête, la réponse
 * reste en français (langue par défaut).
 */
// Limité aux contrôleurs et au gestionnaire d'erreurs : ne touche pas à la documentation Swagger.
@RestControllerAdvice(basePackages = {"com.clinique.controller", "com.clinique.exception"})
public class LocalizedResponseAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        if (!(body instanceof ApiResponse)) {
            return body;
        }

        String acceptLanguage = request.getHeaders().getFirst(HttpHeaders.ACCEPT_LANGUAGE);
        if (!MessageTranslator.isEnglish(acceptLanguage)) {
            return body;
        }

        ApiResponse<Object> apiResponse = (ApiResponse<Object>) body;
        apiResponse.setMessage(MessageTranslator.translate(apiResponse.getMessage()));

        // Erreurs de validation : Map<champ, message>
        if (apiResponse.getData() instanceof Map<?, ?> data) {
            Map<Object, Object> translated = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : data.entrySet()) {
                Object value = entry.getValue();
                translated.put(entry.getKey(),
                        value instanceof String text ? MessageTranslator.translate(text) : value);
            }
            apiResponse.setData(translated);
        }

        return apiResponse;
    }
}
