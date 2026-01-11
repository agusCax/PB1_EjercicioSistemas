package ar.edu.unlam.pb1.tpSistema;

public enum MenuSistema {
	ACTUALIZAR_NOMBRE_DEL_SISTEMA("1 - Actualizar el nombre del Sistema"), 
	AGREGAR_NUEVO_USUARIO("2 - Agregar un nuevo usuario"), 
	LOGUEAR_O_DESLOGUEAR_USUARIO("3 - Loguear / Desloguear usuario en el Sistema"), 
	DESBLOQUEAR_USUARIO ("4 - Desbloquear usuario"), 
	VER_ESTADO_USUARIOS ("5 - Ver estado de los usuarios"), 
	BUSCAR_USUARIO_POR_NOMBRE_USUARIO("6 - Buscar un usuario por nombre de Usuario"), 
	BUSCAR_USUARIOS_BLOQUEADOS("7 - Buscar los usuarios bloqueados"), 
	BUSCAR_USUARIOS_LOGUEADOS("8 - Buscar los usuarios logueados"),
	CALCUAR_USUARIOS_MENORES("9 - Calcular la cantidad de usuarios menores de edad"),
	CALCULAR_EDAD_PROMEDIO_USUARIOS("10 - Calcular el promedio de edad de los usuarios"),
	BUSCAR_USUARIO_MAS_JOVEN("11 - Buscar al usuario más joven"),
	BUSCAR_USUARIO_MAS_VIEJO("12 - Buscar al usuario más viejo"),
	SALIR("13 - Salir");
	
	//ATRIBUTOS
	String opcion;
	
	//CONSTRUCTOR
	MenuSistema(String opcion) {
		this.opcion = opcion;
	}
	
	//MÉTODOS
	public String toString() {
		return this.opcion;
	}
}
