package android.larissa.bueno.calculodemedia;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText nota1, nota2, nota3, nota4, numerodefaltas;
    private Button btnCalcular;
    private TextView resultado, medianotas;
    private ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initComponentes();

        btnCalcular.setOnClickListener(view -> {
            if (validaCampos()) {
                calcularMedia();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initComponentes() {
        nota1 = findViewById(R.id.nota1);
        nota2 = findViewById(R.id.nota2);
        nota3 = findViewById(R.id.nota3);
        nota4 = findViewById(R.id.nota4);
        numerodefaltas = findViewById(R.id.numerodefaltas);
        btnCalcular = findViewById(R.id.btn_calcular);
        resultado = findViewById(R.id.resultado);
        medianotas = findViewById(R.id.medianotas);
    }

    private boolean validaCampos() {
        boolean valido = true;

        if (TextUtils.isEmpty(nota1.getText())) {
            nota1.setError("Este campo não pode estar vazio.");
            valido = false;
        }
        if (TextUtils.isEmpty(nota2.getText())) {
            nota2.setError("Este campo não pode estar vazio.");
            valido = false;
        }
        if (TextUtils.isEmpty(nota3.getText())) {
            nota3.setError("Este campo não pode estar vazio.");
            valido = false;
        }
        if (TextUtils.isEmpty(nota4.getText())) {
            nota4.setError("Este campo não pode estar vazio.");
            valido = false;
        }
        if (TextUtils.isEmpty(numerodefaltas.getText())) {
            numerodefaltas.setError("Este campo não pode estar vazio.");
            valido = false;
        }

        return valido;
    }

    private void calcularMedia() {
        double n1 = Double.parseDouble(nota1.getText().toString());
        double n2 = Double.parseDouble(nota2.getText().toString());
        double n3 = Double.parseDouble(nota3.getText().toString());
        double n4 = Double.parseDouble(nota4.getText().toString());
        double media = (n1 + n2 + n3 + n4) / 4;
        double faltas = Double.parseDouble(numerodefaltas.getText().toString());

        medianotas.setText(String.format("Média: %.2f", media));

        if (media >= 7) {
            if (faltas <= 20) {
                resultado.setTextColor(Color.parseColor("#437845"));
                resultado.setText("Aluno aprovado com média: " + media);
            } else {
                resultado.setTextColor(Color.parseColor("#F44336"));
                resultado.setText("Aluno reprovado por faltas: " + faltas);
            }
        } else {
            resultado.setTextColor(Color.parseColor("#F44336"));
            resultado.setText("Aluno reprovado com média: " + media);
        }
    }
}
