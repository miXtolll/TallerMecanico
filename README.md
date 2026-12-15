# Taller AutoPlus

Aplicación de escritorio JavaFX para que el personal de un taller gestione los vehículos que atiende y sus reparaciones.
Los datos no se guardan: viven en memoria mientras la aplicación está abierta y al arrancar se cargan datos de ejemplo.

## Cómo ejecutarla

Requisitos: JDK 21 o superior y Maven.

```
mvn javafx:run
```

También se puede ejecutar la clase `cesur.dam.autoplus.Launcher` desde el IDE (no `AppAutoPlus`).

## Ventanas e historias de usuario

| Ventana | Historias |
| --- | --- |
| Principal | H1 listado, H2 búsqueda, H3 baja, H4 resumen |
| Alta de vehículo | H5 alta |
| Ficha de vehículo | H6 ficha, H7 registrar reparación, H8 totales |

## Estructura de carpetas

```
src/main/java/cesur/dam/autoplus
├── Launcher.java, AppAutoPlus.java   arranque
├── common                            SceneNavigator, AppContext
├── controllers                       un controlador por ventana
└── models                            Vehiculo, Reparacion
src/main/resources/cesur/dam/autoplus
├── style.css                         manual de estilo (azul #1F3A5F, amarillo #F5B700)
├── img/logo.png                      logo del taller
└── views                             FXML de las tres ventanas y la cabecera común
```

## Arquitectura

- Vista (FXML) y controlador por ventana; los datos viven en memoria, en una `ObservableList` guardada en `AppContext` (no hay base de datos).
- `SceneNavigator` cambia de escena en un único `Stage`. `AppContext` pasa el vehículo seleccionado de la principal a la ficha.
