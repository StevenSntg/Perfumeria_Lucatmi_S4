package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.entities.Product
import pe.edu.untels.perfumeria_lucatmi.ui.adapters.ProductListAdapter

class CatalogActivity : AppCompatActivity() {

    // Referencias a controles de entrada
    private lateinit var editTextSearch: EditText

    // Referencias a Buttons
    private lateinit var buttonSearch: Button
    private lateinit var buttonApplyFilters: Button
    private lateinit var buttonClearFilters: Button

    // Referencias a CheckBoxes
    private lateinit var checkBoxMen: CheckBox
    private lateinit var checkBoxWomen: CheckBox
    private lateinit var checkBoxUnisex: CheckBox

    // Referencias a RadioGroup y RadioButtons
    private lateinit var radioGroupCategory: RadioGroup
    private lateinit var radioButtonAll: RadioButton
    private lateinit var radioButtonFloral: RadioButton
    private lateinit var radioButtonWoody: RadioButton
    private lateinit var radioButtonFresh: RadioButton
    private lateinit var radioButtonOriental: RadioButton

    // TextView para resultados
    private lateinit var textViewResults: TextView

    // ListView y Adapter
    private lateinit var listViewProducts: ListView
    private lateinit var adapter: ProductListAdapter
    private var allProducts: List<Product> = listOf()
    private var filteredProducts: List<Product> = listOf()

