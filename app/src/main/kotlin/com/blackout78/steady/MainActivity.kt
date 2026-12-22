package com.blackout78.steady

import android.app.Activity
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import com.blackout78.steady.core.*
import java.time.LocalDate

private val BLACK = Color.BLACK
private val CARD = Color.parseColor("#1C1C1C")
private val BANNER = Color.parseColor("#0E1125")
private val CHIP = Color.parseColor("#2A326F")
private val NAVY = Color.parseColor("#313A82")
private val WHITE = Color.WHITE
private val SOFT = Color.parseColor("#E0E0E0")
private val MUTED = Color.parseColor("#B5B5B5")
private const val RELEASES = "https://github.com/Blackout-78/steady/releases"
private val TABS = listOf("People", "Self", "Listen", "Comms", "Phrases")
private const val SETTINGS = 5

class MainActivity : Activity() {
    private lateinit var page: LinearLayout
    private lateinit var scroll: ScrollView
    private lateinit var nav: LinearLayout
    private lateinit var prefs: SharedPreferences
    private var tab = 0
    private var situation = -1
    private var practice = -1
    private var chore = 0
    private var listen = 0
    private var vocab = false

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        prefs = getSharedPreferences("steady", MODE_PRIVATE)
        state?.let {
            tab = it.getInt("tab"); situation = it.getInt("situation", -1); chore = it.getInt("chore")
            listen = it.getInt("listen"); vocab = it.getBoolean("vocab")
        }
        window.statusBarColor = BLACK
        window.navigationBarColor = BLACK
        val root = column().apply { setBackgroundColor(BLACK) }
        scroll = ScrollView(this)
        page = column().apply { setPadding(dp(20), dp(20), dp(20), dp(20)) }
        scroll.addView(page)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(View(this).apply { setBackgroundColor(Color.parseColor("#333333")) }, LinearLayout.LayoutParams(-1, dp(1)))
        nav = LinearLayout(this).apply { setPadding(dp(4), dp(8), dp(4), 0) }
        root.addView(nav)
        root.addView(text(stamp(), 10f, Color.parseColor("#999999")).apply { setPadding(dp(8), dp(4), 0, dp(4)) })
        setContentView(root)
        show()
    }

    override fun onSaveInstanceState(out: Bundle) {
        super.onSaveInstanceState(out)
        out.putInt("tab", tab); out.putInt("situation", situation); out.putInt("chore", chore)
        out.putInt("listen", listen); out.putBoolean("vocab", vocab)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        when {
            situation >= 0 -> { situation = -1; practice = -1; show() }
            tab != 0 -> { tab = 0; show() }
            else -> @Suppress("DEPRECATION") super.onBackPressed()
        }
    }

    private fun stamp(): String {
        val i = packageManager.getPackageInfo(packageName, 0)
        return "v${i.versionName} (${i.longVersionCode})"
    }

    // ---------- building blocks ----------

    private fun column() = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }

    private fun text(s: String, size: Float, color: Int = WHITE, bold: Boolean = false) = TextView(this).apply {
        text = s; textSize = size; setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

    private fun box(color: Int, radius: Int, stroke: Int = 0, strokeColor: Int = 0) = GradientDrawable().apply {
        setColor(color); cornerRadius = dp(radius).toFloat()
        if (stroke > 0) setStroke(dp(stroke), strokeColor)
    }

    private fun underline(color: Int, radius: Int) = LayerDrawable(arrayOf(box(NAVY, radius), box(color, radius))).apply {
        setLayerInset(1, 0, 0, 0, dp(3))
    }

    private fun add(v: View, gap: Int = 10) =
        page.addView(v, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(gap) })

    private fun title(s: String, sub: String = "") {
        add(text(s, 26f, bold = true), if (sub.isEmpty()) 16 else 4)
        if (sub.isNotEmpty()) add(text(sub, 14f, MUTED), 16)
    }

    private fun card(head: String, body: String, foot: String = "", accent: Boolean = false, click: (() -> Unit)? = null) {
        val c = column().apply {
            background = if (accent) underline(CARD, 10) else box(CARD, 10)
            setPadding(dp(14), dp(12), dp(14), dp(14))
        }
        c.addView(text(head, 16f, bold = true))
        c.addView(text(body, 14f, SOFT).apply { setPadding(0, dp(3), 0, 0) })
        if (foot.isNotEmpty()) c.addView(text(foot, 12f, MUTED).apply { setPadding(0, dp(10), 0, 0) })
        if (click != null) { c.isClickable = true; c.isFocusable = true; c.setOnClickListener { click() } }
        add(c)
    }

    private fun banner(head: String, body: String = "") {
        val c = column().apply { background = underline(BANNER, 12); setPadding(dp(16), dp(18), dp(16), dp(20)) }
        c.addView(text(head, 22f, bold = true))
        if (body.isNotEmpty()) c.addView(text(body, 14f, SOFT).apply { setPadding(0, dp(6), 0, 0) })
        add(c, 18)
    }

    private fun button(label: String, color: Int, click: () -> Unit) = text(label, 15f, bold = true).apply {
        gravity = Gravity.CENTER; minHeight = dp(48); background = box(color, 8)
        setPadding(dp(14), dp(10), dp(14), dp(10))
        isClickable = true; isFocusable = true; setOnClickListener { click() }
    }

    private fun chips(names: List<String>, selected: Int, pick: (Int) -> Unit) {
        val row = LinearLayout(this)
        names.forEachIndexed { i, n ->
            row.addView(button(n, if (i == selected) CHIP else CARD) { pick(i); show() },
                LinearLayout.LayoutParams(-2, -2).apply { rightMargin = dp(8) })
        }
        add(HorizontalScrollView(this).apply { addView(row) }, 16)
    }

    // ---------- screens ----------

    private fun show(keepScroll: Boolean = false) {
        val y = scroll.scrollY
        page.removeAllViews()
        when (tab) {
            0 -> if (situation < 0) people() else script()
            1 -> self()
            2 -> listening()
            3 -> comms()
            4 -> phrases()
            else -> settings()
        }
        nav()
        scroll.post { scroll.scrollTo(0, if (keepScroll) y else 0) }
    }

    private fun nav() {
        nav.removeAllViews()
        TABS.forEachIndexed { i, n ->
            nav.addView(text(n, 13f, bold = true).apply {
                gravity = Gravity.CENTER; maxLines = 1
                background = if (i == tab) box(BLACK, 10, 2, NAVY) else box(BLACK, 10)
                isClickable = true; isFocusable = true
                setOnClickListener { tab = i; situation = -1; practice = -1; show() }
            }, LinearLayout.LayoutParams(0, dp(48), 1f))
        }
    }

    private fun people() {
        val head = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        head.addView(text("Steady", 26f, bold = true), LinearLayout.LayoutParams(0, -2, 1f))
        head.addView(button("Settings", CARD) { tab = SETTINGS; show() })
        add(head, 16)
        banner("Get comfortable being uncomfortable.")
        add(text("What is happening?", 15f, MUTED, true))
        Content.situations.forEachIndexed { i, s ->
            card(s.title, s.hint, accent = i == 3) { situation = i; show() }
        }
        card(Content.NO_WANT, "PT, car, room, bathroom.") { tab = 1; show() }
    }

    private fun script() {
        val s = Content.situations[situation]
        page.addView(button("‹ People", CARD) { situation = -1; practice = -1; show() },
            LinearLayout.LayoutParams(-2, -2).apply { bottomMargin = dp(14) })
        title(s.title)
        s.steps.forEachIndexed { i, step -> card(step.title, step.text, accent = i == if (practice < 0) 2 else practice) }
        add(text(s.warning, 14f, bold = true).apply {
            background = box(BLACK, 8, 1, WHITE); setPadding(dp(12), dp(12), dp(12), dp(12))
        })
        val label = when {
            practice < 0 -> "Practice out loud"
            practice < s.steps.size - 1 -> "Say it, then tap for next"
            else -> "Done"
        }
        add(button(label, NAVY) {
            practice = if (practice >= s.steps.size - 1) -1 else practice + 1
            show(true)
        })
    }

    private fun self() {
        title("Self")
        chips(Content.chores.map { it.first }, chore) { chore = it }
        banner("Embrace the suck.", "Meaning: accept that it is hard and do it anyway.")
        val (name, items) = Content.chores[chore]
        val today = LocalDate.now().toString()
        items.forEachIndexed { i, item ->
            val key = "$name.$i"
            val done = prefs.getString(key, "") == today
            card((if (done) "☑  " else "☐  ") + item.title, item.text) {
                prefs.edit().putString(key, if (done) "" else today).apply()
                show(true)
            }
        }
        card("No excuses check", "Did I do it? If not, what is the real reason?")
    }

    private fun listening() {
        title("Listen", "Hear every word. Don’t guess.")
        chips(Content.listening.map { it.first }, listen) { listen = it }
        Content.listening[listen].second.forEach { card(it.title, it.text) }
        add(text(Content.swap.title, 15f, MUTED, true))
        card("Try this", Content.swap.text, accent = true)
    }

    private fun comms() {
        title("Communication", "Short. Clear. Active voice.")
        chips(listOf("Speak", "Vocabulary"), if (vocab) 1 else 0) { vocab = it == 1 }
        if (vocab) Content.words.forEach { card(it.word, it.meaning, "Instead of: ${it.insteadOf}") }
        else Content.speak.forEach { card(it.title, it.text) }
    }

    private fun phrases() {
        title("Phrases", "What each one is saying.")
        Content.phrases.forEach { card(it.phrase, it.meaning, it.label) }
    }

    private fun settings() {
        title("Settings")
        card("Version", stamp(), "Offline. No internet permission.")
        add(button("Open GitHub Releases", NAVY) {
            try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(RELEASES))) }
            catch (e: Exception) { Toast.makeText(this, "No browser found", Toast.LENGTH_LONG).show() }
        })
    }
}
