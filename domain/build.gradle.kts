import org.springframework.boot.gradle.tasks.bundling.BootJar

tasks.getByName<Jar>("jar").enabled = true

tasks.getByName<BootJar>("bootJar").enabled = false
