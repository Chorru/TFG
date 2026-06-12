README - Sistema de Gestión de Inventario Multiempresa


1. Descripción del proyecto

Aplicación de escritorio desarrollada en Java para la gestión de inventario multiempresa.

La aplicación permite gestionar productos mediante operaciones CRUD, implementar autenticación de usuarios y separar la información entre diferentes empresas.

El proyecto utiliza SQLite como sistema gestor de base de datos, permitiendo ejecutar la aplicación sin necesidad de instalar servidores externos.


2. Tecnologías utilizadas

• Java
• SQLite
• JDBC
• Java Swing
• Maven
• Eclipse IDE


3. Requisitos necesarios

Para ejecutar correctamente el proyecto se recomienda disponer de:

• Java JDK 17 o superior
• Eclipse IDE
• Maven


4. Ejecución del proyecto

1. Importar el proyecto Maven en Eclipse.

2. Esperar a que Maven descargue automáticamente las dependencias necesarias.

3. Ejecutar la clase Main.java.

4. La base de datos SQLite se creará automáticamente dentro de la carpeta datos si no existe previamente.


5. Usuarios de prueba

Empresa: TechSolutions
Usuario: alejandro@techsolutions.com
Contraseña: 1234


Empresa: MotorFix
Usuario: maria@motorfix.com
Contraseña: 1234


6. Base de datos

La aplicación utiliza SQLite como sistema gestor de base de datos.

Toda la información se almacena en el fichero:

datos/inventario.db

Esto permite que la aplicación sea portable y no requiera servidores externos.


7. Observaciones

El proyecto fue desarrollado utilizando Eclipse IDE y Maven.

Durante el desarrollo se decidió migrar de MySQL a SQLite para mejorar la portabilidad y facilitar la distribución y presentación del proyecto.


8. Contenido de la entrega

La entrega incluye:

• Código fuente completo
• Base de datos SQLite
• Memoria del TFG
• Presentación PowerPoint
• Vídeo demostración
• Documento README
