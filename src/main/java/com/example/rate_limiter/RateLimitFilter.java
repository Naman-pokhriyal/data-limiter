//package com.example.rate_limiter;
//
//import java.nio.charset.StandardCharsets;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.server.reactive.ServerHttpResponse;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//
//import reactor.core.publisher.Mono;
//@Component
//public class RateLimitFilter implements GlobalFilter, Ordered{
//	private static final Logger logger = LoggerFactory.getLogger(RateLimitFilter.class);
//	
//	RateLimiterService rateLimiterService;
//	public RateLimitFilter(RateLimiterService rateLimiterService) {
//		this.rateLimiterService= new RateLimiterService();		
//	}
//
//	@Override
//	public int getOrder() {
//		return -10;
//	}
//
//	@Override
//	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//		return exchange.getPrincipal()
//                .flatMap(principal -> {
//                    String sId = "anonymous";
//                    if(principal instanceof OAuth2AuthenticationToken oAuthToken) {
//                    	OAuth2User oAuth2User = oAuthToken.getPrincipal();
//                    	sId = oAuth2User.getAttribute("sub");
//                    }
//                    
//					if(rateLimiterService.isAllowed(sId)) {
//						logger.info("Request forwarded for user {}.", sId);
//						return chain.filter(exchange);
//					}
//					logger.warn("Gateway blocked request for user {}. Rate limit exceeded.", sId);
//					ServerHttpResponse response = exchange.getResponse();
//					response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
//					response.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
//					
//					String jsonError = "{\n" +
//		                    "  \"status\": 429,\n" +
//		                    "  \"error\": \"Too Many Requests\",\n" +
//		                    "  \"message\": \"You have exceeded your request limit. Please try again in a minute.\"\n" +
//		                    "}";
//					byte[] bytes = jsonError.getBytes(StandardCharsets.UTF_8);
//		            DataBuffer buffer = response.bufferFactory().wrap(bytes);
//
//		            return response.writeWith(Mono.just(buffer));
//                });
//	}
//}
