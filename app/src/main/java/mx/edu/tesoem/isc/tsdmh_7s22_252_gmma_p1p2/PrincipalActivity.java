package mx.edu.tesoem.isc.tsdmh_7s22_252_gmma_p1p2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class PrincipalActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView textResultado;
    Button btnSuma, btnResta, btnMulti, btnDiv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        textResultado = findViewById(R.id.textResultado);
        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnMulti = findViewById(R.id.btnMulti);
        btnDiv = findViewById(R.id.btnDiv);

        btnSuma.setOnClickListener(v -> calcular("+"));
        btnResta.setOnClickListener(v -> calcular("-"));
        btnMulti.setOnClickListener(v -> calcular("*"));
        btnDiv.setOnClickListener(v -> calcular("/"));
    }

    private void calcular(String operacion) {
        try {
            double n1 = Double.parseDouble(num1.getText().toString());
            double n2 = Double.parseDouble(num2.getText().toString());
            double resultado = 0;

            switch (operacion) {
                case "+": resultado = n1 + n2; break;
                case "-": resultado = n1 - n2; break;
                case "*": resultado = n1 * n2; break;
                case "/": resultado = (n2 != 0) ? n1 / n2 : Double.NaN; break;
            }
            textResultado.setText("Resultado: " + resultado);
        } catch (Exception e) {
            textResultado.setText("Error: completa ambos números");
        }
    }
}
