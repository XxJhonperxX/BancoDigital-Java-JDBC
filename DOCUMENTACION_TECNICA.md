# Documentacion tecnica - Modulo de clientes

## Objetivo
Construir un modulo de gestion de clientes para Banco Digital que permita registrar, consultar, actualizar y eliminar informacion persistida en MySQL mediante JDBC.

## Relacion con artefactos del ciclo de software
El modulo se plantea como una implementacion inicial de la entidad Cliente, coherente con un sistema bancario que requiere identificar y administrar a sus usuarios. La clase `Cliente` representa la entidad del dominio; `ClienteDAO` implementa el acceso a datos; `ClienteServicio` centraliza validaciones; y `Aplicacion` permite ejecutar los casos de uso desde consola.

## Casos de uso implementados
- CU-01 Registrar cliente: captura datos y almacena un nuevo registro.
- CU-02 Consultar clientes: lista los registros existentes.
- CU-03 Actualizar cliente: modifica los datos asociados a un ID.
- CU-04 Eliminar cliente: elimina el registro seleccionado.
- CU-05 Buscar cliente: consulta un registro por su identificador.

## Reglas de validacion
- Todos los campos son obligatorios.
- El correo debe tener una estructura basica valida.
- El ID debe ser un entero positivo.
- El documento es unico en la base de datos.

## Estandares de codificacion
- Clases en PascalCase: `Cliente`, `ClienteDAO`, `ConexionBD`.
- Metodos y variables en camelCase: `consultarTodos`, `clienteDAO`.
- Paquetes en minusculas: `co.bancodigital.dao`.
- Constantes en mayusculas: `URL`, `USUARIO`.
- Consultas parametrizadas con `PreparedStatement`.
- Recursos JDBC administrados con `try-with-resources`.

## Conexion JDBC
La clase `ConexionBD` utiliza `DriverManager.getConnection()` con el controlador MySQL Connector/J. La URL, el usuario y la clave se pueden configurar mediante variables de entorno.

## Evidencias recomendadas
Para complementar la entrega, tomar capturas de: ejecucion del script SQL, proyecto abierto en el IDE, menu de consola, registro, consulta, actualizacion, eliminacion y repositorio remoto con los commits.
