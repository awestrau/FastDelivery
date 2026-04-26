# Proyecto FastDelivery (Arquitectura MVC + DAO)

Este proyecto es una refactorización de un sistema de entregas ("Fast Delivery") estructurado para implementar los patrones de diseño Modelo-Vista-Controlador (MVC) y Data Access Object (DAO). Adicionalmente, cuenta con persistencia de datos real utilizando una base de datos MySQL desplegada mediante Docker.

---

## Requisitos Previos

Asegúrese de tener instalado lo siguiente en su sistema informático:
- Java JDK 11 o superior.
- Docker y Docker Compose.
- Un entorno basado en Unix (Linux/macOS) para ejecutar el script `run.sh` de manera nativa, o una consola compatible como Git Bash en sistemas Windows.

---

## Guía de Inicio Rápido

### 1. Despliegue de la Base de Datos mediante Docker

El proyecto incluye un archivo `docker-compose.yml` preconfigurado con una base de datos MySQL 8 y un script de inicialización (`script_tablas.sql`) que creará las tablas automáticamente en el primer inicio.

Por favor, abra una terminal en el directorio raíz del proyecto (`FastDelivery/`) y ejecute el siguiente comando:

```bash
docker-compose up -d
```

> **Nota:** La primera vez que se levanta el contenedor, el sistema puede demorar unos segundos en descargar la imagen de MySQL y ejecutar el script SQL. Se recomienda esperar entre 10 y 15 segundos antes de intentar ejecutar la aplicación en Java.

Para detener y apagar la base de datos una vez haya concluido sus pruebas, ejecute:
```bash
docker-compose down
```

### 2. Configuración de Parámetros de Conexión (`bd.properties`)

La configuración de acceso a la base de datos se encuentra detallada en el siguiente archivo:
`src/com/fastdelivery/utils/bd.properties`

Por defecto, los valores coinciden con aquellos establecidos en la configuración de Docker:
```properties
driver=com.mysql.cj.jdbc.Driver
server=localhost:3306
database=fastdelivery_db
user=root
password=password
```
Si usted modificó el puerto o la contraseña en el archivo `docker-compose.yml`, asegúrese de actualizar este archivo con las credenciales correctas.

### 3. Compilación y Ejecución del Sistema

Para simplificar el proceso de ejecución, se provee un script bash (`run.sh`) que se encarga de vincular la librería de MySQL (`lib/mysql-connector-java-8.0.30.jar`), compilar los archivos fuente `.java` en el directorio `bin/` y, finalmente, ejecutar la clase principal `Main`.

Desde la raíz del proyecto, verifique que el script cuente con permisos de ejecución y proceda a lanzarlo:

```bash
chmod +x run.sh
./run.sh
```

Al realizar esta acción, se desplegará en su terminal un Menú Interactivo en el que podrá registrar clientes, repartidores y productos, así como crear pedidos para verificar la conexión y la correcta persistencia de datos.

---

## Estructura del Proyecto

El código fuente ha sido estructurado mediante paquetes para mantener una clara separación de responsabilidades a nivel de arquitectura:

- **`com.fastdelivery.bl.entities`**: Contiene las clases del modelo de dominio (Usuario, Cliente, Repartidor, Producto, Pedido, etc.).
- **`com.fastdelivery.bl.dao`**: Clases *Data Access Object* responsables de ejecutar las operaciones CRUD contra la base de datos MySQL (`DAOCliente`, `DAOProducto`, etc.).
- **`com.fastdelivery.bl.logic`**: Clases Gestoras encargadas de aplicar las reglas de negocio e invocar a los objetos de acceso a datos (`GestorCliente`, etc.).
- **`com.fastdelivery.dl`**: Capa de abstracción de Datos (*Data Layer*) que incluye las clases `Conector` y `AccesoBD`.
- **`com.fastdelivery.tl`**: Capa de Lógica Transaccional (*Transaction Logic* o Controlador) que centraliza la lógica expuesta a la Interfaz de Usuario mediante la clase `Controlador.java`.
- **`com.fastdelivery.ui`**: Capa de Presentación e Interfaces de Usuario, donde destaca la clase `Menu.java`.
- **`com.fastdelivery.utils`**: Paquete para clases utilitarias, como el lector de propiedades de configuración.
- **`Main.java`**: Punto principal de entrada y ejecución de la aplicación.
- **`lib/`**: Directorio destinado al almacenamiento de las bibliotecas externas, como el `.jar` del conector de MySQL.