    companion object {
        private const val TAG = "CatalogActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_catalog)

        // Obtener referencias a los controles
        inicializarReferencias()

        // Cargar datos de ejemplo
        cargarProductos()

        // Configurar eventos de clic
        configurarEventos()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Activity visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Activity en primer plano")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Activity pausado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Activity detenido")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - Activity destruido")
    }

    private fun inicializarReferencias() {
        // Control de entrada
        editTextSearch = findViewById(R.id.editTextSearch)

        // Buttons
        buttonSearch = findViewById(R.id.buttonSearch)
        buttonApplyFilters = findViewById(R.id.buttonApplyFilters)
        buttonClearFilters = findViewById(R.id.buttonClearFilters)

        // CheckBoxes
        checkBoxMen = findViewById(R.id.checkBoxMen)
        checkBoxWomen = findViewById(R.id.checkBoxWomen)
        checkBoxUnisex = findViewById(R.id.checkBoxUnisex)

        // RadioGroup y RadioButtons
        radioGroupCategory = findViewById(R.id.radioGroupCategory)
        radioButtonAll = findViewById(R.id.radioButtonAll)
        radioButtonFloral = findViewById(R.id.radioButtonFloral)
        radioButtonWoody = findViewById(R.id.radioButtonWoody)
        radioButtonFresh = findViewById(R.id.radioButtonFresh)
        radioButtonOriental = findViewById(R.id.radioButtonOriental)

        // TextView resultados
        textViewResults = findViewById(R.id.textViewResults)

        // ListView
        listViewProducts = findViewById(R.id.listViewProducts)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun cargarProductos() {
        // Datos de ejemplo de productos
        allProducts = listOf(
            Product(1, "Chanel N°5", "Floral", 450.00, "Mujer", "Perfume clásico y elegante"),
            Product(2, "Dior Sauvage", "Fresco", 380.00, "Hombre", "Fragancia masculina intensa"),
            Product(3, "Tom Ford Black Orchid", "Oriental", 520.00, "Unisex", "Aroma lujoso y místico"),
            Product(4, "Paco Rabanne 1 Million", "Amaderado", 350.00, "Hombre", "Fragancia vibrante y seductora"),
            Product(5, "Lancôme La Vie Est Belle", "Floral", 420.00, "Mujer", "Esencia de felicidad"),
            Product(6, "Giorgio Armani Acqua di Giò", "Fresco", 390.00, "Hombre", "Frescura marina"),
            Product(7, "YSL Black Opium", "Oriental", 480.00, "Mujer", "Fragancia adictiva"),
            Product(8, "Carolina Herrera 212", "Floral", 340.00, "Mujer", "Aroma urbano y moderno"),
            Product(9, "Hugo Boss Bottled", "Amaderado", 320.00, "Hombre", "Elegancia masculina"),
            Product(10, "Versace Eros", "Fresco", 410.00, "Unisex", "Pasión mediterránea")
        )

        filteredProducts = allProducts

        // Configurar adapter
        adapter = ProductListAdapter(this, filteredProducts)
        listViewProducts.adapter = adapter

        // Actualizar contador
        actualizarContador()
    }

    private fun configurarEventos() {
        // Evento Click en Button Buscar
        buttonSearch.setOnClickListener {
            Log.d(TAG, "Click en Button Buscar")
            realizarBusqueda()
        }

        // Evento Click en Button Aplicar Filtros
        buttonApplyFilters.setOnClickListener {
            Log.d(TAG, "Click en Button Aplicar Filtros")
            aplicarFiltros()
        }

        // Evento Click en Button Limpiar Filtros
        buttonClearFilters.setOnClickListener {
            Log.d(TAG, "Click en Button Limpiar Filtros")
            limpiarFiltros()
        }

        // Eventos Click en CheckBoxes
        checkBoxMen.setOnClickListener {
            Log.d(TAG, "CheckBox Hombre: ${checkBoxMen.isChecked}")
            mostrarEstadoCheckBoxes()
        }

        checkBoxWomen.setOnClickListener {
            Log.d(TAG, "CheckBox Mujer: ${checkBoxWomen.isChecked}")
            mostrarEstadoCheckBoxes()
        }

        checkBoxUnisex.setOnClickListener {
            Log.d(TAG, "CheckBox Unisex: ${checkBoxUnisex.isChecked}")
            mostrarEstadoCheckBoxes()
        }

        // Evento cambio en RadioGroup
        radioGroupCategory.setOnCheckedChangeListener { group, checkedId ->
            val selectedRadio = findViewById<RadioButton>(checkedId)
            Log.d(TAG, "RadioButton seleccionado: ${selectedRadio.text}")
            Toast.makeText(
                this,
                "Categoría seleccionada: ${selectedRadio.text}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Evento Click en item de ListView
        listViewProducts.setOnItemClickListener { parent, view, position, id ->
            val selectedProduct = filteredProducts[position]
            Log.d(TAG, "Click en producto: ${selectedProduct.name}")

            // Intent explícito para navegar a ProductDetailActivity
            navegarADetalle(selectedProduct)
        }
    }

    private fun realizarBusqueda() {
        val searchText = editTextSearch.text.toString().trim()

        if (searchText.isEmpty()) {
            filteredProducts = allProducts
        } else {
            filteredProducts = allProducts.filter {
                it.name.contains(searchText, ignoreCase = true) ||
                it.description.contains(searchText, ignoreCase = true)
            }
        }

        adapter.updateProducts(filteredProducts)
        actualizarContador()

        Log.d(TAG, "Búsqueda: $searchText - ${filteredProducts.size} resultados")
        Toast.makeText(this, "${filteredProducts.size} productos encontrados", Toast.LENGTH_SHORT).show()
    }

    private fun aplicarFiltros() {
        val filtrosSeleccionados = obtenerFiltrosCheckBox()
        val categoriaSeleccionada = obtenerCategoriaSeleccionada()

        filteredProducts = allProducts.filter { product ->
            // Filtrar por tipo (CheckBoxes)
            val matchesTipo = if (filtrosSeleccionados.isEmpty()) {
                true
            } else {
                product.type in filtrosSeleccionados
            }

            // Filtrar por categoría (RadioButtons)
            val matchesCategoria = if (categoriaSeleccionada == "Todos") {
                true
            } else {
                product.category == categoriaSeleccionada
            }

            matchesTipo && matchesCategoria
        }

        adapter.updateProducts(filteredProducts)
        actualizarContador()

        Log.d(TAG, "Filtros aplicados - ${filteredProducts.size} resultados")
        Toast.makeText(this, "Filtros aplicados: ${filteredProducts.size} productos", Toast.LENGTH_SHORT).show()
    }

    private fun limpiarFiltros() {
        // Limpiar EditText
        editTextSearch.text.clear()

        // Desmarcar CheckBoxes
        checkBoxMen.isChecked = false
        checkBoxWomen.isChecked = false
        checkBoxUnisex.isChecked = false

        // Seleccionar RadioButton "Todos"
        radioButtonAll.isChecked = true

        // Mostrar todos los productos
        filteredProducts = allProducts
        adapter.updateProducts(filteredProducts)
        actualizarContador()

        Log.d(TAG, "Filtros limpiados")
        Toast.makeText(this, "Mostrando todos los productos", Toast.LENGTH_SHORT).show()
    }

    private fun actualizarContador() {
        textViewResults.text = "${filteredProducts.size} productos encontrados"
    }

    private fun navegarADetalle(product: Product) {
        // Intent explícito con datos del producto
        val intent = Intent(this, ProductDetailActivity::class.java)

        // Pasar datos mediante extras
        intent.putExtra("PRODUCT_ID", product.id)
        intent.putExtra("PRODUCT_NAME", product.name)
        intent.putExtra("PRODUCT_CATEGORY", product.category)
        intent.putExtra("PRODUCT_PRICE", product.price)
        intent.putExtra("PRODUCT_TYPE", product.type)
        intent.putExtra("PRODUCT_DESCRIPTION", product.description)

        startActivity(intent)
    }

    private fun mostrarEstadoCheckBoxes() {
        val filtros = obtenerFiltrosCheckBox()

        val mensaje = if (filtros.isNotEmpty()) {
            "Filtros activos: ${filtros.joinToString(", ")}"
        } else {
            "Ningún filtro de tipo seleccionado"
        }

        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    private fun obtenerFiltrosCheckBox(): List<String> {
        val filtros = mutableListOf<String>()

        if (checkBoxMen.isChecked) {
            filtros.add("Hombre")
        }

        if (checkBoxWomen.isChecked) {
            filtros.add("Mujer")
        }

        if (checkBoxUnisex.isChecked) {
            filtros.add("Unisex")
        }

        return filtros
    }

    private fun obtenerCategoriaSeleccionada(): String {
        val selectedId = radioGroupCategory.checkedRadioButtonId
        val selectedRadio = findViewById<RadioButton>(selectedId)
        return selectedRadio.text.toString()
    }
}
