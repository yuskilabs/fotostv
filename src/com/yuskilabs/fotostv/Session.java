package com.yuskilabs.fotostv;

import java.util.List;

/** Datos que pasa el explorador de álbumes al reproductor (misma app, mismo proceso). */
class Session {
    static List<Item> items;
    static String order = "random";   // random | asc | desc | keep
    static boolean manual;            // true = visor: se mueve con las flechas y no avanza solo
    static String startKey;           // foto por la que empezar (visor)
    static boolean guest;             // el pase es de un álbum temporal de invitado
    static String guestId;            // cuál (para cerrar el pase cuando caduque)
    static volatile long autoClosedAt;    // cuándo (para distinguir la vuelta al cerrarse de abrir la app de verdad)
    static volatile boolean autoClosed;  // el pase lo cerró el temporizador o «Cerrar pase»: el inicio automático no lo reabre hasta que se abra la app
    /** Marca que el pase se cerró solo y lo guarda en disco, para que no se pierda si Android mata el proceso. */
    static void markClosed(android.content.Context c) {
        autoClosed = true; autoClosedAt = System.currentTimeMillis();
        try { Prefs.meta(c).edit().putLong("autoClosedAt", autoClosedAt).commit(); } catch (Throwable ignored) { }
    }
    static void clearClosed(android.content.Context c) {
        autoClosed = false;
        try { Prefs.meta(c).edit().putLong("autoClosedAt", 0).commit(); } catch (Throwable ignored) { }
    }
    static volatile boolean playerOn;  // hay un pase abierto (el inicio automático no debe tapar un pase manual)
    static int music;                 // 0 = según los ajustes, 1 = con música aunque esté desactivada (menú «Pase con música»)
    static String musicUrl;           // emisora propia del álbum del pase (función extra «Música por álbum»); null = la de Ajustes
    static String gotoUrl, gotoKey;   // «Ir al álbum» desde la ficha: álbum y foto donde abrir el explorador
    static List<Item> placeItems;     // fotos de un lugar/zona para el mosaico de lugar
    static java.util.HashSet<String> mapScope;   // «Mapa» de un álbum: solo las fotos de ese álbum (se lee y se borra al abrir Lugares)
    static String mapTitle;
    static String placeTitle;         // nombre del lugar
    static String searchQuery;        // el mosaico viene de «Buscar»: búsqueda (para guardarlo como álbum virtual)
    static String lastKey;            // última foto vista, para volver al mosaico en ella
}
