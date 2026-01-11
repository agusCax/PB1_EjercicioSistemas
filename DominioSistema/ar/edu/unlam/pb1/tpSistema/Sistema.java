package ar.edu.unlam.pb1.tpSistema;

public class Sistema {
	//ATRIBUTOS
		private String nombreSistema;
		private Usuario usuariosHabilitados[];
		private final int CANTIDAD_MAXIMA_LOGUEO;
		
	//CONSTRUCTORES
		public Sistema (String nombreSistema, int cantidadUsuarios) {
			this.nombreSistema = nombreSistema;
			this.usuariosHabilitados = new Usuario [cantidadUsuarios];
			this.CANTIDAD_MAXIMA_LOGUEO = 3;
		}
		
	//METODOS
		public String getNombreSistema() {
			return this.nombreSistema;	
		}
		
		public void setNombreSistema(String nombreSistema) {
			this.nombreSistema = nombreSistema;	
		}
		
		public boolean agregarUsuario(Usuario usuario) {
			for(int i=0; i<usuariosHabilitados.length; i++) {
				if(usuariosHabilitados[i] == null) {
					usuariosHabilitados[i] = usuario;
					return true;
				}
			}
			return false;
		}
		
		public Usuario loguearUsuario(String nombreUsuario, String contrasenia) {
			Usuario usuario = null;

			for (int i = 0; i < usuariosHabilitados.length; i++) {
				if (usuariosHabilitados[i] != null) {
					// DESLOGUEAR
					if (usuariosHabilitados[i].getLogueado()) {
						usuariosHabilitados[i].setLogueo();
						usuario = usuariosHabilitados[i];
						return usuario;
					}
					// LOGUEAR
					if (usuariosHabilitados[i].getUsuario().equals(nombreUsuario) && usuariosHabilitados[i].getContrasenia().equals(contrasenia)) {
						usuariosHabilitados[i].setLogueo();
						usuariosHabilitados[i].setUltimoLoginFallido(false);
						usuario = usuariosHabilitados[i];
						return usuario;
					} else if (usuariosHabilitados[i].getUsuario().equals(nombreUsuario) && !usuariosHabilitados[i].getContrasenia().equals(contrasenia)) {
						usuariosHabilitados[i].incrementarIntentos();
						usuariosHabilitados[i].setUltimoLoginFallido(true);
						usuario = usuariosHabilitados[i];
					}
					
					//BLOQUEAR
					if (usuariosHabilitados[i].getIntentos() > CANTIDAD_MAXIMA_LOGUEO) {
						usuariosHabilitados[i].setBloqueo();
					}
				}
			}
			return usuario;
		}

		public Usuario desbloquearUsuario(String nombreUsuario) {
			Usuario usuario = null;
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if (usuariosHabilitados[i] != null && usuariosHabilitados[i].getUsuario().equals(nombreUsuario)) {
					usuariosHabilitados[i].setBloqueo();
					usuariosHabilitados[i].setIntentos(0);
					usuario = usuariosHabilitados[i];
				}
			}
			return usuario;
		}
		
		public String getStringUsuarios() {
			String estadoDeLosUsuarios = "";
			for(int i=0; i<usuariosHabilitados.length; i++) {
				if(usuariosHabilitados[i] != null) {
					estadoDeLosUsuarios += usuariosHabilitados[i].toString() + "\n";
				}
			}
			return estadoDeLosUsuarios;
		}
		public boolean existeUsuario(String usuario) { //Firma original: existe(String usuario)
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i]!=null && usuariosHabilitados[i].getUsuario().equals(usuario)) {
					return true;
				}
			}
			return false;
		}
		
		public Usuario buscarUsuarioPorNombreUsuario(String usuario) {
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getUsuario().equals(usuario)) {
					return usuariosHabilitados[i];
				}
			}
			return null;
		}
		
		public Usuario[] buscarUsuariosBloqueados() {
			Usuario[] usuariosBloqueados = new Usuario[usuariosHabilitados.length];
			
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getBloqueado()) {
					usuariosBloqueados[i] = usuariosHabilitados[i];
				}
			}
			return usuariosBloqueados;
		}
		
		public Usuario[] buscarUsuariosLogueados() {
			Usuario[] usuariosLogueados = new Usuario[usuariosHabilitados.length];
			
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getLogueado()) {
					usuariosLogueados[i] = usuariosHabilitados[i];
				}
			}
			return usuariosLogueados;
		} 
		
		public int calcularCantidadUsuariosMenores() {
			int mayoriaDeEdad = 18;
			int contador=0;
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getEdad()<mayoriaDeEdad) {
					contador++;
				}
			}
			return contador;
		}
		public double calcularPromedioDeEdad() {
			double sumatoriaEdades=0.0;
			double cantidadUsuarios=0.0;
			double promedio = 0.0;
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null) {
					sumatoriaEdades += usuariosHabilitados[i].getEdad();
					cantidadUsuarios++;
				}
			}
			if(cantidadUsuarios!=0) {
				promedio = sumatoriaEdades/cantidadUsuarios;
				return promedio;
			}else {
				return promedio;
			}
		}
		
		public Usuario[] calcularUsuarioMasViejo() {
			int edadMayor = 0;
			int edadActual = 0;
			Usuario[] usuariosMasViejos =  new Usuario[usuariosHabilitados.length];
			
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null) {
					edadActual = usuariosHabilitados[i].getEdad();
					if(edadActual>edadMayor) {
						edadMayor = edadActual;
					}
				}
			}
			
			for(int i=0; i<usuariosHabilitados.length; i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getEdad() == edadMayor) {
					usuariosMasViejos[i] = usuariosHabilitados[i];
				}
			}
			return usuariosMasViejos;
		}
		
		public Usuario[] calcularUsuarioMasJoven() {
			int edadMenor = 120;
			int edadActual = 0;
			Usuario[] usuariosMasJovenes =  new Usuario[usuariosHabilitados.length];
			
			for(int i=0; i<usuariosHabilitados.length;i++) {
				if(usuariosHabilitados[i] != null) {
					edadActual = usuariosHabilitados[i].getEdad();
					if(edadActual<edadMenor) {
						edadMenor = edadActual;
					}
				}
			}
			
			for(int i=0; i<usuariosHabilitados.length; i++) {
				if(usuariosHabilitados[i] != null && usuariosHabilitados[i].getEdad() == edadMenor) {
					usuariosMasJovenes[i] = usuariosHabilitados[i];
				}
			}
			return usuariosMasJovenes;
		}
	}
