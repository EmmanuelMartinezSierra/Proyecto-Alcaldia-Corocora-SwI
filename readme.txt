═══════════════════════════════════════════════════════════════════════════════
1. INSTALACIÓN Y CONFIGURACIÓN
═══════════════════════════════════════════════════════════════════════════════

PASO 1: DESCARGAR EL PROYECTO
------------------------------
  Descomprime el archivo .zip del proyecto en una carpeta de tu preferencia

PASO 2: COMPILAR EL PROYECTO
-----------------------------
Abre la terminal en la carpeta raíz del proyecto y ejecuta:

  mvn clean install

Este comando:
  ✓ Descarga todas las dependencias necesarias
  ✓ Compila el código Java
  ✓ Ejecuta las pruebas
  ✓ Genera el archivo .jar ejecutable

El archivo ejecutable se generará en:
  target/alcaldia-corocora-1.0.0-SNAPSHOT.jar

═══════════════════════════════════════════════════════════════════════════════
2. EJECUCIÓN DE LA APLICACIÓN
═══════════════════════════════════════════════════════════════════════════════

MÉTODO 1: CON MAVEN
-------------------------------------------------
Desde la terminal, en la carpeta raíz del proyecto:

  mvn spring-boot:run

La aplicación estará disponible en: http://localhost:8080

═══════════════════════════════════════════════════════════════════════════════
3. ACCESO A LAS INTERFACES
═══════════════════════════════════════════════════════════════════════════════

CAMUNDA COCKPIT - Monitoreo de Procesos
----------------------------------------
URL: http://localhost:8080/camunda/app/cockpit/default/
Usuario: demo
Contraseña: demo

Funcionalidades:
  ✓ Ver procesos en ejecución
  ✓ Monitorear tareas pendientes
  ✓ Revisar historial de ejecuciones
  ✓ Analizar incidencias

CAMUNDA TASKLIST - Gestión de Tareas
-------------------------------------
URL: http://localhost:8080/camunda/app/tasklist/default/
Usuario: demo
Contraseña: demo

Funcionalidades:
  ✓ Completar tareas asignadas
  ✓ Desarrollar propuestas
  ✓ Asignar dependencias

CAMUNDA ADMIN - Administración
-------------------------------
URL: http://localhost:8080/camunda/app/admin/default/
Usuario: demo
Contraseña: demo

Funcionalidades:
  ✓ Gestionar usuarios
  ✓ Configurar autorizaciones
  ✓ Ver logs del sistema

CONSOLA H2 - Base de Datos
---------------------------
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Usuario: sa
Contraseña: (dejar en blanco)

Funcionalidades:
  ✓ Ver solicitudes PQRS almacenadas
  ✓ Ejecutar consultas SQL
  ✓ Verificar datos

FORMULARIO WEB - Completar Documentos
--------------------------------------
URL: http://localhost:8080/completar-documentos.html?token=XXX&processId=YYY
(Este link se genera automáticamente cuando el sistema solicita documentos)

═══════════════════════════════════════════════════════════════════════════════
4. FUNCIONALIDADES DEL SISTEMA
═══════════════════════════════════════════════════════════════════════════════

El sistema automatiza el proceso de gestión de PQRS con las siguientes etapas:

1. REGISTRO INICIAL
   - Ciudadano presenta su solicitud (Petición, Queja o Reclamo)
   - Sistema registra automáticamente en la base de datos
   - Genera número de radicado único

2. VERIFICACIÓN DE DOCUMENTOS (DMN)
   - Reglas de negocio automáticas validan:
     ✓ Nombres y apellidos
     ✓ Cédula
     ✓ Número de celular
     ✓ Correo electrónico
     ✓ Dirección
     ✓ Tipo de solicitud
     ✓ Detalle de la solicitud

3. SOLICITUD DE DOCUMENTOS FALTANTES
   - Si faltan documentos, sistema envía correo al ciudadano
   - Genera link único con token de seguridad
   - Ciudadano completa documentos desde formulario web

4. RECIBIR DOCUMENTOS RELLENADOS
   - Sistema espera respuesta del ciudadano (máximo 10 días)
   - Si no responde en 10 días, cierra automáticamente
   - Si responde, actualiza datos y vuelve a verificar

5. ASIGNACIÓN A DEPENDENCIA
   - Sistema asigna a la dependencia competente
   - Empleado revisa y desarrolla propuesta

6. NOTIFICACIÓN DE RESPUESTA
   - Sistema notifica al ciudadano sobre la aprobación
   - Muestra propuesta desarrollada por la alcaldía

7. CIERRE DEL PROCESO
   - Sistema notifica cierre del PQRS
   - Muestra motivo del cierre y respuesta final

═══════════════════════════════════════════════════════════════════════════════
5. PRUEBAS DEL SISTEMA
═══════════════════════════════════════════════════════════════════════════════

PRUEBA 1: COMPLETAR DOCUMENTOS FALTANTES
-----------------------------------------
1. Si el sistema solicita documentos, verás en consola un link como:
   http://localhost:8080/completar-documentos.html?token=abc123&processId=xyz789

2. Copia y pega el link en el navegador

3. Completa el formulario con los datos requeridos

4. Haz clic en "Enviar Documentos"

5. Verifica en consola que la tarea se completó exitosamente

PRUEBA 2: VERIFICAR BASE DE DATOS
----------------------------------
1. Abrir: http://localhost:8080/h2-console

2. Conectar con:
   JDBC URL: jdbc:h2:mem:testdb
   User: sa
   Password: (vacío)

3. Ejecutar consulta:
   SELECT * FROM solicitud_pqrs;

4. Verificar que los datos fueron guardados correctamente