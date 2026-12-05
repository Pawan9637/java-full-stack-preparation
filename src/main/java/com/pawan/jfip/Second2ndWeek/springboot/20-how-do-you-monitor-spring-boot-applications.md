---------------------------------------------------------------------------------------------
20) How do you monitor Spring Boot applications ?
---------------------------------------------------------------------------------------------

-> Monitoring a Spring Boot application in real-time/production involves multiple tools and techniques:

1) Spring Boot Actuator

		-> Provides health, metrics, info endpoints out of the box

2) Micrometer

		-> Spring Boot uses Micrometer internally as a metrics collection facade
		-> Micrometer can export metrics to external monitoring tools

3) Prometheus + Grafana

		-> Prometheus scrapes metrics exposed by Actuator (/actuator/prometheus endpoint)
		-> Grafana is used to visualize those metrics in dashboards (graphs, alerts)

4) ELK Stack (Elasticsearch, Logstash, Kibana)

		-> Used for centralized Log Monitoring and analysis

5) Distributed Tracing (in Microservices)

		-> Tools like Zipkin / Sleuth / Spring Cloud Sleuth used to trace a request across multiple microservices

6) Application Performance Monitoring (APM) Tools

		-> Tools like New Relic, AppDynamics, Dynatrace for end-to-end performance monitoring

7) Health Checks for Kubernetes/Cloud deployments

		-> /actuator/health/liveness and /actuator/health/readiness probes used by Kubernetes to check if pod is alive/ready

Note: In real-time projects, a typical monitoring setup = Spring Boot Actuator (expose metrics) + Prometheus (collect/scrape metrics) + Grafana (visualize) + ELK (centralized logging) + Sleuth/Zipkin (tracing in microservices)

Interview Answer (Short):
"We monitor Spring Boot applications using Spring Boot Actuator to expose health and metrics endpoints, combined with Prometheus for scraping those metrics and Grafana for visualizing them in dashboards. For centralized logging we use the ELK stack, and in microservices architecture, we use distributed tracing tools like Sleuth and Zipkin to trace requests across services."
