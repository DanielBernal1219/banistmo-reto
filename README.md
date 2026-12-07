# Reto de automatización Banistmo: Contrato de la Cuenta de Ahorro Comercial

Automatización web con **Java 21 + Gradle + Serenity BDD + Cucumber + patrón Screenplay**.

Recorre https://www.banistmo.com/empresas y:

1. Ingresa a "Productos & servicios".
2. Selecciona "Cuentas".
3. Ingresa a "Cuenta de Ahorro Comercial".
4. En la pestaña "Documentos", hace clic en el PDF "Contrato Único de Productos y Servicios Bancarios".
5. Valida que el documento abierto sea el correcto.

| Escenario | Etiqueta |
|---|---|
| Abrir el PDF del Contrato Único de la Cuenta de Ahorro Comercial (lo que pide el reto) | `@reto` |
| Un producto sin documentos ("Depósito a Plazo Fijo Digital para Empresas") no muestra la sección Documentos | `@caso-borde` |

Productos, secciones y documentos llegan como parámetros desde el `.feature`: cubrir otro producto no requiere cambiar código.

## Cómo se valida el PDF

El enlace abre el PDF en una pestaña nueva. El actor cambia a esa pestaña, toma su URL y descarga el archivo con su habilidad **CallAnApi** (Serenity REST). Luego lo lee con **Apache PDFBox**:

| Validación | Qué demuestra |
|---|---|
| La URL termina en `.pdf` | Se abrió un archivo PDF y no una página de error |
| La descarga responde `200` | El documento existe en el servidor |
| `Content-Type: application/pdf` | El servidor lo entrega como PDF |
| El archivo empieza con `%PDF-` | Es un PDF real, no un HTML renombrado |
| Tiene al menos 1 página | El archivo no está vacío ni dañado |
| La página 1 contiene "Contrato único de Productos y Servicios Bancarios" | Es el documento pedido y no otro |

La petición queda en el informe de Serenity y una copia del PDF en `build/evidence/`.

## Requisitos

- JDK 21.
- Google Chrome. El driver lo descarga Selenium Manager.
- Gradle no es necesario: el proyecto incluye el wrapper.

## Ejecución

| Acción | Comando (en Mac/Linux usar `./gradlew`) |
|---|---|
| Todo | `gradlew.bat clean test` |
| Solo el caso del reto | `gradlew.bat clean test "-Dcucumber.filter.tags=@reto"` |
| Solo el caso borde | `gradlew.bat clean test "-Dcucumber.filter.tags=@caso-borde"` |
| Sin ventana del navegador | agregar `-Dheadless.mode=true` |
| Solo pruebas unitarias del lector de PDF | `gradlew.bat test --tests "*PdfReaderTest"` |

Informe: `target/site/serenity/index.html`.

## Configuración

En `src/test/resources/serenity.conf`. Cualquier valor se puede sobrescribir con `-D` en la línea de comandos, por ejemplo `-Dtimeouts.element.seconds=40`.

| Propiedad | Uso |
|---|---|
| `webdriver.base.url` | Página inicial del sitio |
| `documents.base.url` | Servidor desde donde se descargan los PDF |
| `timeouts.element.seconds` | Espera máxima para que un elemento sea visible o clicable |
| `timeouts.new.tab.seconds` | Espera máxima para que abra la pestaña del PDF |
| `timeouts.privacy.notice.seconds` | Espera máxima para el aviso de privacidad |

No hay pausas fijas: todas las esperas terminan apenas se cumple la condición.

## Estructura

El escenario Gherkin está en español (lenguaje de negocio) y el código en inglés.

```
src/test/
├── java/co/com/banistmo/
│   ├── runners/          AccountDocumentsRunner
│   ├── hooks/            Hooks
│   ├── stepdefinitions/  AccountDocumentsStepDefinitions
│   ├── tasks/            OpenTheSite, SelectFromMenu, EnterProduct, OpenPdfDocument, DownloadOpenedPdf
│   ├── interactions/     SwitchToNewTab, CenterOnScreen, ClosePrivacyNotice
│   ├── questions/        ThePdfDocument, TheProductPage
│   ├── userinterfaces/   HomePage, AccountsPage, ProductPage
│   ├── models/           PdfContent, PdfDocument
│   ├── exceptions/       PdfDocumentException
│   └── utils/            PdfReader, EvidenceStorage, ProjectConfiguration, Timeouts, ActorMemoryKeys
│                         PdfReaderTest (prueba unitaria)
└── resources/
    ├── features/documentos_cuentas_empresas.feature
    ├── serenity.conf
    └── junit-platform.properties
```
