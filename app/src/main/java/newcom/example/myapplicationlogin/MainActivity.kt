package newcom.example.myapplicationlogin

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.util.TypedValue
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable

class MainActivity : Activity() {

    // ZONA DE PROPIEDADES
    private lateinit var userRepository: UserRepository

    private fun dp(value: Int): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()
    }

    private fun fondoRedondeado(
        colorFondo: Int,
        colorBorde: Int,
        radio: Int,
        anchoBorde: Int = 1
    ): GradientDrawable {
        val shape = GradientDrawable()
        shape.shape = GradientDrawable.RECTANGLE
        shape.setColor(colorFondo)
        shape.cornerRadius = dp(radio).toFloat()
        shape.setStroke(dp(anchoBorde), colorBorde)
        return shape
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa el repositorio con el contexto de la pantalla
        userRepository = UserRepository(this)

        // ══════════════════════════════════════════
        //  PALETA DE COLORES
        // ══════════════════════════════════════════
        val colorFondo           = Color.parseColor("#F0F4F8")
        val colorTarjeta         = Color.parseColor("#FFFFFF")
        val colorBordeTarjeta    = Color.parseColor("#C8D6E5")
        val colorCampo           = Color.parseColor("#EEF2F7")
        val colorBordeCampo      = Color.parseColor("#C8D6E5")
        val colorHint            = Color.parseColor("#9AAFC4")
        val colorTexto           = Color.parseColor("#1A2E44")
        val colorBoton           = Color.parseColor("#F5A623")
        val colorBotonPresionado = Color.parseColor("#D4891C")
        val colorBotonTexto      = Color.parseColor("#FFFFFF")
        val colorResultado       = Color.parseColor("#4A90D9")
        val colorError           = Color.parseColor("#E05555")

        // ══════════════════════════════════════════
        //  CONTENEDOR EXTERNO
        // ══════════════════════════════════════════
        val pantalla = LinearLayout(this)
        pantalla.orientation = LinearLayout.VERTICAL
        pantalla.gravity = Gravity.CENTER
        pantalla.setBackgroundColor(colorFondo)
        pantalla.setPadding(dp(24), dp(24), dp(24), dp(24))

        // ══════════════════════════════════════════
        //  TARJETA CENTRAL
        // ══════════════════════════════════════════
        val tarjeta = LinearLayout(this)
        tarjeta.orientation = LinearLayout.VERTICAL
        tarjeta.gravity = Gravity.CENTER_HORIZONTAL
        tarjeta.setPadding(dp(32), dp(40), dp(32), dp(40))
        tarjeta.background = fondoRedondeado(
            colorFondo  = colorTarjeta,
            colorBorde  = colorBordeTarjeta,
            radio       = 20,
            anchoBorde  = 2
        )
        val paramsTarjeta = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        tarjeta.layoutParams = paramsTarjeta

        // ══════════════════════════════════════════
        //  TÍTULO
        // ══════════════════════════════════════════
        val titulo = TextView(this)
        titulo.text = "Inicio de sesión"
        titulo.textSize = 26f
        titulo.setTextColor(colorTexto)
        titulo.setTypeface(null, android.graphics.Typeface.BOLD)
        val paramsTitulo = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        paramsTitulo.bottomMargin = dp(32)
        titulo.layoutParams = paramsTitulo

        // ══════════════════════════════════════════
        //  CAMPO USUARIO
        // ══════════════════════════════════════════
        val txtUsuario = EditText(this)
        txtUsuario.hint = "Usuario"
        txtUsuario.setHintTextColor(colorHint)
        txtUsuario.setTextColor(colorTexto)
        txtUsuario.textSize = 16f
        txtUsuario.setPadding(dp(16), dp(14), dp(16), dp(14))
        txtUsuario.inputType = InputType.TYPE_CLASS_TEXT
        txtUsuario.background = fondoRedondeado(
            colorFondo = colorCampo,
            colorBorde = colorBordeCampo,
            radio      = 10
        )
        val paramsUsuario = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        paramsUsuario.bottomMargin = dp(16)
        txtUsuario.layoutParams = paramsUsuario

        // ══════════════════════════════════════════
        //  CAMPO CONTRASEÑA
        // ══════════════════════════════════════════
        val txtPassword = EditText(this)
        txtPassword.hint = "Contraseña"
        txtPassword.setHintTextColor(colorHint)
        txtPassword.setTextColor(colorTexto)
        txtPassword.textSize = 16f
        txtPassword.setPadding(dp(16), dp(14), dp(16), dp(14))
        txtPassword.inputType =
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        txtPassword.background = fondoRedondeado(
            colorFondo = colorCampo,
            colorBorde = colorBordeCampo,
            radio      = 10
        )
        val paramsPassword = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        paramsPassword.bottomMargin = dp(24)
        txtPassword.layoutParams = paramsPassword

        // ══════════════════════════════════════════
        //  BOTÓN INGRESAR
        // ══════════════════════════════════════════
        val btnIngresar = Button(this)
        btnIngresar.text = "Ingresar"
        btnIngresar.setTextColor(colorBotonTexto)
        btnIngresar.textSize = 17f
        btnIngresar.setTypeface(null, android.graphics.Typeface.BOLD)
        btnIngresar.setPadding(dp(16), dp(0), dp(16), dp(0))
        val fondoNormal = fondoRedondeado(
            colorFondo = colorBoton,
            colorBorde = colorBoton,
            radio      = 10
        )
        val fondoPresionado = fondoRedondeado(
            colorFondo = colorBotonPresionado,
            colorBorde = colorBotonPresionado,
            radio      = 10
        )
        val estadosBoton = StateListDrawable()
        estadosBoton.addState(intArrayOf(android.R.attr.state_pressed), fondoPresionado)
        estadosBoton.addState(intArrayOf(), fondoNormal)
        btnIngresar.background = estadosBoton
        val paramsBoton = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            dp(52)
        )
        paramsBoton.bottomMargin = dp(24)
        btnIngresar.layoutParams = paramsBoton

        // ══════════════════════════════════════════
        //  MENSAJE DE RESULTADO
        // ══════════════════════════════════════════
        val lblResultado = TextView(this)
        lblResultado.text = ""
        lblResultado.textSize = 16f
        lblResultado.setTextColor(colorResultado)
        lblResultado.gravity = Gravity.CENTER
        lblResultado.setTypeface(null, android.graphics.Typeface.ITALIC)
        val paramsResultado = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        lblResultado.layoutParams = paramsResultado

        // ══════════════════════════════════════════
        //  EVENTO DEL BOTÓN
        // ══════════════════════════════════════════
        btnIngresar.setOnClickListener {

            val usuario  = txtUsuario.text.toString().trim()
            val password = txtPassword.text.toString().trim()

            when {
                // Campos vacíos
                usuario.isEmpty() || password.isEmpty() -> {
                    lblResultado.text = "Por favor completa todos los campos"
                    lblResultado.setTextColor(colorBoton)
                    lblResultado.setTypeface(null, android.graphics.Typeface.NORMAL)
                }

                // Consulta el JSON
                else -> {
                    val userEncontrado = userRepository.validarLogin(usuario, password)

                    if (userEncontrado != null) {
                        lblResultado.text = "✓  Bienvenido, ${userEncontrado.nombre}"
                        lblResultado.setTextColor(colorResultado)
                        lblResultado.setTypeface(null, android.graphics.Typeface.BOLD)
                    } else {
                        lblResultado.text = "✗  Usuario o contraseña incorrectos"
                        lblResultado.setTextColor(colorError)
                        lblResultado.setTypeface(null, android.graphics.Typeface.NORMAL)
                    }
                }
            }
        }

        // ══════════════════════════════════════════
        //  ENSAMBLADO
        // ══════════════════════════════════════════
        tarjeta.addView(titulo)
        tarjeta.addView(txtUsuario)
        tarjeta.addView(txtPassword)
        tarjeta.addView(btnIngresar)
        tarjeta.addView(lblResultado)

        pantalla.addView(tarjeta)
        setContentView(pantalla)
    }
}