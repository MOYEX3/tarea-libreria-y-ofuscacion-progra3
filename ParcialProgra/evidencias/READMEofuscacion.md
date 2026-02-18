# 📦 Proceso de Ofuscación - Proyecto stackHandler

## 📌 Descripción General

En este proyecto se implementó un proceso de **ofuscación del código**
utilizando **Maven** y el plugin **ProGuard**, con el objetivo de
proteger el archivo `.jar` final antes de su distribución.

La ofuscación permite modificar el **bytecode compilado** para que sea
difícil de entender si alguien intenta descompilarlo, sin alterar el
funcionamiento del programa.

------------------------------------------------------------------------

# 🏗️ 1. Flujo Normal de Construcción del Proyecto

## 🔹 Compilación

Se utiliza el plugin:

maven-compiler-plugin

Este convierte los archivos `.java` en archivos `.class`.

------------------------------------------------------------------------

## 🔹 Empaquetado

Se utiliza el plugin:

maven-shade-plugin

Este plugin:

-   Genera un **JAR ejecutable**
-   Incluye todas las dependencias dentro del JAR
-   Define la clase principal en el `MANIFEST.MF`

Resultado:

stackHandler-0.0.1-SNAPSHOT.jar

------------------------------------------------------------------------

# 🛡️ 2. Implementación de la Ofuscación

La ofuscación se configuró dentro de un **Profile de Maven** llamado:

`<id>`{=html}obfuscate`</id>`{=html}

Se activa con:

mvn clean package -P obfuscate

------------------------------------------------------------------------

# 🎯 3. ¿Por Qué Se Usó un Profile?

-   Permite compilaciones normales durante el desarrollo.
-   Activa la ofuscación solo para distribución.
-   Evita aumentar el tiempo de compilación innecesariamente.
-   Mantiene control total sobre cuándo generar la versión protegida.

------------------------------------------------------------------------

# ⚙️ 4. Plugin Utilizado

proguard-maven-plugin\
Dependencia: proguard-base 7.3.2

ProGuard trabaja sobre el **bytecode (.class)**, no sobre el código
fuente `.java`.

------------------------------------------------------------------------

# 🔄 5. Flujo Completo con Ofuscación

Cuando se ejecuta:

mvn clean package -P obfuscate

1.  clean → elimina compilaciones anteriores.
2.  compile → genera `.class`.
3.  shade → crea el JAR ejecutable.
4.  proguard → renombra clases y métodos y genera el JAR ofuscado.

Resultado final:

stackHandler-0.0.1-SNAPSHOT-ofuscado.jar

------------------------------------------------------------------------

# 📂 6. Configuración Clave

Entrada y salida:

`<injar>`{=html}${project.build.finalName}.jar</injar> <outjar>${project.build.finalName}-ofuscado.jar`</outjar>`{=html}

Protección de la clase principal:

-keep public class stackHandler.handler.Main { public static void
main(java.lang.String\[\]); }

------------------------------------------------------------------------

# 🧠 7. Opciones Importantes

-   -dontshrink → No elimina código.
-   -dontoptimize → No reestructura la lógica.
-   -dontwarn / -ignorewarnings → Evitan que advertencias detengan la
    compilación.

------------------------------------------------------------------------

# 🔐 8. Tipo de Ofuscación Aplicada

-   Renombramiento de clases
-   Renombramiento de métodos
-   Renombramiento de variables internas

No se aplicó optimización agresiva ni eliminación de código.

------------------------------------------------------------------------

# ✅ 9. Conclusión

Se implementó un proceso de ofuscación utilizando ProGuard dentro de un
profile de Maven, permitiendo generar versiones protegidas del JAR sin
afectar el flujo de desarrollo.

El programa mantiene su funcionamiento original, pero su estructura
interna se vuelve difícil de analizar mediante descompilación.

------------------------------------------------------------------------

👨‍💻 Autor: Proyecto académico sobre estructuras de datos y protección de
software.
