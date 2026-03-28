package com.example.registrodatos

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declaración de vistas
    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var etDepartamento: EditText
    private lateinit var btnAgregar: Button
    private lateinit var listViewNombres: ListView
    private lateinit var tvDetalle: TextView

    // Lista de nombres para el ListView
    private val listaNombres = ArrayList<String>()

    // Mapa para guardar datos completos: clave = nombre
    private val mapaPersonas = HashMap<String, String>()

    // Adaptador para el ListView
    private lateinit var adaptador: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazar vistas con su ID
        etNombre        = findViewById(R.id.etNombre)
        etEdad          = findViewById(R.id.etEdad)
        etDepartamento  = findViewById(R.id.etDepartamento)
        btnAgregar      = findViewById(R.id.btnAgregar)
        listViewNombres = findViewById(R.id.listViewNombres)
        tvDetalle       = findViewById(R.id.tvDetalle)

        // Configurar adaptador del ListView con texto negro
        adaptador = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_1,
            listaNombres
        ) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = super.getView(position, convertView, parent)
                val text = view.findViewById<TextView>(android.R.id.text1)
                text.setTextColor(android.graphics.Color.BLACK)
                return view
            }
        }
        listViewNombres.adapter = adaptador

        // ── BOTÓN AGREGAR ──────────────────────────────────────
        btnAgregar.setOnClickListener {

            val nombre       = etNombre.text.toString().trim()
            val edad         = etEdad.text.toString().trim()
            val departamento = etDepartamento.text.toString().trim()

            // Validar campos vacíos
            if (nombre.isEmpty() || edad.isEmpty() || departamento.isEmpty()) {
                Toast.makeText(this,
                    "⚠️ Por favor completa todos los campos",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar nombre duplicado
            if (mapaPersonas.containsKey(nombre)) {
                Toast.makeText(this,
                    "⚠️ Ese nombre ya fue agregado",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Guardar en el mapa
            val detalle = "Edad: $edad  |  Departamento: $departamento"
            mapaPersonas[nombre] = detalle

            // Agregar nombre a la lista visible
            listaNombres.add(nombre)
            adaptador.notifyDataSetChanged()

            // Limpiar campos
            etNombre.text.clear()
            etEdad.text.clear()
            etDepartamento.text.clear()

            Toast.makeText(this,
                "✅ $nombre agregado correctamente",
                Toast.LENGTH_SHORT).show()
        }

        // ── CLICK EN ITEM DE LA LISTA ──────────────────────────
        listViewNombres.setOnItemClickListener { _, _, position, _ ->

            val nombreSeleccionado = listaNombres[position]
            val detalle = mapaPersonas[nombreSeleccionado]

            // Mostrar detalles en el TextView
            tvDetalle.text = "👤 Nombre: $nombreSeleccionado\n$detalle"
            tvDetalle.setTextColor(getColor(android.R.color.holo_blue_dark))
        }
    }
}