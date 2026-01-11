package ar.edu.unlam.pb1.tpSistema;

import java.util.Scanner;

public class InterfazDelSistema {
	
	private static Scanner teclado = new Scanner(System.in);
	private static Sistema sistema = null;
	
	public static void main(String[] args) {
		
		//PROGRAMA
		System.out.println("INICIO DEL PROGRAMA");
		
		System.out.println("Para crearlo, ingrese el nombre del sistema: ");
		String nombre = teclado.nextLine();
		nombre.toLowerCase();
		
		System.out.println("Ingrese la cantidad de usuarios: ");
		int cantidadUsuarios = teclado.nextInt();
		
		sistema = new Sistema(nombre, cantidadUsuarios);
		
		MenuSistema opcionElegidaEnum;
		do {
			System.out.println("------------------------------------------------------");
			opcionElegidaEnum = mostrarMenu();
			seleccionarOpcion(opcionElegidaEnum);
		}while(opcionElegidaEnum != MenuSistema.SALIR);
		
	}
	
	//MÉTODOS MENU
	private static MenuSistema mostrarMenu() {
		int opcionElegidaInt = 0;
		boolean opcionValida = false;
		MenuSistema opciones[] = MenuSistema.values();
		MenuSistema opcionElegidaEnum = MenuSistema.AGREGAR_NUEVO_USUARIO;
		
		do {
			System.out.println("Ingrese una opción");
			for(int i=0; i<opciones.length;i++) {
				System.out.println(opciones[i]);
			}
			opcionElegidaInt = teclado.nextInt();
		
			opcionValida = opcionElegidaInt>0 && opcionElegidaInt<=opciones.length;
			
		}while(!opcionValida);
		
		opcionElegidaEnum = opciones[opcionElegidaInt-1];
		return opcionElegidaEnum;
	}

	private static void seleccionarOpcion(MenuSistema opcionElegidaEnum) {
		
		switch(opcionElegidaEnum) {
		case ACTUALIZAR_NOMBRE_DEL_SISTEMA:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			actualizarNombreSistema();
			break;
		case AGREGAR_NUEVO_USUARIO:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			agregarUsuario();
			break;
		case LOGUEAR_O_DESLOGUEAR_USUARIO:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			loguearUsuario();
			break;
		case DESBLOQUEAR_USUARIO:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			desbloquearUsuario();
			break;
		case VER_ESTADO_USUARIOS:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			verEstadoDeLosUsuarios();
			break;
		case BUSCAR_USUARIO_POR_NOMBRE_USUARIO:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			buscarUsuarioPorNombreDeUsuario();
			break;
		case BUSCAR_USUARIOS_BLOQUEADOS:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			buscarUsuariosBloqueados();
			break;
		case BUSCAR_USUARIOS_LOGUEADOS:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			buscarUsuariosLogueados();
			break;
		case CALCUAR_USUARIOS_MENORES:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			calcularUsuariosMenores();
			break;
		case CALCULAR_EDAD_PROMEDIO_USUARIOS:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			calcularPromedioEdad();
			break;
		case BUSCAR_USUARIO_MAS_JOVEN:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			calcularUsuarioMasJoven();
			break;
		case BUSCAR_USUARIO_MAS_VIEJO:
			System.out.println("\n" + opcionElegidaEnum + "\n");
			calcularUsuarioMasViejo();
			break;
		case SALIR:
			System.out.println("¡Hasta luego!");
			break;
		}
	}
	
	public static void actualizarNombreSistema() {
		System.out.println("Ingrese el nuevo nombre del sistema: \n");
		teclado.nextLine();
		String nombreSistema = teclado.nextLine();
		
		if(sistema.getNombreSistema() != nombreSistema) {
			sistema.setNombreSistema(nombreSistema);
			System.out.println("Nombre actualizado correctamente - Sistema: " + sistema.getNombreSistema());
		}else {
			System.out.println("El nombre de sistema ingresado ya está usado.");
		}
	}
	
