package com.chris.prototipo_beta;

/**
 * Pasos de cada emergencia, tomados de la "Guía Paso a Paso Modo Pánico".
 * Se omiten las líneas de "LLAMAR 911" porque el botón fijo de abajo ya cubre eso.
 *
 * Emergencias de la app (deben coincidir con MainActivity):
 *  - Con submenú de edad: Atragantamiento, Ataque cardíaco, Envenenamiento
 *  - Con submenú de zona: Fractura
 *  - Sin submenú: Heridas, Quemadura, Golpe de calor, Ataque de ansiedad,
 *                 Picaduras de insectos, Golpe en la cabeza
 *
 * Cada paso tiene su imagen: new Paso("texto", R.drawable.nombre_imagen)
 * Sin imagen: new Paso("texto")
 */
public class PasosData {

    /** Un paso: texto + imagen (0 = sin imagen). */
    public static class Paso {
        public final String texto;
        public final int imagen;

        public Paso(String texto, int imagen) {
            this.texto = texto;
            this.imagen = imagen;
        }

        public Paso(String texto) {
            this(texto, 0);
        }
    }

    private static final int JOVENES = 0;
    private static final int NINOS = 1;
    private static final int MAYORES = 2;
    private static final int EMBARAZADAS = 3;

    private static int perfil(String grupo) {
        if (grupo.contains("embarazadas")) return EMBARAZADAS;
        if (grupo.contains("Niños")) return NINOS;
        if (grupo.contains("mayores")) return MAYORES;
        return JOVENES;
    }

    /** Atajo para escribir listas de textos. */
    private static String[] t(String... textos) {
        return textos;
    }

    /** Atajo para escribir listas de imágenes. */
    private static int[] r(int... ids) {
        return ids;
    }

    /** Une textos con imágenes (mismo orden). Si falta una imagen, el paso queda sin imagen. */
    private static Paso[] conImagenes(String[] textos, int[] imagenes) {
        Paso[] pasos = new Paso[textos.length];
        for (int i = 0; i < textos.length; i++) {
            int img = (imagenes != null && i < imagenes.length) ? imagenes[i] : 0;
            pasos[i] = new Paso(textos[i], img);
        }
        return pasos;
    }

    /** Elige textos + imágenes según el grupo de edad. */
    private static Paso[] porPerfil(String grupo,
                                    String[] tJoven, int[] iJoven,
                                    String[] tNino, int[] iNino,
                                    String[] tMayor, int[] iMayor,
                                    String[] tEmb, int[] iEmb) {
        switch (perfil(grupo)) {
            case NINOS:
                return conImagenes(tNino, iNino);
            case MAYORES:
                return conImagenes(tMayor, iMayor);
            case EMBARAZADAS:
                return conImagenes(tEmb, iEmb);
            default:
                return conImagenes(tJoven, iJoven);
        }
    }

    public static Paso[] obtenerPasos(String emergencia, String grupo) {
        if (emergencia == null) emergencia = "";
        if (grupo == null) grupo = "";

        switch (emergencia) {
            case "Atragantamiento":
                return atragantamiento(grupo);
            case "Ataque cardíaco":
                return ataqueCardiaco(grupo);
            case "Envenenamiento":
                return envenenamiento(grupo);
            case "Fractura":
                return fractura(grupo);
            case "Heridas":
                return heridas();
            case "Quemadura":
                return quemadura();
            case "Golpe de calor":
                return golpeCalor();
            case "Ataque de ansiedad":
                return ansiedad();
            case "Picaduras de insectos":
                return picaduras();
            case "Golpe en la cabeza":
                return golpeCabeza();
        }

        return new Paso[]{
                new Paso("Las instrucciones de esta emergencia están en preparación.\n\nSi es grave, mantén presionado el botón de 911.")
        };
    }

