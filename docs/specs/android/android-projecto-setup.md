# Preparación del módulo Android

## Objetivo

Preparar una base Android que cualquier miembro del equipo pueda abrir,
compilar y ejecutar desde el repositorio.

## Alcance

El módulo está en `android/` y parte de una Empty Activity con Kotlin y
Jetpack Compose. El namespace y el ID de aplicación son
`com.plataforma.incidencias`. El SDK mínimo es API 24 y se usa API 37 para
compilar y como objetivo.

## Comportamiento esperado

Al abrir `android/` en Android Studio, Gradle sincroniza el módulo. El
Wrapper permite generar un APK debug y la configuración `app` instala y
abre la aplicación en un dispositivo compatible.

## Plan de trabajo

1. Crear la Empty Activity y configurar el módulo.
2. Fijar las versiones de Gradle, AGP y Compose. La configuración inicial
   usó Gradle 9.6.0, AGP 9.4.1 y Compose BOM 2026.02.01.
3. Incluir el Wrapper en Git con permiso de ejecución y controlar los
   finales de línea en `android/.gitattributes`.
4. Documentar la puesta en marcha en el [README de Android](../../../android/README.md).

## Comprobaciones

La base compiló, se instaló en un Medium Phone API 37 y mostró
«Hello Android!». Las pruebas unitarias y Lint terminaron correctamente.
La base se integró en `develop` mediante la
[PR #2](https://github.com/paupecab/PlataformaIncidencias/pull/2).
