# Banco Digital - Modulo de clientes (GA7-220501096-AA2-EV01)

## Descripcion
Proyecto academico del programa ADSO del SENA. Implementa un modulo de administracion de clientes con Java 17, JDBC y MySQL. Incluye operaciones CRUD: registrar, consultar, actualizar y eliminar.

## Arquitectura
- `modelo`: entidad Cliente.
- `conexion`: fabrica de conexiones JDBC.
- `dao`: consultas SQL y acceso a datos.
- `servicio`: validaciones y reglas basicas.
- `principal`: menu de consola para ejecutar el modulo.
- `database`: script de creacion de la base de datos y tabla.

## Requisitos
- JDK 17 o superior.
- Apache Maven 3.9 o superior.
- MySQL 8.0 o compatible.
- Conexion local a MySQL.

## Configuracion de base de datos
1. Abra MySQL Workbench o su cliente MySQL.
2. Ejecute el archivo `database/banco_digital.sql`.
3. Configure las variables de entorno antes de ejecutar:
   - `DB_URL`: por defecto `jdbc:mysql://localhost:3306/banco_digital?useSSL=false&serverTimezone=UTC`
   - `DB_USER`: por defecto `root`
   - `DB_PASSWORD`: clave de su usuario MySQL (por defecto vacia; cambiela segun su instalacion).

No incluya contrasenas reales en GitHub. Si necesita establecer variables solo para la sesion de Windows CMD:
```bat
set DB_URL=jdbc:mysql://localhost:3306/banco_digital?useSSL=false&serverTimezone=UTC
set DB_USER=root
set DB_PASSWORD=SU_CLAVE
```
En PowerShell:
```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/banco_digital?useSSL=false&serverTimezone=UTC"
$env:DB_USER="root"
$env:DB_PASSWORD="SU_CLAVE"
```

## Ejecutar
Desde la carpeta que contiene `pom.xml`:
```bash
mvn clean compile
mvn exec:java
```
Maven descarga automaticamente el controlador MySQL JDBC definido en `pom.xml`.

## Funcionalidades
1. Registrar cliente: `INSERT`.
2. Consultar todos los clientes: `SELECT`.
3. Buscar cliente por ID: `SELECT ... WHERE`.
4. Actualizar cliente: `UPDATE`.
5. Eliminar cliente: `DELETE`.

Las consultas parametrizadas usan `PreparedStatement` para evitar concatenar directamente datos del usuario en SQL. Las conexiones y recursos JDBC se cierran mediante `try-with-resources`.

## Control de versiones
Ejemplo de comandos:
```bash
git init
git add .
git commit -m "Version inicial del modulo de clientes"
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

## Pruebas manuales sugeridas
- Registrar un cliente con documento unico y correo valido.
- Consultar todos los clientes y buscar el ID generado.
- Actualizar sus datos usando ese ID.
- Eliminar el mismo registro y volver a consultar.
- Probar un correo invalido y verificar la validacion.

## Alcance academico
Este entregable implementa el modulo CRUD de clientes como parte del sistema Banco Digital. No representa un sistema bancario productivo ni procesa dinero real. Para un despliegue real se requeririan autenticacion, autorizacion, auditoria, cifrado, pruebas automatizadas y controles adicionales.
