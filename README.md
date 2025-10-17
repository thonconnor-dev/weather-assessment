# Getting Started

## Author

**Sethon Setha** - Senior Software Engineer
<br/>
email : setha.sethon@gmail.com

## How to run locally

- start redis locally

<code>docker run --name redis -d -p 6379:6379 redis:latest</code>

- start spring boot server

<code>./mvnw spring-boot:run</code>

- go to http://localhost:8080/ or http://localhost:8080/weather/current?zipCode=94519

<img src="landing-page.png">

<img src="search-page.png">

### Reference Documentation

For further reference, please consider the following sections:

- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.4.10/maven-plugin)
- [Create an OCI image](https://docs.spring.io/spring-boot/3.4.10/maven-plugin/build-image.html)
- [Spring Boot DevTools](https://docs.spring.io/spring-boot/3.4.10/reference/using/devtools.html)
- [Spring Web](https://docs.spring.io/spring-boot/3.4.10/reference/web/servlet.html)
- [Thymeleaf](https://docs.spring.io/spring-boot/3.4.10/reference/web/servlet.html#web.servlet.spring-mvc.template-engines)
