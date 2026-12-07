# language: es
Característica: Consultar los documentos de las cuentas para empresas
  Como cliente empresarial de Banistmo
  Quiero abrir el contrato de los productos de cuentas
  Para conocer las condiciones antes de solicitarlos

  Antecedentes:
    Dado que el cliente está en la página de Banistmo Empresas
    Y ingresa al menú "Productos & servicios"
    Y selecciona la opción "Cuentas"

  @reto
  Escenario: Abrir el PDF del Contrato Único de la Cuenta de Ahorro Comercial
    Cuando ingresa a la opción "Cuenta de Ahorro Comercial"
    Y abre el PDF del documento "Contrato Único de Productos y Servicios Bancarios" en la sección "Documentos"
    Entonces el documento abierto es un archivo PDF válido
    Y el documento corresponde al "Contrato único de Productos y Servicios Bancarios"

  @caso-borde
  Escenario: Un producto sin documentos no muestra la sección Documentos
    Cuando ingresa a la opción "Depósito a Plazo Fijo Digital para Empresas"
    Entonces no debe ver la sección "Documentos"
