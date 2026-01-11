package ar.edu.unlam.pb1.tpSistema;

public class Usuario {
	//ATRIBUTOS
	private String usuario;
	private String contrasenia;
	private String nombre;
	private String apellido;
	private int dni;
	private int edad;
	private boolean logueado;
	private boolean bloqueado;
	private int cantidadIntentos;
	private boolean ultimoLoginFallido;
	
	private static final int VALOR_MINIMO_ASCII_NUMERICOS = 48;
	private static final int VALOR_MAXIMO_ASCII_NUMERICOS = 57;

	private static final int VALOR_MINIMO_ASCII_MINUSCULAS = 97;
	private static final int VALOR_MAXIMO_ASCII_MINUSCULAS = 122;

	private static final int VALOR_MINIMO_ASCII_MAYUSCULAS = 65;
	private static final int VALOR_MAXIMO_ASCII_MAYUSCULAS = 90;

	private static final int ASCII_CARACTERES_ESPECIALES[] = { 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58,
			59, 60, 61, 62, 63, 64, 91, 92, 93, 94, 95, 96 };
	
	//CONSTRUCTOR
	public Usuario(String usuario, String contrasenia, String nombre, String apellido, int dni, int edad) {
		this.usuario = usuario;
		this.contrasenia = contrasenia; 
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
		this.edad = edad;
		this.logueado = false;
		this.bloqueado = false;
		this.cantidadIntentos = 0;
		this.ultimoLoginFallido=false;
	}
	
	//METODOS
	
	//Manipulación de datos de usuario
	public String getUsuario() {
		return this.usuario;
	}
	public String getContrasenia() {
		return this.contrasenia;
	}
	public void setContrasenia(String contraseniaNueva) { 
		if(Usuario.esContraseniaValida(contraseniaNueva) && this.contrasenia != contraseniaNueva) {
			this.contrasenia = contraseniaNueva;
		}
	}
	public int getEdad() {
		return this.edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getDni() {
		return this.dni;
	}
	public boolean setLogueo() {
		if(logueado) {
			logueado = false;
			return logueado;
		}else{
			logueado = true;
			return logueado;
		}
	}
	public boolean getLogueado() {
		return this.logueado;
	}
	public void setBloqueo() {
		if(bloqueado) {
			this.bloqueado = false;
		}else {
			this.bloqueado = true;
		}
	}
	public boolean getBloqueado() {
		return this.bloqueado;
	}
	//Manejo de intentos
	public void setIntentos(int valor) {
		this.cantidadIntentos=valor;
	}
	public void incrementarIntentos() {
		this.cantidadIntentos++;
	}
	public int getIntentos() {
		return cantidadIntentos;
	}
	public boolean getUltimoLoginFallido() {
		return this.ultimoLoginFallido;
	}
	public void setUltimoLoginFallido(boolean intento) {
		this.ultimoLoginFallido = intento;
	}
	//Estado del objeto
	public String toString() {
		return "Nombre de usuario: " + usuario + " - Nombre: "+ nombre +" - Apellido: " + apellido + " - DNI: " + dni + " - Edad: " + edad + " - Bloqueado: "+ bloqueado +" - Logueado: "+logueado + " - Intentos:"+ cantidadIntentos;
	}
	
	//Validación de contraseña
	public static boolean esContraseniaValida(String contrasenia) {
		boolean unNumero=false;
		boolean minimoMinusculas=false;
		boolean unaMayuscula=false;
		boolean unCaracterEspecial=false;
		
		int contadorMinusculas=0;
		boolean contraseniaValida = false;
		
		if (contrasenia.length() >= 8) {
			for (int i = 0; i < contrasenia.length(); i++) {

				if(compararCaracteres(contrasenia, i, VALOR_MINIMO_ASCII_NUMERICOS, VALOR_MAXIMO_ASCII_NUMERICOS)) {
					unNumero = true;
				} 
				
				if(compararCaracteres(contrasenia, i, VALOR_MINIMO_ASCII_MINUSCULAS, VALOR_MAXIMO_ASCII_MINUSCULAS)) {
					contadorMinusculas++;
					if(contadorMinusculas>=3) {
						minimoMinusculas=true;
					}
				}
				
				if(compararCaracteres(contrasenia, i, VALOR_MINIMO_ASCII_MAYUSCULAS, VALOR_MAXIMO_ASCII_MAYUSCULAS)) {
					unaMayuscula = true;
				}
			
				for (int j = 0; j < ASCII_CARACTERES_ESPECIALES.length; j++) {
					if (contrasenia.charAt(i) == (char) ASCII_CARACTERES_ESPECIALES[j]) { //indiceContrasenia == valorAscii 
						unCaracterEspecial = true;
					}
				}
			}
		}
		
		return contraseniaValida = unNumero && minimoMinusculas && unaMayuscula && unCaracterEspecial;
	}
	
	//METODOS AUXILIARES
	private static boolean compararCaracteres(String contrasenia, int caracterContrasenia, int valorInicial, int valorFinal) {
		boolean esValida = false;

		for (int j = valorInicial; j <= valorFinal; j++) {
			if (contrasenia.charAt(caracterContrasenia) == (char) j) {
				esValida = true;
			}
		}
	    
		return esValida;
	}
	
}