    // ---------------------------------------------------------------
    // ATRAGANTAMIENTO (submenú de edad)
    // ---------------------------------------------------------------
    private static Paso[] atragantamiento(String grupo) {
        switch (perfil(grupo)) {
            case NINOS:
                return new Paso[]{
                        new Paso("Ponlo boca abajo sobre tu antebrazo, con la cabeza más baja que el cuerpo.", R.drawable.atrag_nino_1),
                        new Paso("Da 5 golpes suaves pero firmes entre los omóplatos.", R.drawable.atrag_nino_2),
                        new Paso("Si no sale, voltéalo boca arriba y da 5 toques suaves en el centro del pecho.", R.drawable.atrag_nino_3),
                        new Paso("Repite hasta que salga. Si pierde el conocimiento, inicia RCP.", R.drawable.atrag_4_todas)
                };
            case EMBARAZADAS:
                return new Paso[]{
                        new Paso("Colócate detrás. No la inclines mucho hacia adelante.", R.drawable.atrag_embarazada_1),
                        new Paso("Da 5 golpes fuertes entre los omóplatos.", R.drawable.atrag_embarazada_2),
                        new Paso("Si sigue igual: no presiones el abdomen, empuja sobre el esternón.", R.drawable.atrag_embarazada_3),
                        new Paso("Repite golpes y compresiones en el pecho.", R.drawable.atrag_4_todas)
                };
            case MAYORES:
                return new Paso[]{
                        new Paso("Colócate detrás e inclínalo suavemente hacia adelante.", R.drawable.atrag_mayor_1),
                        new Paso("Da 5 golpes entre los omóplatos, con menos fuerza que a un adulto joven.", R.drawable.atrag_mayor_2),
                        new Paso("Si sigue igual: 5 compresiones suaves en el abdomen, sin presionar demasiado.", R.drawable.atrag_mayor_3),
                        new Paso("Repite con cuidado.", R.drawable.atrag_4_todas)
                };
            default:
                return new Paso[]{
                        new Paso("Colócate detrás e inclínalo hacia adelante.", R.drawable.atrag_joven_1),
                        new Paso("Da 5 golpes fuertes entre los omóplatos.", R.drawable.atrag_joven_2),
                        new Paso("Si sigue igual: 5 compresiones en el abdomen.", R.drawable.atrag_joven_3),
                        new Paso("Repite golpes y compresiones hasta que expulse el objeto.", R.drawable.atrag_4_todas)
                };
        }
    }

    // ---------------------------------------------------------------
    // ATAQUE CARDÍACO (submenú de edad)
    // ---------------------------------------------------------------
    private static Paso[] ataqueCardiaco(String grupo) {
        return porPerfil(grupo,
                // Jóvenes y adultos
                t("Que se siente y descanse. No debe caminar.",
                        "Afloja su ropa para que respire tranquilo.",
                        "Si deja de responder, inicia RCP.",
                        "No lo dejes solo."),
                r(R.drawable.cardiaco_joven_1,
                        R.drawable.cardiaco_joven_2,
                        R.drawable.cardiaco_joven_3,
                        R.drawable.cardiaco_joven_4),
                // Niños
                t("Manténlo tranquilo y cómodo.",
                        "Si deja de respirar, inicia RCP infantil.",
                        "No le des nada de comer ni de beber."),
                r(R.drawable.cardiaco_nino_1,
                        R.drawable.cardiaco_nino_2,
                        R.drawable.cardiaco_nino_3),
                // Adultos mayores
                t("Siéntalo en una posición cómoda, semirecostado.",
                        "Los síntomas pueden ser distintos: cansancio o mareo, no solo dolor.",
                        "Manténlo abrigado y tranquilo.",
                        "Si deja de respirar, inicia RCP con cuidado."),
                r(R.drawable.cardiaco_mayor_1,
                        R.drawable.cardiaco_mayor_2,
                        R.drawable.cardiaco_mayor_3,
                        R.drawable.cardiaco_mayor_4),
                // Mujeres embarazadas
                t("Siéntala. No la acuestes boca arriba.",
                        "Si pides ayuda, menciona que está embarazada.",
                        "Mantenla tranquila, con respiración lenta.",
                        "Si pierde el pulso, inicia RCP ajustando la posición."),
                r(R.drawable.cardiaco_embarazada_1,
                        R.drawable.cardiaco_embarazada_2,
                        R.drawable.cardiaco_embarazada_3,
                        R.drawable.cardiaco_embarazada_4));
    }

