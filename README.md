# DS.2E1--Ejercicio-2-Gestor-de-Conexiones-a-Base-de-Datos-Simple

#### **Explicación y Razonamiento de la Solución**

Para evitar el gasto innecesario de recursos al abrir y cerrar conexiones a la base de datos, se aplicó el patrón **Singleton** en la clase `GestorConexiones`, la cual actúa como envoltorio (*wrapper*) centralizado de la conexión física.

* **Instancia Estática Única (** **INSTANCIA** **):** Garantiza un único punto central de control de acceso a la base de datos.
* **Constructor Privado (** **GestorConexiones()** **):** Ejecuta el método `conexion.abrir()` una sola vez durante todo el ciclo de vida de la aplicación.
* **Punto de Acceso Global (** **getInstancia()** **):** Permite a cualquier módulo del código cliente obtener el gestor único sin poder duplicar el recurso.
* **Delegación de Operaciones (** **ejecutarConsulta()** **,** **ejecutarActualizacion()** **):** Canaliza todas las peticiones a través de la misma conexión activa, manteniendo sincronizado el contador de operaciones y el estado de la conexión.

  <img width="1280" height="270" alt="captura" src="https://github.com/user-attachments/assets/5fc53254-7b5b-4924-8c75-090fdbaab2a2" />
