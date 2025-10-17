# Lab 2 Web Server -- Project Report

## Description of Changes
### 1. Personalización de la página de error
Se creó el archivo `error.html` en `src/main/resources/templates`. Spring Boot lo usó automáticamente para anular la página de error por defecto. Se añadió una prueba para validar su correcta visualización.

### 2. Añadir el Endpoint '/time'
Se crearon la interfaz `TimeProvider` y el `TimeService` para obtener la hora actual. Se definió el `TimeDTO` para estructurar la respuesta JSON. Se usó una función de extensión (`toDTO()`) para mapear la hora al DTO de manera limpia. Finalmente, el `TimeController` inyectó el servicio y expuso el *endpoint* `/time`.

### 3. Habilitación de HTTP/2 y SSL
Se usó **OpenSSL** para generar el certificado (`.crt`) y la clave (`.key`). Ambos se empaquetaron en un **PKCS#12 keystore** (`localhost.p12`). Se configuró **`application.yml`** para el puerto **8443** (HTTPS). La configuración habilitó **SSL** y **HTTP/2** usando el *keystore*.

## Technical Decisions
### Interfaces e Inyección de Dependencias (ID)
Se decidió usar la interfaz `TimeProvider` y la inyección de dependencias. Esto asegura el **acoplamiento débil** entre el controlador y la lógica de negocio.

### Uso de PKCS#12 para SSL
Se eligió el formato **PKCS#12** (`.p12`) para almacenar la clave y el certificado. Este es el formato estándar para servidores Java/Spring Boot. Se configuró todo a través de **`application.yml`**, el método de configuración preferido de Spring Boot.


## Learning Outcomes
### Seguridad y Configuración Web
Aprendí el proceso de generación de certificados y claves con **OpenSSL**. Se dominó el empaquetado en un **PKCS#12** y la configuración **SSL** en Spring Boot. Se entendió cómo servir aplicaciones web a través de **HTTPS** en un puerto personalizado.


## AI Disclosure
### AI Tools Used
- **ChatGPT 4**
- **Gemini**


### AI-Assisted Work
- La asistencia de IA se centró principalmente en la **documentación** y la **creación deL test de la pagina de error**.
- El porcentaje de asistencia de IA fue de aproximadamente el **5%**

### Original Work
- La implementación de las tres tareas principales (`/time` *endpoint*, SSL/HTTP/2, personalización de errores) se realizó sin asistencia de IA.
- El proceso de aprendizaje se centró en la **generación manual del keystore** con OpenSSL y en la configuración de `application.yml`.

