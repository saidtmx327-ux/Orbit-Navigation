
package com.orbit.navigation

import android.accessibilityservice.AccessibilityService
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.TextView

class NavigationAccessibilityService : AccessibilityService() {

    private lateinit var windowManager: WindowManager
    private var currentView: View? = null

    override fun onServiceConnected() {
        super.onServiceConnected()

        windowManager =
            getSystemService(WINDOW_SERVICE) as WindowManager

        showHandle()
    }

    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {
        // No event processing required
    }

    override fun onInterrupt() {
        // Handle service interruption
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun createCircle(
        symbol: String,
        color: Int,
        size: Int,
        action: () -> Unit
    ): TextView {

        return TextView(this).apply {
            text = symbol
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)

            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(color)
            }

            layoutParams = FrameLayout.LayoutParams(
                dp(size),
                dp(size)
            )

            setOnClickListener {
                action()
            }
        }
    }

    private fun display(view: View, width: Int, height: Int) {

        currentView?.let {
            try {
                windowManager.removeView(it)
            } catch (_: Exception) {
            }
        }

        val params = WindowManager.LayoutParams(
            dp(width),
            dp(height),
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        )

        params.gravity =
            Gravity.END or Gravity.CENTER_VERTICAL

        windowManager.addView(view, params)
        currentView = view
    }

    // Small line on the screen edge
    private fun showHandle() {

        val handle = TextView(this).apply {

            background = GradientDrawable().apply {
                setColor(Color.rgb(90, 150, 255))
                cornerRadius = dp(20).toFloat()
            }

            contentDescription = "Open Orbit Navigation"

            setOnClickListener {
                showBall()
            }
        }

        display(handle, 12, 64)
    }

    // Main floating ball
    private fun showBall() {

        val ball = createCircle(
            "●",
            Color.rgb(35, 110, 230),
            48
        ) {
            showMenu()
        }

        display(ball, 56, 56)
    }

    // Circular navigation menu
    private fun showMenu() {

        val menu = FrameLayout(this)

        val back = createCircle(
            "△",
            Color.rgb(45, 120, 240),
            46
        ) {
            performGlobalAction(GLOBAL_ACTION_BACK)
            showHandle()
        }

        val home = createCircle(
            "○",
            Color.rgb(35, 180, 110),
            46
        ) {
            performGlobalAction(GLOBAL_ACTION_HOME)
            showHandle()
        }

        val recent = createCircle(
            "□",
            Color.rgb(155, 80, 220),
            46
        ) {
            performGlobalAction(GLOBAL_ACTION_RECENTS)
            showHandle()
        }

        val center = createCircle(
            "●",
            Color.rgb(35, 110, 230),
            46
        ) {
            showBall()
        }

        menu.addView(back,
            FrameLayout.LayoutParams(dp(46), dp(46)).apply {
                leftMargin = dp(82)
                topMargin = dp(8)
            }
        )

        menu.addView(home,
            FrameLayout.LayoutParams(dp(46), dp(46)).apply {
                leftMargin = dp(82)
                topMargin = dp(136)
            }
        )

        menu.addView(recent,
            FrameLayout.LayoutParams(dp(46), dp(46)).apply {
                leftMargin = dp(18)
                topMargin = dp(72)
            }
        )

        menu.addView(center,
            FrameLayout.LayoutParams(dp(46), dp(46)).apply {
                leftMargin = dp(136)
                topMargin = dp(72)
            }
        )

        display(menu, 190, 190)
    }

    override fun onDestroy() {
        currentView?.let {
            try {
                windowManager.removeView(it)
            } catch (_: Exception) {
            }
        }

        currentView = null
        super.onDestroy()
    }
}
