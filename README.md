# Pitazo-gestion

Sistema de gestión de torneos de fútbol desarrollado en **Java** con interfaz gráfica **Swing** (NetBeans).
Permite registrar equipos, jugadores y estadios, programar partidos, registrar resultados y estadísticas de jugadores, y consultar la tabla de posiciones de cada campeonato.

> Proyecto de aula · Programación II (SS300) · Universidad Popular del Cesar · Tercer semestre.

---

## Problema que resuelve

Una organización deportiva necesita administrar de forma centralizada la información de sus campeonatos de fútbol: equipos, jugadores, estadios y partidos. Llevar estos datos de forma manual o dispersa genera duplicados, errores en los resultados y dificultad para dar seguimiento a cada torneo.

Pitazo centraliza esa información en una aplicación de escritorio sencilla, sin bases de datos ni librerías externas.

## Funcionalidades

| Módulo | Qué permite | Requerimientos |
|---|---|---|
| **Equipos** | Registrar, consultar, modificar y eliminar equipos; ver la plantilla de jugadores | RF01 – RF05 |
| **Jugadores** | Registrar, consultar, modificar y eliminar jugadores, asignados a un equipo | RF06 – RF09 |
| **Estadios** | Registrar, consultar, modificar y eliminar estadios | RF10 – RF13 |
| **Campeonatos** | Crear campeonatos, inscribir y retirar equipos | RF14 – RF20 |
| **Partidos** | Programar, consultar, modificar y eliminar partidos con validaciones | RF21 – RF25 |
| **Resultados y estadísticas** | Registrar marcadores, estadísticas por jugador y tabla de posiciones | RF26 – RF33 |

Reglas destacadas:

- No se permiten identificadores repetidos ni campos obligatorios vacíos.
- Un equipo o estadio con partidos asociados no puede eliminarse.
- Un partido no puede programarse si el equipo local y el visitante son el mismo, si alguno no está inscrito en el campeonato, o si el estadio o los equipos ya tienen partido ese día.
- Los partidos finalizados no se pueden eliminar, para conservar el historial.
- La tabla de posiciones usa 3 puntos por victoria, 1 por empate y 0 por derrota.

### Requisitos

- JDK compatible con el proyecto (`JDK 27`)
- Apache NetBeans

### Pasos

1. Clona el repositorio:
   ```bash
   git clone https://github.com/<usuario>/pitazo.git
   ```
2. Abre NetBeans y selecciona **File → Open Project**, eligiendo la carpeta clonada.
3. Haz clic derecho sobre el proyecto y elige **Clean and Build**.
4. Ejecuta la clase principal con **Run Project** (`F6`).

---
Programación II (SS300) · Universidad Popular del Cesar

Proyecto académico con fines educativos.
