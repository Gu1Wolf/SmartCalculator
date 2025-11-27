package com.example.smartcalculator

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private val historicoList = mutableListOf<String>() // armazena as últimas 3 contas

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ----- PEGAR ELEMENTOS DO LAYOUT -----
        val inputMap = findViewById<TextInputEditText>(R.id.input_map)
        val inputMpai = findViewById<TextInputEditText>(R.id.input_mpai)
        val btnCalcular = findViewById<MaterialButton>(R.id.btn_calcular)
        val btnLimpar = findViewById<MaterialButton>(R.id.btn_limpar)
        val btnSobre = findViewById<MaterialButton>(R.id.btn_sobre)
        val resultado = findViewById<TextView>(R.id.text_resultado)
        val mensagem = findViewById<TextView>(R.id.text_mensagem)
        val textHistorico = findViewById<TextView>(R.id.text_historico)
        val textHistoricoTitle = findViewById<TextView>(R.id.text_historico_title)

        // ----- ENTER NO TECLADO -----
        inputMap.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                inputMpai.requestFocus()
                true
            } else false
        }

        inputMpai.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                btnCalcular.performClick()
                true
            } else false
        }

        // ----- CLICK DO BOTÃO CALCULAR -----
        btnCalcular.setOnClickListener {
            // Fechar teclado
            currentFocus?.let { view ->
                val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(view.windowToken, 0)
            }

            // Ler e converter os inputs
            val map = parseNota(inputMap.text.toString())
            val mpai = parseNota(inputMpai.text.toString())

            // Validar notas
            if (map.isNaN() || mpai.isNaN() ||
                !validarNota(map) || !validarNota(mpai)
            ) {
                resultado.setTextColor(ContextCompat.getColor(this, R.color.purple_500))
                resultado.text = "⚠️ Preencha todas as notas corretamente (0,0 a 10,0)."
                mensagem.text = ""
                return@setOnClickListener
            }

            // Calcular MAP ponderada
            val mapPonderada = map * 0.3
            val mpaiPonderada = mpai * 0.3

            // Nota necessária na prova final (peso 40%)
            val notaFinalNecessaria = ((6.0 - mapPonderada - mpaiPonderada) / 0.4).coerceIn(0.0, 10.0)

            // Atualizar resultado
            resultado.setTextColor(ContextCompat.getColor(this, R.color.purple_500))
            resultado.text = "🎯 Nota necessária na prova final: %.2f".format(notaFinalNecessaria)

            // Mensagens divertidas
            mensagem.text = when {
                notaFinalNecessaria <= 0.0 -> "🥳 Passou direto! ChatGPT cantou alto hein! 🔥"
                notaFinalNecessaria in 0.01..2.99 -> "🍯 Molezinha, vai de boa!"
                notaFinalNecessaria in 3.0..4.99 -> "💪 Bora estudar um pouquinho, vai dar!"
                notaFinalNecessaria in 5.0..6.99 -> "⚠️ Foco! Ainda dá pra virar o jogo!"
                notaFinalNecessaria in 7.0..10.0 -> "😅 Arrebenta na prova final, guerreiro(a)!"
                else -> "❌ Infelizmente você pegou DP 😭"
            }

            // Atualizar histórico
            val entrada = "MAP: %.2f | MPAI: %.2f | Necessária PR: %.2f".format(map, mpai, notaFinalNecessaria)
            historicoList.add(0, entrada)
            if (historicoList.size > 3) historicoList.removeLast()
            textHistorico.text = historicoList.joinToString("\n")
            textHistoricoTitle.visibility = if (historicoList.isEmpty()) TextView.GONE else TextView.VISIBLE

            // Mostrar botão limpar
            btnLimpar.visibility = MaterialButton.VISIBLE
        }

        // ----- CLICK DO BOTÃO LIMPAR -----
        btnLimpar.setOnClickListener {
            inputMap.text?.clear()
            inputMpai.text?.clear()
            resultado.text = ""
            mensagem.text = ""
            btnLimpar.visibility = MaterialButton.GONE
            inputMap.requestFocus()
        }

        // ----- CLICK DO BOTÃO SOBRE -----
        btnSobre.setOnClickListener {
            val intent = Intent(this, SobreActivity::class.java)
            startActivity(intent)
        }
    }

    // ----- FUNÇÃO PARA TRATAR VÍRGULA / PONTO -----
    private fun parseNota(text: String?): Double {
        if (text.isNullOrBlank()) return Double.NaN
        return text.replace(",", ".").toDoubleOrNull() ?: Double.NaN
    }

    // ----- FUNÇÃO PARA VALIDAR NOTA ENTRE 0 E 10 -----
    private fun validarNota(n: Double): Boolean {
        return n in 0.0..10.0
    }
}
