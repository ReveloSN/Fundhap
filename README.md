# FundaSoft AI Backend

Backend REST API en Java 17, Spring Boot y MongoDB.

## Ejecutar en Windows

Desde la raiz del proyecto:

```powershell
.\mvnw.cmd package
java -jar target\fundasoft-ai-0.0.1-SNAPSHOT.jar
```

No ejecutes `FundaSoftAiApplication.java` con `javac` directamente, porque Spring Boot necesita cargar las dependencias declaradas en `pom.xml`.

Tambien puedes usar:

```powershell
.\run-backend.cmd
```

Nota: en esta ruta del proyecto hay carpetas con `ñ`. En algunos entornos de Windows, `spring-boot:run` puede armar mal el classpath con esos caracteres. El jar empaquetado evita ese problema.

## Compilar y probar

```powershell
.\mvnw.cmd package
```

MongoDB debe estar disponible en:

```text
mongodb://localhost:27017/fundasoft_ai
```