	public static void agregarUsuario() {
		String nombreUsuario = "";
		String contrasenia = "";
		String nombre = "";
		String apellido = "";
		int dni = 0;
		int edad = 0;
		final int VALOR_MAX_DNI = 99999999;
		final int VALOR_MIN_DNI = 1000000;
		final int EDAD_MAX = 120;
		final int EDAD_MIN = 0;
		
		System.out.println("Ingrese el usuario:");
		nombreUsuario = teclado.next();
		while(sistema.existeUsuario(nombreUsuario)) {
			System.out.println("Nombre de usuario ya utilizado. Por favor ingrese uno diferente: ");
			nombreUsuario = teclado.next();
		}
		
		System.out.println("Ingrese la contraseña:");
		contrasenia = teclado.next();
		while (!Usuario.esContraseniaValida(contrasenia)) {
			System.out.println("Contraseña inválida\nRecuerde que tiene que tener:\n-Mínimo de 8 caracteres\n-Al menos 3 minúsculas\n-Al menos una letra mayúscula\n-Al menos un número\n-Al menos un carácter especial\nIngrese nuevamente la contraseña:");
			contrasenia = teclado.next();
		}
		
		System.out.println("Ingrese el nombre:");
		nombre = teclado.next();
		System.out.println("Ingrese el apellido:");
		apellido = teclado.next();
		
		System.out.println("Ingrese el DNI:");
		dni = teclado.nextInt();
		while( dni<VALOR_MIN_DNI || dni>VALOR_MAX_DNI) {
			System.out.println("DNI inválido. Ingrese el DNI nuevamente:");
			dni = teclado.nextInt();
		};
		
		System.out.println("Ingrese la edad:");
		edad = teclado.nextInt();
		while( edad>EDAD_MAX || edad<EDAD_MIN) {
			System.out.println("Edad inválida. Ingrese la edad nuevamente:");
			edad = teclado.nextInt();
		};
		
		Usuario usuario = new Usuario(nombreUsuario, contrasenia, nombre, apellido, dni, edad);
		System.out.println("Usuario creado, con contraseña válida.");
	
		if(sistema.agregarUsuario(usuario)) {
			System.out.println("Usuario agregado al sistema con éxito.");
		}else {
			System.out.println("No se pudo agregar el usuario al sistema.");
		}
	}
	
	public static void loguearUsuario() {
		Usuario usuario = null;
		
		System.out.println("Ingrese el nombre del usuario: ");
		String nombre = teclado.next();
		
		System.out.println("Ingrese la contraseña: ");
		String contrasenia = teclado.next();
		
		usuario = sistema.loguearUsuario(nombre, contrasenia);

		if (usuario != null) {
			//Logueado
			if (usuario.getLogueado()) {
				System.out.println("Usuario logueado.");
			//Bloqueado
			}else if (usuario.getBloqueado()) {
				System.out.println("Usuario bloqueado.");
			//Deslogueado 
			}else if(!usuario.getLogueado() && usuario.getIntentos()>=0 && usuario.getIntentos()<4 && !usuario.getUltimoLoginFallido()){
				System.out.println("Usuario deslogueado.");
			//Datos incorrectos
			}else if(usuario.getUltimoLoginFallido()) {
				System.out.println("Usuario no logueado. Datos incorrectos.");
			}
		//No hay usuario coincidente
		}else {
			System.out.println("Datos incorrectos");
		}
	}
	public static void desbloquearUsuario() {
		System.out.println("Ingrese el nombre del usuario: ");
		String nombre = teclado.next();
		
		Usuario usuario = sistema.desbloquearUsuario(nombre);
		
		if( usuario != null && !usuario.getBloqueado()) {
			System.out.println("Usuario desbloqueado.");
		}else {
			System.out.println("No se encontró el usuario a desbloquear");
		}
	}
	
	public static void verEstadoDeLosUsuarios() {
		System.out.println(sistema.getStringUsuarios());
	}
	
	public static void buscarUsuarioPorNombreDeUsuario() {
		System.out.println("Ingrese el nombre de usuario:");
		String nombreUsuario = teclado.next();
		Usuario usuario;
		
		if(sistema.existeUsuario(nombreUsuario)) {
			usuario = sistema.buscarUsuarioPorNombreUsuario(nombreUsuario);
			System.out.println("Usuario encontrado: " + usuario);
		}else{
			System.out.println("Usuario no encontrado.");
		}
	}
	
	public static void buscarUsuariosBloqueados() {
		Usuario[] usuariosBloqueados = sistema.buscarUsuariosBloqueados();
		mostrarUsuarios(usuariosBloqueados);
	}

	public static void buscarUsuariosLogueados() {
		Usuario[] usuariosLogueados = sistema.buscarUsuariosLogueados();
		mostrarUsuarios(usuariosLogueados);
	}
	
	public static void calcularUsuariosMenores() {
		System.out.println("La cantidad de usuarios menores es de: " + sistema.calcularCantidadUsuariosMenores());
	}
	
	public static void calcularPromedioEdad() {
		System.out.println("El promedio de edad de los usuarios es de: " + sistema.calcularPromedioDeEdad());
	}
	
	public static void calcularUsuarioMasJoven() {
		Usuario[] usuariosMasJovenes = sistema.calcularUsuarioMasJoven();
		mostrarUsuarios(usuariosMasJovenes);
	}
	public static void calcularUsuarioMasViejo() {
		Usuario[] usuariosMasViejos = sistema.calcularUsuarioMasViejo();
		mostrarUsuarios(usuariosMasViejos);
	}

	
	
	//METODOS AUXILIARES
	private static void mostrarUsuarios(Usuario[] usuariosBloqueados) {
		for(int i=0; i<usuariosBloqueados.length; i++) {
			if(usuariosBloqueados[i]!=null) {
				System.out.println(usuariosBloqueados[i]);
			}
		}
	}	
}
