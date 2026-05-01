package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes()

				// ✅ Auth
				.route("microservice1",
						r -> r.path("/api/auth/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice1"))

				// ✅ Facturation
				.route("microservice3-factures",
						r -> r.path("/api/factures/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice3"))

				.route("microservice3-actions",
						r -> r.path("/api/actions/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice3"))

				// ✅ Scheduling
				.route("microservice4-schedules",
						r -> r.path("/api/schedules/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice4"))

				.route("microservice4-templates",
						r -> r.path("/api/templates/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice4"))

				.route("microservice4-scheduling-users",
						r -> r.path("/api/scheduling-users/**")
								.filters(f -> f
										.rewritePath("/api/scheduling-users/(?<segment>.*)", "/api/users/${segment}")
										.dedupeResponseHeader(
												"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice4"))

				// ✅ Vital Signs
				.route("vital-signs-service",
						r -> r.path("/vital-signs/**")
								.filters(f -> f
										.stripPrefix(1)
										.dedupeResponseHeader(
												"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://vital-signs-service"))

				// ✅ Transplant
				.route("transplant-service",
						r -> r.path("/transplant/**")
								.filters(f -> f
										.stripPrefix(1)
										.dedupeResponseHeader(
												"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://transplant-service"))

				// ✅ TES ROUTES — Hospitalisation
				.route("hospitalisation-service",
						r -> r.path("/hospitalisation/**", "/episodedesoin/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://HOSPITALISATION-SERVICE"))

				// ✅ TES ROUTES — Medical Media (AVANT microservice2 !)
				.route("medical-media-images",
						r -> r.path("/api/images-medicales/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				.route("medical-media-documents",
						r -> r.path("/api/documents-medicaux/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				.route("medical-media-alertes",
						r -> r.path("/api/alertes/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				.route("medical-media-export",
						r -> r.path("/api/export/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				.route("medical-media-search",
						r -> r.path("/api/search/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				.route("medical-media-intelligence",
						r -> r.path("/api/intelligence/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://MEDICAL-MEDIA-SERVICE"))

				// ⚠️ EN DERNIER — capture tout /api/**
				.route("microservice2",
						r -> r.path("/api/**")
								.filters(f -> f.dedupeResponseHeader(
										"Access-Control-Allow-Origin Access-Control-Allow-Credentials", "RETAIN_FIRST"))
								.uri("lb://microservice2"))

				.build();
	}
}