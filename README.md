# App Financiera Cute | JBYCode

Aplicación web de gestión financiera personal, desarrollada para facilitar el registro, seguimiento y análisis de ingresos y gastos.

El proyecto busca ofrecer una herramienta intuitiva y visualmente amigable que permita a los usuarios organizar sus finanzas personales, consultar su balance y comprender mejor sus hábitos de consumo.

**Estado:** MVP en desarrollo 🚧

---

## Sobre el proyecto

App Financiera Cute es un proyecto personal Full Stack que surge de la necesidad de contar con una herramienta sencilla para administrar las finanzas personales.

El sistema permite centralizar los movimientos financieros, organizar los gastos mediante categorías, gestionar gastos recurrentes y consultar información consolidada a través de indicadores y estadísticas.

El desarrollo contempla una arquitectura modular, separación de responsabilidades y autenticación de usuarios para garantizar que cada persona acceda exclusivamente a su propia información.

## Funcionalidades del MVP

- **Autenticación:** registro, inicio de sesión y gestión de identidad.
- **Dashboard:** consulta del balance general, ingresos, gastos e indicadores financieros.
- **Ingresos:** registro, modificación, consulta y anulación de ingresos.
- **Gastos:** registro, modificación, consulta y anulación de gastos.
- **Categorías:** organización y administración de categorías de ingresos y gastos.
- **Gastos recurrentes:** configuración y seguimiento de gastos periódicos y sus vencimientos.
- **Estadísticas:** visualización de la evolución y distribución de los movimientos financieros.
- **Mi cuenta:** consulta y administración de los datos de usuario.

## Análisis y diseño

#### BPMN

<p align="center">
  <img src="./img/bpmn_consultar_balance.drawio.png" height="200px" alt="bpmn_consultar_balance.drawio">
  <img src="./img/bpmn_consultar_estadisticas.drawio.png" height="200px" alt="bpmn_consultar_estadisticas.drawio">
  <img src="./img/bpmn_gestionar_gastos.drawio.png" height="200px" alt="bpmn_gestionar_gastos.drawio">
  <img src="./img/bpmn_gestionar_gastos_recurrentes_configuracion.drawio.png" height="200px" alt="bpmn_gestionar_gastos_recurrentes_configuracion.drawio">
</p>

#### CU

<p align="center">
  <img src="./img/CU.drawio.png" width="300px" alt="CU">
</p>

#### Modelo de Dominio

<p align="center">
  <img src="./img/Grafico_Modelo_de_dominio.drawio.png" width="300px" alt="Grafico_Modelo_de_dominio.drawio">
</p>

## Arquitectura y tecnologías

| Área | Tecnologías |
|---|---|
| **Frontend** | React · TypeScript |
| **Backend** | Java · Spring Boot · Spring Security · JWT · Spring Data JPA · Hibernate · API REST |
| **Base de datos** | PostgreSQL |
| **Herramientas** | Git · GitHub · Postman · Figma · Eclipse · Visual Studio Code |

## Wireframes

<p align="center">
  <img src="./img/wireframe-app-finanzas-web.png" width="600px" alt="wireframe-app-finanzas-web">
</p>

## Estado y próximas etapas

El proyecto se encuentra en desarrollo, con foco en la construcción del MVP y la integración entre frontend, backend y base de datos.

Las próximas etapas contemplan completar las funcionalidades previstas, realizar pruebas de integración y validar el funcionamiento general de la aplicación.

---

**Desarrollado por JBYCode | Jessica Belen Bay**
