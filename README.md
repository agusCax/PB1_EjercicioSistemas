# 💻 Sistemas 🔑 
# TP Individual
**📗Universidad Nacional de La Matanza (UNLaM)📗**  

**Materia: Programación básica 1**  

**Agustina Cáceres Pérez**

## Descripción

Aplicación que desarrolla un Sistema compuesto por **usuarios**. Los mismos pueden registrarse, loguearse, y desloguearse. A la vez, desde el sistema se puede buscar usuarios según criterios como nombre, edad, etc.

---

## Consigna base

Se solicita desarrollar la clase Sistema. La misma debe contener un nombre y una lista de usuarios que son los que se pueden “loguear” en el mismo.
La clase Usuario debe seguir el siguiente diseño:

Atributos

- **Usuario**: Valor alfanumérico.
- **Contrasena**: Valor alfanumérico.
- **Nombre**: Valor alfanumérico.
- **Apellido**: Valor alfanumérico.
- **DNI**: Valor numérico.
- **Edad**: Valor numérico.

Métodos

- +esContraseniaValida(String contrasenia): static boolean
- +existe(String usuario): boolean
- +getUsuario(): String
- +getContrasena(): String
- +setContrasena(contrasena: String): void
- +setEdad(edad: int): void

El método esContraseniaValida() es un método estático, que se puede invocar para validar si una contraseña cumple con los requisitos necesarios. Estos requisitos son:

1. Debe contener un largo mínimo de 8 caracteres.
2. Debe contener al menos 3 letras minúsculas.
3. Debe tener al menos una letra mayúscula.
4. Debe tener al menos un número.
5. Debe tener al menos un carácter especial.

Asimismo, la clase InterfazDelSistema debe contemplar las siguientes opciones de menú:

- a. Actualizar el nombre del Sistema
- b. Agregar un nuevo usuario
- c. Loguear / Desloguear usuario en el Sistema
- d. Desbloquear usuario
- e. Ver estado de los usuarios
- f. Buscar un usuario por nombre de Usuario
- g. Buscar los usuarios bloqueados
- h. Buscar los usuarios logueados 
- i. Calcular la cantidad de usuarios menores de edad
- j. Calcular el promedio de edad de los usuarios
- k. Buscar al usuario más pequeño
- l. Buscar al usuario más viejo

Es importante tener en cuenta las siguientes **restricciones**:

1. Cuando un usuario intenta loguearse más de 3 veces de manera incorrecta debe quedar BLOQUEADO y no puede volver a loguearse hasta que sea desbloqueado.
2. El listado de usuarios debe mostrar claramente el estado de cada usuario (Si se encuentra bloqueado, si se encuentra logueado, etc).
3. Para el manejo del menú es necesario utilizar un enum.

---

## ⚙️ Instalación local y requisitos
Antes de empezar a utilizar esta aplicación, asegurate de tener instalado lo siguiente:

- ✅ Java 11 o superior
- **IDE Recomendado**: ✅ Eclipse

