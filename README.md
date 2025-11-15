[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/O5GFUcjF)
[![Open in Codespaces](https://classroom.github.com/assets/launch-codespace-2972f46106e565e64193e422d61a12cf1da4916b45550586e14ef0a7c637dd04.svg)](https://classroom.github.com/open-in-codespaces?assignment_repo_id=21669626)
# 🚍 Sistema de Tarifas de Transporte Intermunicipal

## Objetivos del Ejercicio

1. **Identificar y modelar datos**: Analizar el problema para identificar los atributos necesarios en la clase `TarifaTransporte`.
2. **Aplicar lógica condicional**: Implementar las reglas de negocio usando estructuras condicionales para calcular tarifas según distancia, tipo de bus y perfil del pasajero.
3. **Generar salidas formateadas**: Crear un método que genere facturas en formato texto con toda la información del viaje.

## Contexto de Negocio

La empresa **Rápido del Norte** necesita automatizar el cálculo del valor de los tiquetes de transporte intermunicipal. El sistema debe calcular tarifas dinámicas basadas en la distancia del viaje, con ajustes según el tipo de bus, el perfil del pasajero y el peso del equipaje.

## Reglas de Negocio

### Clasificación de Rutas
- **Ruta corta**: Menos de 100 km
- **Ruta media**: Entre 100 km y 300 km
- **Ruta larga**: Más de 300 km

### Tarifas y Ajustes

#### Rutas Largas (más de 300 km)
- **Precio base**: $50.000
- **Bus de lujo**: +20% sobre el precio base
- **Bus normal**: Sin ajustes
- **Minivan**: -15% sobre el precio base

#### Rutas Cortas (menos de 100 km)
- **Precio base**: $15.000
- **Estudiante o tercera edad**: -10% sobre el precio base
- **Otros perfiles**: Sin ajustes

#### Rutas Medias (100-300 km)
- **Precio base**: $30.000
- **Equipaje > 20 kg**: +$5.000 sobre el precio base
- **Equipaje ≤ 20 kg**: Sin ajustes

## Objetivo 1: Identificación de Datos

Complete la siguiente tabla identificando los atributos necesarios para la clase `TarifaTransporte`:

| Atributo | Tipo de Dato | Descripción |
|----------|--------------|-------------|
| nombrePasajero | | |
| distancia | | |
| tipoBus | | |
| pesoEquipaje | | |
| tipoCliente | | |
| | | |
| | | |

## Objetivo 2: Situaciones para Resolver

Resuelva las siguientes situaciones en papel antes de implementar:

### Situación 1
- **Datos**: Viaje de 350 km, bus de lujo, pasajero regular, equipaje 15 kg
- **Clasificación esperada**:
- **Precio base esperado**:
- **Ajuste esperado**:
- **Valor final esperado**:

### Situación 2
- **Datos**: Viaje de 80 km, pasajero estudiante, equipaje 10 kg
- **Clasificación esperada**:
- **Precio base esperado**:
- **Ajuste esperado**:
- **Valor final esperado**:

### Situación 3
- **Datos**: Viaje de 200 km, bus normal, pasajero regular, equipaje 25 kg
- **Clasificación esperada**:
- **Precio base esperado**:
- **Ajuste esperado**:
- **Valor final esperado**:

### Situación 4
- **Datos**: Viaje de 450 km, minivan, pasajero regular, equipaje 18 kg
- **Clasificación esperada**:
- **Precio base esperado**:
- **Ajuste esperado**:
- **Valor final esperado**:

### Situación 5
- **Datos**: Viaje de 50 km, bus normal, pasajero tercera edad, equipaje 5 kg
- **Clasificación esperada**:
- **Precio base esperado**:
- **Ajuste esperado**:
- **Valor final esperado**:

## Objetivo 3: Implementación en Java

### ¿Qué debe hacer?

1. **Abrir el archivo `TarifaTransporte.java`** en el paquete `edu.eam.ingesoft.fundamentos.transporte.logica`
2. **Completar los 5 métodos vacíos** implementando la lógica según las reglas de negocio
3. **Verificar su implementación** ejecutando las pruebas unitarias con `mvn test`
4. **Probar la interfaz gráfica** para validar que funciona correctamente
5. **Asegurarse que todos los tests pasen** antes de entregar

### Métodos a Implementar

1. **`calcularPrecioBase()`**: Determine el precio base según la distancia del viaje
2. **`clasificarRuta()`**: Retorne la clasificación de la ruta (corta/media/larga)
3. **`calcularAjuste()`**: Calcule el ajuste (descuento o incremento) según las reglas de negocio
4. **`calcularValorFinal()`**: Retorne el precio final después de aplicar todos los ajustes
5. **`generarFactura()`**: Genere una factura en formato texto con todos los datos del viaje

### Instrucciones Paso a Paso

1. **Clone este repositorio** a su máquina local
2. **Abra el proyecto** en IntelliJ IDEA o su IDE favorito
3. **Navegue al archivo** `src/main/java/edu/eam/ingesoft/fundamentos/transporte/logica/TarifaTransporte.java`
4. **Implemente cada método** siguiendo las reglas de negocio descritas arriba
5. **Ejecute las pruebas** frecuentemente para verificar su progreso: `mvn test`
6. **Pruebe la interfaz gráfica** para ver su implementación en acción
7. **Commit y push** sus cambios al repositorio

### Estructura de la Factura

```
FACTURA DE VIAJE

Pasajero: [nombre del pasajero]
Ruta: [clasificación de la ruta]
Distancia: [km]
Tipo de bus: [lujo / normal / minivan]
Equipaje: [peso en kg]

Precio base: $XX.XXX
Ajustes: [descuento o incremento aplicado]

Valor final a pagar: $XX.XXX
```

## Comandos para Ejecutar

### Ejecutar pruebas unitarias
```bash
mvn test
```

### Ejecutar interfaz gráfica
```bash
mvn clean compile exec:java -Dexec.mainClass="edu.eam.ingesoft.fundamentos.transporte.gui.TarifaTransporteGUI"
```

### Ejecutar programa de consola
```bash
mvn clean compile exec:java -Dexec.mainClass="org.example.Main"
```

## Criterios de Éxito

✅ Todos los tests unitarios pasan correctamente
✅ El cálculo de tarifas respeta todas las reglas de negocio
✅ La clasificación de rutas es correcta según la distancia
✅ Los ajustes se aplican correctamente según el contexto
✅ La factura se genera con el formato especificado
✅ La interfaz gráfica funciona sin errores

## Pasos para Comenzar

1. Clone el repositorio desde GitHub Classroom
2. Abra el proyecto en IntelliJ IDEA
3. Revise la estructura del proyecto y los tests existentes
4. Complete los métodos vacíos en `TarifaTransporte.java`
5. Ejecute los tests para verificar su implementación
6. Pruebe la interfaz gráfica y el programa de consola
7. Confirme que todas las funcionalidades están implementadas
8. Haga commit y push de sus cambios