import org.springframework.boot.gradle.tasks.bundling.BootJar

tasks.getByName<Jar>("jar").enabled = true

tasks.getByName<BootJar>("bootJar").enabled = false

dependencies {
  implementation(project(":domain"))

  // event streaming (kafka)
  implementation(libs.spring.boot.starter.kafka)

  implementation("org.springframework.boot:spring-boot-starter-restclient")
}
