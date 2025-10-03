package com.gaytan.futbol

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import com.gaytan.futbol.R

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var btnChivas: Button
    private lateinit var btnCruzAzul: Button
    private lateinit var btnToluca: Button
    private lateinit var btnAmerica: Button
    private lateinit var btnPumas: Button
    private lateinit var btnTigres: Button
    private lateinit var btnMonterrey: Button
    private lateinit var btnSantos: Button
    private lateinit var btnPachuca: Button
    private lateinit var btnAtlas: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)
        btnChivas = findViewById(R.id.btnChivas)
        btnCruzAzul = findViewById(R.id.btnCruzAzul)
        btnToluca = findViewById(R.id.btnToluca)
        btnAmerica = findViewById(R.id.btnAmerica)
        btnPumas = findViewById(R.id.btnPumas)
        btnTigres = findViewById(R.id.btnTigres)
        btnMonterrey = findViewById(R.id.btnMonterrey)
        btnSantos = findViewById(R.id.btnSantos)
        btnPachuca = findViewById(R.id.btnPachuca)
        btnAtlas = findViewById(R.id.btnAtlas)

        btnChivas.setOnClickListener {
            tvResult.text = "Muy hombre, eres un crack"
        }

        btnCruzAzul.setOnClickListener {
            tvResult.text = "Más o menos hombre"
        }

        btnToluca.setOnClickListener {
            tvResult.text = "se te voltea aveces"
        }

        btnAmerica.setOnClickListener {
            tvResult.text = "Eres Gey"
        }

        btnPumas.setOnClickListener {
            tvResult.text = "hueles raro pero eres hombre"
        }

        btnTigres.setOnClickListener {
            tvResult.text = "eres fresita pero aun hombre"
        }

        btnMonterrey.setOnClickListener {
            tvResult.text = "Hombre de billete"
        }

        btnSantos.setOnClickListener {
            tvResult.text = "Dices ser hombre"
        }

        btnPachuca.setOnClickListener {
            tvResult.text = "pareces solo hombre"
        }

        btnAtlas.setOnClickListener {
            tvResult.text = "ni hombre ni mujer"
        }
    }
}