    // ---------------------------------------------------------------
    // ENVENENAMIENTO (submenú de edad)
    // ---------------------------------------------------------------
    private static Paso[] envenenamiento(String grupo) {
        return porPerfil(grupo,
                // Jóvenes y adultos
                t("Aleja a la persona de la sustancia. Si respiró gas o humo, sácala al aire fresco.",
                        "Guarda el envase, la pastilla o la planta para mostrarlo a los paramédicos.",
                        "No le provoques el vómito ni le des leche, agua con sal ni remedios caseros.",
                        "Acuéstala de lado y vigila que respire. Si vomita, que no se ahogue.",
                        "Si no responde y no respira, inicia RCP."),
                r(R.drawable.veneno_joven_1,
                        R.drawable.veneno_joven_2,
                        R.drawable.veneno_joven_3,
                        R.drawable.veneno_joven_4,
                        R.drawable.veneno_joven_5),
                // Niños
                t("Aleja al niño de la sustancia. Si respiró gas o humo, sácalo al aire fresco.",
                        "Guarda el envase, la pastilla o la planta para mostrarlo a los paramédicos.",
                        "No le provoques el vómito ni le des leche, agua con sal ni remedios caseros.",
                        "No esperes a que se sienta mal. Acuéstalo de lado y vigila que respire.",
                        "Si no responde y no respira, inicia RCP infantil."),
                r(R.drawable.veneno_nino_1,
                        R.drawable.veneno_nino_2,
                        R.drawable.veneno_nino_3,
                        R.drawable.veneno_nino_4,
                        R.drawable.veneno_nino_5),
                // Adultos mayores
                t("Aleja a la persona de la sustancia. Si respiró gas o humo, sácala al aire fresco.",
                        "Guarda el envase, la pastilla o la planta para mostrarlo a los paramédicos.",
                        "No le provoques el vómito ni le des leche, agua con sal ni remedios caseros.",
                        "Acuéstala de lado y vigila que respire. Si vomita, que no se ahogue.",
                        "Si no responde y no respira, inicia RCP con cuidado."),
                r(R.drawable.veneno_mayor_1,
                        R.drawable.veneno_mayor_2,
                        R.drawable.veneno_mayor_3,
                        R.drawable.veneno_mayor_4,
                        R.drawable.veneno_mayor_5),
                // Mujeres embarazadas
                t("Aleja a la persona de la sustancia. Si respiró gas o humo, sácala al aire fresco.",
                        "Guarda el envase, la pastilla o la planta para mostrarlo a los paramédicos.",
                        "No le provoques el vómito ni le des leche, agua con sal ni remedios caseros.",
                        "Acuéstala de lado izquierdo y vigila que respire.",
                        "Si no responde y no respira, inicia RCP ajustando la posición."),
                r(R.drawable.veneno_embarazada_1,
                        R.drawable.veneno_embarazada_2,
                        R.drawable.veneno_embarazada_3,
                        R.drawable.veneno_embarazada_4,
                        R.drawable.veneno_embarazada_5));
    }

    // ---------------------------------------------------------------
    // FRACTURA (submenú de zona)
    // El grupo llega como: "Brazo o pierna", "Cabeza, cuello o espalda",
    // "Costillas o cadera" o "Fractura expuesta (con sangre)"
    // ---------------------------------------------------------------
    private static Paso[] fractura(String grupo) {
        if (grupo.contains("expuesta")) {
            return conImagenes(
                    t("No intentes meter el hueso ni enderezar nada.",
                            "Cubre la herida con una tela limpia o gasa.",
                            "Si sangra, presiona con firmeza a los lados del hueso, sin apretar sobre él.",
                            "Inmoviliza la zona sin moverla.",
                            "Mantenlo acostado, abrigado y habla con él para que esté tranquilo."),
                    r(R.drawable.fractura_expuesta_1,
                            R.drawable.fractura_expuesta_2,
                            R.drawable.fractura_expuesta_3,
                            R.drawable.fractura_expuesta_4,
                            R.drawable.fractura_expuesta_5));
        }

        if (grupo.contains("Cabeza")) {
            return conImagenes(
                    t("No lo muevas. Mover el cuello o la espalda puede causar daño grave.",
                            "Pídele que no mueva la cabeza. Sostén su cabeza con tus manos a los lados, en la posición en que está.",
                            "Solo muévelo si hay peligro inmediato (fuego, tráfico) o si deja de respirar.",
                            "Si vomita, giren su cuerpo de lado entre varias personas, moviendo cabeza, cuello y cuerpo juntos.",
                            "Mantenlo abrigado, háblale y no le des de beber ni de comer."),
                    r(R.drawable.fractura_cuello_1,
                            R.drawable.fractura_cuello_2,
                            R.drawable.fractura_cuello_3,
                            R.drawable.fractura_cuello_4,
                            R.drawable.fractura_cuello_5));
        }

        if (grupo.contains("Costillas")) {
            return conImagenes(
                    t("No lo muevas ni lo hagas caminar. Déjalo en la posición más cómoda.",
                            "Costillas: que apoye una prenda doblada sobre la zona y respire despacio. No vendes apretado.",
                            "Cadera: no lo levantes. Pon cobijas o ropa a los lados de su cuerpo para que no se mueva.",
                            "Abrígalo y vigila su respiración.",
                            "No le des de beber ni de comer."),
                    r(R.drawable.fractura_cadera_1,
                            R.drawable.fractura_cadera_2,
                            R.drawable.fractura_cadera_3,
                            R.drawable.fractura_cadera_4,
                            R.drawable.fractura_cadera_5));
        }

        // Brazo o pierna (por defecto)
        return conImagenes(
                t("Aunque diga que “no duele mucho”, no lo pongas de pie ni lo hagas mover: algunas personas aguantan el dolor.",
                        "Si la zona se ve chueca, hinchada o no la puede mover, trátala como fractura.",
                        "Inmoviliza sin enderezar: cabestrillo o tela al pecho en el brazo, algo rígido a ambos lados en la pierna.",
                        "Quita anillos, relojes o pulseras antes de que se hinche.",
                        "Llévalo al médico."),
                r(R.drawable.fractura_brazo_1,
                        R.drawable.fractura_brazo_2,
                        R.drawable.fractura_brazo_3,
                        R.drawable.fractura_brazo_4,
                        R.drawable.fractura_brazo_5));
    }

