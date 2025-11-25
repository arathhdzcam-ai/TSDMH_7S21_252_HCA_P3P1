package mx.tesoem.isc.tsdmh_7s21_252_hca_p3p1;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class PrincipalActivity extends AppCompatActivity {

    private SeekBar seekBarRed, seekBarGreen, seekBarBlue;
    private TextView colorView;
    private SwitchCompat colorSwitch;
    private ConstraintLayout mainLayout; // Changed to ConstraintLayout
    private EditText editTextRedValue, editTextGreenValue, editTextBlueValue;
    private Bundle BundlesavedInstanceState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(BundlesavedInstanceState);
        setContentView(R.layout.activity_principal);

        // 1. Obtener referencias a los elementos de la UI
        seekBarRed = (SeekBar) findViewById(R.id.seekBarRed);
        seekBarGreen = (SeekBar) findViewById(R.id.seekBarGreen);
        seekBarBlue = (SeekBar) findViewById(R.id.seekBarBlue);
        colorView = (TextView) findViewById(R.id.colorView);
        colorSwitch = (SwitchCompat) findViewById(R.id.colorSwitch);
        mainLayout = (ConstraintLayout) findViewById(R.id.mainLayout); // Changed to ConstraintLayout
        editTextRedValue = (EditText) findViewById(R.id.editTextRedValue);
        editTextGreenValue = (EditText) findViewById(R.id.editTextGreenValue);
        editTextBlueValue = (EditText) findViewById(R.id.editTextBlueValue);

        // Inicialmente, el switch está desactivado
        colorSwitch.setChecked(false);
        updateColor();

        // 2. Implementar un Listener para el SwitchCompat
        colorSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateColor(); // Actualiza el color cuando cambia el estado del switch
        });

        // 3. Implementar Listeners para los SeekBars
        SeekBar.OnSeekBarChangeListener seekBarChangeListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Actualizar el EditText correspondiente
                String stringValue = String.valueOf(progress);
                if (seekBar.getId() == R.id.seekBarRed) {
                    editTextRedValue.setText(stringValue);
                } else if (seekBar.getId() == R.id.seekBarGreen) {
                    editTextGreenValue.setText(stringValue);
                } else if (seekBar.getId() == R.id.seekBarBlue) {
                    editTextBlueValue.setText(stringValue);
                }
                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // No es necesario implementar esto
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // No es necesario implementar esto
            }
        };

        seekBarRed.setOnSeekBarChangeListener(seekBarChangeListener);
        seekBarGreen.setOnSeekBarChangeListener(seekBarChangeListener);
        seekBarBlue.setOnSeekBarChangeListener(seekBarChangeListener);

        // 4. Implementar TextWatchers para los EditTexts
        editTextRedValue.addTextChangedListener(new ColorTextWatcher(seekBarRed));
        editTextGreenValue.addTextChangedListener(new ColorTextWatcher(seekBarGreen));
        editTextBlueValue.addTextChangedListener(new ColorTextWatcher(seekBarBlue));

        // 5. Implementar OnClickListeners para los EditTexts
        editTextRedValue.setOnClickListener(new ClearHintOnClickListener());
        editTextGreenValue.setOnClickListener(new ClearHintOnClickListener());
        editTextBlueValue.setOnClickListener(new ClearHintOnClickListener());
    }

    // 6. Clase interna para el TextWatcher
    private class ColorTextWatcher implements TextWatcher {
        private SeekBar seekBar;

        public ColorTextWatcher(SeekBar seekBar) {
            this.seekBar = seekBar;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            // No es necesario implementar esto
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            // No es necesario implementar esto
        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                int decimalValue = Integer.parseInt(s.toString());
                if (decimalValue < 0) {
                    decimalValue = 0;
                    seekBar.setProgress(decimalValue);
                    s.clear();
                    s.append(String.valueOf(decimalValue));
                } else if (decimalValue > 255) {
                    decimalValue = 255;
                    seekBar.setProgress(decimalValue);
                    s.clear();
                    s.append(String.valueOf(decimalValue));
                }
                seekBar.setProgress(decimalValue);
                updateColor();
            } catch (NumberFormatException e) {
                // Ignorar la excepción si el usuario no ha ingresado un número válido
            }
        }
    }

    // 7. Clase interna para el OnClickListener
    private class ClearHintOnClickListener implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            EditText editText = (EditText) v;
            editText.setText("");
        }
    }

    // 8. Modificar el Método updateColor()
    private void updateColor() {
        if (colorSwitch.isChecked()) {
            // Si el switch está activado, usa los valores de las SeekBars
            int red = seekBarRed.getProgress();
            int green = seekBarGreen.getProgress();
            int blue = seekBarBlue.getProgress();

            // Colores más saturados (eliminar el factor blanco)
            int color = Color.rgb(red, green, blue);
            mainLayout.setBackgroundColor(color); // Cambia el fondo del ConstraintLayout
        } else {
            // Si el switch está desactivado, establece el fondo a blanco
            mainLayout.setBackgroundColor(Color.WHITE); // Cambia el fondo del ConstraintLayout
        }
    }
}