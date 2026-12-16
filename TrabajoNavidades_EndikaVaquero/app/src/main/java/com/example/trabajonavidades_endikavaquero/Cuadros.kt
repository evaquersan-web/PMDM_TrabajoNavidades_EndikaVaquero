package com.example.trabajonavidades_endikavaquero

data class Cuadros(val id : Int, var titulo : String , val artista : String , var anyo : String , var tecnica : String , var museo : String , var imagen : Any)

val sampleCuadros = listOf(
    Cuadros(1,"El Jardín de las Delicias","El Bosco","1500 - 1505",
        "pintura al óleo y grisalla sobre tablas de madera de roble",
        "El Museo del Prado",R.drawable.jardin_delicias),

    Cuadros(2,"Saturno devorando a sus hijos","Francisco de Goya","1819 - 1823",
        "técnica mixta sobre revestimiento mural trasladado a lienzo","Museo del Prado",R.drawable.saturno),

    Cuadros(3,"El nacimiento de Venus", "Sandro Botricelli","1482 – 1486", "Temple sobre lienzo",
        "Galeria Uffizi",R.drawable.venus),

    Cuadros(4,"AA72", "Zdzisław Beksiński","1972","Óleo sobre tabla de fibra","Museo Histórico de Sanok",R.drawable.aa72),

    Cuadros(5,"Stańczyk","Jan Matejko","1862","Óleo sobre lienzo","Museo Nacional de Varsovia",R.drawable.stanczyk),

    Cuadros(6,"La persistencia de la memoria","Salvador Dalí","1931","Óleo sobre lienzo",
        "Museo de Arte Moderno de Nueva York",R.drawable.dali),

    Cuadros(7,"Impresión, sol naciente","Claude Monet","1872","Óleo sobre lienzo","Museo Marmottan Monet",R.drawable.monet),

    Cuadros(8,"Guernica ","Pablo Picasso","1937","óleo sobre lienzo","Museo Nacional Centro de Arte Reina Sofía",R.drawable.guernica),

    Cuadros(9,"Banquete de monos","David Teniers","1660","Óleo sobre tabla","Museo del Prado", R.drawable.monos)
)