    // ---------------------------------------------------------------
    // HERIDAS (hemorragia)
    // ---------------------------------------------------------------
    private static Paso[] heridas() {
        return conImagenes(
                t("Pon una tela gruesa sobre la herida y presiona con firmeza.",
                        "Si se empapa, pon otra encima. No quites la primera.",
                        "Eleva la zona por encima del corazón.",
                        "Sigue presionando mientras llega la ayuda."),
                r(R.drawable.heridas_1,
                        R.drawable.heridas_2,
                        R.drawable.heridas_3,
                        R.drawable.heridas_4));
    }

    // ---------------------------------------------------------------
    // QUEMADURA
    // ---------------------------------------------------------------
    private static Paso[] quemadura() {
        return conImagenes(
                t("Pon agua corriente fresca, no helada, durante 10 a 20 minutos.",
                        "Nunca uses hielo, mantequilla, cremas ni remedios caseros.",
                        "Quita la ropa alrededor, pero no la que esté pegada.",
                        "Cubre con tela limpia y suelta.",
                        "Si es grande, en la cara o en un niño pequeño, busca atención médica."),
                r(R.drawable.quemadura_1,
                        R.drawable.quemadura_2,
                        R.drawable.quemadura_3,
                        R.drawable.quemadura_4,
                        R.drawable.quemadura_5));
    }

    // ---------------------------------------------------------------
    // GOLPE DE CALOR
    // ---------------------------------------------------------------
    private static Paso[] golpeCalor() {
        return conImagenes(
                t("Llévalo a la sombra y a un lugar fresco.",
                        "Quítale la ropa innecesaria o ajustada.",
                        "Pon paños frescos en cuello, axilas e ingles.",
                        "Si está consciente, dale agua fresca a sorbos pequeños."),
                r(R.drawable.calor_1,
                        R.drawable.calor_2,
                        R.drawable.calor_3,
                        R.drawable.calor_4));
    }

    // ---------------------------------------------------------------
    // ATAQUE DE ANSIEDAD (texto propio, pendiente de revisión)
    // ---------------------------------------------------------------
    private static Paso[] ansiedad() {
        return conImagenes(
                t("Llévalo a un lugar tranquilo y siéntalo.",
                        "Háblale con calma y voz suave: “Estoy contigo. Esto va a pasar”.",
                        "Respira junto con él: inhala 4 segundos y suelta el aire 6 segundos.",
                        "Pídele que nombre 5 cosas que ve a su alrededor.",
                        "Si tiene dolor fuerte en el pecho o no mejora, trátalo como un ataque cardíaco."),
                r(R.drawable.ansiedad_1,
                        R.drawable.ansiedad_2,
                        R.drawable.ansiedad_3,
                        R.drawable.ansiedad_4,
                        R.drawable.ansiedad_5));
    }

    // ---------------------------------------------------------------
    // PICADURAS DE INSECTOS (texto propio, pendiente de revisión)
    // ---------------------------------------------------------------
    private static Paso[] picaduras() {
        return conImagenes(
                t("Aléjate del insecto. Si fue alacrán o araña, mantén quieta a la persona y pide ayuda de inmediato.",
                        "Si quedó el aguijón, sácalo raspando con una tarjeta. No uses pinzas.",
                        "Lava la zona con agua y jabón.",
                        "Pon hielo envuelto en un paño para bajar la hinchazón.",
                        "Si se hincha la cara o los labios, o le cuesta respirar, pide ayuda de inmediato."),
                r(R.drawable.picadura_1,
                        R.drawable.picadura_2,
                        R.drawable.picadura_3,
                        R.drawable.picadura_4,
                        R.drawable.picadura_5));
    }

    // ---------------------------------------------------------------
    // GOLPE EN LA CABEZA
    // ---------------------------------------------------------------
    private static Paso[] golpeCabeza() {
        return conImagenes(
                t("Pon hielo envuelto en tela sobre la zona golpeada.",
                        "Obsérvalo durante 24 horas y no lo dejes solo las primeras horas.",
                        "Si vomita, se confunde, pierde la memoria, se pone muy somnoliento o tiene dolor fuerte, pide ayuda de inmediato.",
                        "Si es adulto mayor, niño pequeño o toma anticoagulantes, pide ayuda aunque se vea bien."),
                r(R.drawable.cabeza_1,
                        R.drawable.cabeza_2,
                        R.drawable.cabeza_3,
                        R.drawable.cabeza_4));
    }
}