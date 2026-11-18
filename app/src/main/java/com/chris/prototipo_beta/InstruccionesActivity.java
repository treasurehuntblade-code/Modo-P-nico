package com.chris.prototipo_beta;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InstruccionesActivity extends AppCompatActivity {

    public static final String EXTRA_EMERGENCIA = "EMERGENCIA";
    public static final String EXTRA_GRUPO = "GRUPO_EDAD";

    private PasosData.Paso[] pasos;
    private int pasoActual = 0;

    private TextView txtContador;
    private TextView txtPaso;
    private ImageView imgPaso;
    private Button btnAtras;
    private Button btnSiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instrucciones);

        String emergencia = getIntent().getStringExtra(EXTRA_EMERGENCIA);
        String grupo = getIntent().getStringExtra(EXTRA_GRUPO);

        if (emergencia == null) emergencia = "Primeros auxilios";
        if (grupo == null) grupo = "Protocolo general";

        TextView txtTitulo = findViewById(R.id.txtTituloGuia);
        TextView txtSubtitulo = findViewById(R.id.txtSubtituloGrupo);
        txtContador = findViewById(R.id.txtContadorPaso);
        txtPaso = findViewById(R.id.txtContenidoPasos);
        imgPaso = findViewById(R.id.imgPaso);
        btnAtras = findViewById(R.id.btnAtras);
        btnSiguiente = findViewById(R.id.btnSiguiente);

        txtTitulo.setText(emergencia);
        txtSubtitulo.setText("Atención para: " + grupo);

        pasos = PasosData.obtenerPasos(emergencia, grupo);

        ImageButton btnRegresar = findViewById(R.id.btnRegresarInstrucciones);
        btnRegresar.setOnClickListener(v -> finish());

        btnAtras.setOnClickListener(v -> {
            if (pasoActual > 0) {
                pasoActual--;
                mostrarPaso();
            }
        });

        btnSiguiente.setOnClickListener(v -> {
            if (pasoActual < pasos.length - 1) {
                pasoActual++;
                mostrarPaso();
            } else {
                // Último paso: "Terminar" regresa al inicio
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        mostrarPaso();

        Boton911Helper.configurar(findViewById(android.R.id.content));
    }

    private void mostrarPaso() {
        txtContador.setText("Paso " + (pasoActual + 1) + " de " + pasos.length);
        txtPaso.setText(pasos[pasoActual].texto);

        // Atrás se apaga en el primer paso
        boolean hayAnterior = pasoActual > 0;
        btnAtras.setEnabled(hayAnterior);
        btnAtras.setAlpha(hayAnterior ? 1f : 0.4f);

        // En el último paso, Siguiente se convierte en Terminar
        boolean esUltimo = pasoActual == pasos.length - 1;
        btnSiguiente.setText(esUltimo ? "TERMINAR" : "SIGUIENTE");

        // Imagen del paso (si no tiene, se oculta)
        int imagen = pasos[pasoActual].imagen;
        if (imagen != 0) {
            imgPaso.setImageResource(imagen);
            imgPaso.setVisibility(View.VISIBLE);
        } else {
            imgPaso.setVisibility(View.GONE);
        }
    }
}
