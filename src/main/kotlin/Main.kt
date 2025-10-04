import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

enum class ThemeMode { System, Light, Dark }
enum class Language { DE, EN, ES }

data class Strings(
    val settings: String,
    val active: String,
    val inactive: String,
    val notificationsOn: String,
    val notificationsOff: String,
    val fontSize: String,
    val theme: String,
    val language: String,
    val livePreview: String,
    val appActive: String,
    val appInactive: String,
    val themeSystem: String,
    val themeLight: String,
    val themeDark: String,
    val hello: String
)

fun strings(lang: Language) = when (lang) {
    Language.DE -> Strings(
        settings = "Einstellungen",
        active = "Aktiv",
        inactive = "Inaktiv",
        notificationsOn = "Benachrichtigungen an",
        notificationsOff = "Benachrichtigungen aus",
        fontSize = "Schriftgröße",
        theme = "Theme",
        language = "Sprache",
        livePreview = "Live‑Vorschau",
        appActive = "App ist aktiv",
        appInactive = "App ist inaktiv",
        themeSystem = "System",
        themeLight = "Hell",
        themeDark = "Dunkel",
        hello = "Hallo"
    )
    Language.EN -> Strings(
        settings = "Settings",
        active = "Enabled",
        inactive = "Disabled",
        notificationsOn = "Notifications on",
        notificationsOff = "Notifications off",
        fontSize = "Font size",
        theme = "Theme",
        language = "Language",
        livePreview = "Live Preview",
        appActive = "App is enabled",
        appInactive = "App is disabled",
        themeSystem = "System",
        themeLight = "Light",
        themeDark = "Dark",
        hello = "Hello"
    )
    Language.ES -> Strings(
        settings = "Ajustes",
        active = "Activo",
        inactive = "Inactivo",
        notificationsOn = "Notificaciones activadas",
        notificationsOff = "Notificaciones desactivadas",
        fontSize = "Tamaño de fuente",
        theme = "Tema",
        language = "Idioma",
        livePreview = "Vista previa",
        appActive = "La app está activa",
        appInactive = "La app está inactiva",
        themeSystem = "Sistema",
        themeLight = "Claro",
        themeDark = "Oscuro",
        hello = "Hola"
    )
}

@Composable
fun CheckboxDemo(checked: Boolean, onCheckedChange: (Boolean) -> Unit, labelOn: String, labelOff: String) {
    Row {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(if (checked) labelOn else labelOff)
    }
}

@Composable
fun SwitchDemo(checked: Boolean, onCheckedChange: (Boolean) -> Unit, enabled: Boolean, labelOn: String, labelOff: String) {
    Row {
        Switch(checked = checked, onCheckedChange = onCheckedChange, enabled = enabled)
        Text(if (checked) labelOn else labelOff)
    }
}

@Composable
fun SliderDemo(value: Float, onValueChange: (Float) -> Unit, enabled: Boolean, label: String) {
    Column {
        Text("$label: ${(value * 100).toInt()}%")
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0.75f..1.5f,
            enabled = enabled
        )
    }
}

@Composable
fun ThemeSelector(selected: ThemeMode, onSelect: (ThemeMode) -> Unit, enabled: Boolean, s: Strings) {
    Column {
        Text(s.theme)
        listOf(
            ThemeMode.System to s.themeSystem,
            ThemeMode.Light to s.themeLight,
            ThemeMode.Dark to s.themeDark
        ).forEach { (mode, label) ->
            Row {
                RadioButton(
                    selected = (mode == selected),
                    onClick = { if (enabled) onSelect(mode) },
                    enabled = enabled
                )
                Text(label)
            }
        }
    }
}

@Composable
fun LanguageSelector(selected: Language, onSelect: (Language) -> Unit, enabled: Boolean, s: Strings) {
    Column {
        Text(s.language)
        listOf(Language.DE, Language.EN, Language.ES).forEach { lang ->
            Row {
                RadioButton(
                    selected = (lang == selected),
                    onClick = { if (enabled) onSelect(lang) },
                    enabled = enabled
                )
                Text(lang.name)
            }
        }
    }
}

@Composable
fun SettingsPanel() {
    var enabled by remember { mutableStateOf(true) }        // Master-Schalter (immer bedienbar)
    var notifications by remember { mutableStateOf(false) }
    var fontScale by remember { mutableStateOf(1.0f) }
    var theme by remember { mutableStateOf(ThemeMode.System) }
    var language by remember { mutableStateOf(Language.DE) }

    val s = strings(language)

    Column(Modifier.padding(16.dp)) {
        Text(s.settings, style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))

        // Master-Checkbox bleibt bedienbar
        CheckboxDemo(
            checked = enabled,
            onCheckedChange = { enabled = it },
            labelOn = s.active,
            labelOff = s.inactive
        )

        // Ab hier: Controls abhängig von "enabled"
        SwitchDemo(
            checked = notifications,
            onCheckedChange = { notifications = it },
            enabled = enabled,
            labelOn = s.notificationsOn,
            labelOff = s.notificationsOff
        )

        SliderDemo(
            value = fontScale,
            onValueChange = { fontScale = it },
            enabled = enabled,
            label = s.fontSize
        )

        ThemeSelector(
            selected = theme,
            onSelect = { theme = it },
            enabled = enabled,
            s = s
        )

        LanguageSelector(
            selected = language,
            onSelect = { language = it },
            enabled = enabled,
            s = s
        )

        Divider(Modifier.padding(vertical = 12.dp))

        // Live-Preview
        val prefix = if (enabled) "✅" else "⛔"
        val notifSuffix = if (notifications) " 🔔" else ""
        val themeText = when (theme) {
            ThemeMode.System -> s.themeSystem
            ThemeMode.Light -> s.themeLight
            ThemeMode.Dark -> s.themeDark
        }

        Text(s.livePreview)
        Text("$prefix ${if (enabled) s.appActive else s.appInactive}$notifSuffix")
        Text("${s.fontSize}: ${(fontScale * 100).toInt()}%")
        Text("${s.theme}: $themeText")
        Text("${s.language}: ${language.name}")
        Text("${s.hello}, Lea")
    }
}

@Preview
@Composable
fun App() = MaterialTheme { SettingsPanel() }

fun main() = application {
    Window(onCloseRequest = ::exitApplication) { App() }
}