package com.example.hamburgueriaz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Set;
import android.net.Uri;
import android.content.Intent;


public class MainActivity extends AppCompatActivity {
    int quantidade = 0;
    public int calcularPreco(boolean bacon, boolean cheddar, boolean queijo, boolean onion) {
        int precoBase = 20;
        int precoFinal = precoBase;

        if (bacon) {
            precoFinal = precoFinal + 2;
        }
        if (cheddar) {
            precoFinal = precoFinal + 2;
        }
        if (queijo) {
            precoFinal = precoFinal + 2;
        }
        if (onion) {
            precoFinal = precoFinal + 3;
        }
        return precoFinal * quantidade;
    }
    public void atualizarPreco(TextView textoPreco,
                               CheckBox checkboxBacon,
                               CheckBox checkboxCheddar,
                               CheckBox checkboxQueijo,
                               CheckBox checkboxOnion) {
        int preco = calcularPreco(
                checkboxBacon.isChecked(),
                checkboxCheddar.isChecked(),
                checkboxQueijo.isChecked(),
                checkboxOnion.isChecked()
        );

        textoPreco.setText("Total: R$ " + preco);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button botaoMais = findViewById(R.id.botao_mais);
        Button botaoMenos = findViewById(R.id.botao_menos);
        Button botaoFinalizar = findViewById(R.id.botao_finalizar);
        TextView textoQuantidade = findViewById(R.id.texto_quantidade);
        TextView textoPreco = findViewById(R.id.texto_preco);
        TextView textoResumo = findViewById(R.id.texto_resumo);
        EditText campoNome = findViewById(R.id.nome_cliente);

        CheckBox checkboxBacon = findViewById(R.id.checkbox_bacon);
        CheckBox checkboxCheddar = findViewById(R.id.checkbox_queijo_cheddar);
        CheckBox checkboxQueijo = findViewById(R.id.checkbox_queijo);
        CheckBox checkboxOnion = findViewById(R.id.checkbox_onion);


        botaoMais.setOnClickListener(v -> {
            quantidade = quantidade +1;
            textoQuantidade.setText(String.valueOf(quantidade));
            atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
        });
        botaoMenos.setOnClickListener(v -> {
            if (quantidade > 0) {
                quantidade = quantidade - 1;
                textoQuantidade.setText(String.valueOf(quantidade));
                atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
            }
        });
        botaoFinalizar.setOnClickListener(v -> {
            String nome = campoNome.getText().toString();
            if (nome.isEmpty()) {
                textoResumo.setText("Digite seu nome antes de finalizar o pedido!");
                return;
            }
            if (quantidade == 0) {
                textoResumo.setText("Escolha pelo menos 1 hamburguer antes de finalizar.");
                return;
            }
            boolean temBacon = checkboxBacon.isChecked();
            boolean temCheddar = checkboxCheddar.isChecked();
            boolean temQueijo = checkboxQueijo.isChecked();
            boolean temOnion = checkboxOnion.isChecked();
            String adicionais = "";
            if (temBacon) {
                adicionais = adicionais + "\n- Bacon";
            }
            if (temCheddar) {
                adicionais = adicionais + "\n- Cheddar";
            }
            if (temQueijo) {
                adicionais = adicionais + "\n- Queijo";
            }
            if (temOnion) {
                adicionais = adicionais + "\n- Onion Rings";
            }
            if (adicionais.equals("")) {
                adicionais = "\n- Nemhum";
            }
            int precoFinal = calcularPreco(temBacon, temCheddar, temQueijo, temOnion);
            String resumo = ("Pedido de: " + nome +
                    "\nQuantidade: " + quantidade +
                    "\nAdicionais: " + adicionais +
                    "\nPreço Final R$: " + precoFinal +
                    "\nObrigado pela preferecia");
            
            textoResumo.setText(resumo);
            Intent intentEmail = new Intent(Intent.ACTION_SENDTO);
            intentEmail.setData(Uri.parse("mailto:"));
            intentEmail.putExtra(Intent.EXTRA_SUBJECT,"pedido de: " + nome);
            intentEmail.putExtra(Intent.EXTRA_TEXT, resumo);
            startActivity(intentEmail);

            campoNome.setText("");
            checkboxBacon.setChecked(false);
            checkboxCheddar.setChecked(false);
            checkboxQueijo.setChecked(false);
            checkboxOnion.setChecked(false);
            quantidade = 0;
            textoQuantidade.setText("0");
            textoPreco.setText("Total: R$ 0");
    
        });
        checkboxBacon.setOnClickListener(v -> {
            atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
        });
        checkboxCheddar.setOnClickListener(v -> {
            atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
        });
        checkboxQueijo.setOnClickListener(v -> {
            atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
        });
        checkboxOnion.setOnClickListener(v -> {
            atualizarPreco(textoPreco, checkboxBacon, checkboxCheddar, checkboxQueijo, checkboxOnion);
        });

    }
}