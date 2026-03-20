package com.example.peliculaskotlin

class PeliculaProvider {
    companion object {

        // Cargamos la lista completa de 18 películas
        fun cargarLista(): List<Pelicula> {
            return listOf(
                // Al usar Room con autoGenerate, pasamos 0 en el ID para que la DB lo asigne
                Pelicula(0, "La vida es bella", "Un padre judío-italiano que utiliza su imaginación y humor para proteger a su hijo de los horrores de un campo de concentración nazi.", R.drawable.la_vida_es_bella, 116, 1997, "Italia"),
                Pelicula(0, "El padrino", "El envejecido patriarca de una dinastía del crimen organizado transfiere el control de su imperio clandestino a su hijo reacio.", R.drawable.elpadrino, 175, 1972, "Estados Unidos"),
                Pelicula(0, "El caballero oscuro", "Cuando la amenaza conocida como El Joker emerge de su pasado misterioso, causa estragos y caos en la gente de Gotham.", R.drawable.el_caballero_oscuro, 152, 2008, "Estados Unidos"),
                Pelicula(0, "Pulp Fiction", "La vida de dos sicarios de la mafia, un boxeador, la esposa de un gánster y dos bandidos se entrelazan en cuatro historias de violencia y redención.", R.drawable.pulpfiction, 153, 1994, "Estados Unidos"),
                Pelicula(0, "El Señor de los Anillos", "Gandalf y Aragorn lideran el mundo de los hombres contra el ejército de Sauron para distraerlo de Frodo y Sam.", R.drawable.senhoranillos, 201, 2003, "Nueva Zelanda"),
                Pelicula(0, "Forrest Gump", "La historia de un hombre con un coeficiente intelectual bajo que presencia eventos históricos estadounidenses.", R.drawable.forrestgump, 142, 1994, "Estados Unidos"),
                Pelicula(0, "Origen", "Un ladrón que roba secretos corporativos a través de los sueños recibe la tarea de plantar una idea en la mente de un CEO.", R.drawable.origen, 148, 2010, "Estados Unidos"),
                Pelicula(0, "El club de la lucha", "Un oficinista insomne y un fabricante de jabón forman un club de lucha clandestino.", R.drawable.clublucha, 139, 1999, "Estados Unidos"),
                Pelicula(0, "El Imperio Contraataca", "Luke Skywalker comienza su entrenamiento Jedi con Yoda mientras sus amigos son perseguidos por Darth Vader.", R.drawable.imperiocontraataca, 124, 1980, "Estados Unidos"),
                Pelicula(0, "El bueno, el malo y el feo", "Un cazarrecompensas se asocia con un hombre para encontrar oro enterrado en un cementerio remoto.", R.drawable.buenomalofeo, 161, 1966, "Italia"),
                Pelicula(0, "Matrix", "Un hacker descubre la verdadera naturaleza de su realidad y su papel en la guerra contra las máquinas.", R.drawable.matrix, 131, 1999, "Estados Unidos"),
                Pelicula(0, "Uno de los nuestros", "La historia de Henry Hill y su vida dentro de la mafia.", R.drawable.uno_de_los_nuestros, 148, 1990, "Estados Unidos"),
                Pelicula(0, "La lista de Schindler", "Oskar Schindler se preocupa por su fuerza laboral judía tras presenciar la persecución nazi en Polonia.", R.drawable.la_lista_de_schindler, 195, 1993, "Estados Unidos"),
                Pelicula(0, "Interestelar", "Un equipo de exploradores viaja a través de un agujero de gusano para asegurar la supervivencia humana.", R.drawable.interstellar, 169, 2014, "Estados Unidos"),
                Pelicula(0, "Parásitos", "La discriminación de clase amenaza la relación entre la adinerada familia Park y el clan Kim.", R.drawable.parasitos, 132, 2019, "Corea del sur"),
                Pelicula(0, "La milla verde", "Las vidas de guardias en el corredor de la muerte se ven afectadas por un recluso con un don misterioso.", R.drawable.la_milla_verde, 180, 1999, "Estados Unidos"),
                Pelicula(0, "Cadena perpetua", "Dos hombres encarcelados establecen una fuerte amistad encontrando redención a través de actos de decencia.", R.drawable.cadena_perpetua, 142, 1994, "Estados Unidos"),
                Pelicula(0, "El pianista", "Un pianista judío-polaco lucha por sobrevivir durante la ocupación nazi en la Segunda Guerra Mundial.", R.drawable.el_pianista, 148, 2002, "Reino Unido")
            )
        }

        // Cargamos la lista de cines con coordenadas para el mapa
        fun cargarCines(): List<Cine> {
            return listOf(
                Cine(1, "Cine Yelmo Vialia", "Málaga", 36.7115, -4.4328),
                Cine(2, "Cinesa Proyecciones", "Madrid", 40.4355, -3.7025),
                Cine(3, "Cines Filmax", "Barcelona", 41.3551, 2.1294),
                Cine(4, "Cine Cervantes", "Sevilla", 37.3965, -5.9947),
                Cine(5, "Cines Golem", "Bilbao", 43.2641, -2.9372),
                Cine(6, "Cine Kinépolis", "Valencia", 39.5135, -0.4242),
                Cine(7, "Cine Augusta", "Palma", 39.5756, 2.6531),
                Cine(8, "Cine Los Cantones", "A Coruña", 43.3688, -8.4011),
                Cine(9, "Cines Aragonia", "Zaragoza", 41.6366, -0.9025),
                Cine(10, "Cines Trueba", "San Sebastián", 43.3245, -1.9774)
            )
        }

        /**
         * Inicializa los datos en la base de datos Room.
         * Marcado como 'suspend' porque Room no permite inserciones en el hilo principal.
         */
        suspend fun inicializarDatos(dao: PeliculaDao) {
            val peliculas = cargarLista()
            // Insertamos todas las películas usando el DAO
            peliculas.forEach { dao.insert(it) }
        }
    }
}