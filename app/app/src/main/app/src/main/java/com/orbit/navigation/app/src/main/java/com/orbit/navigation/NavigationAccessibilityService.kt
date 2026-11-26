
package com.orbit.navigation

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class NavigationAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // لا نحتاج إلى معالجة الأحداث حالياً
    }

    override fun onInterrupt() {
        // التعامل مع إيقاف الخدمة
    }

    fun goBack() {
        performGlobalAction(GLOBAL_ACTION_BACK)
    }

    fun goHome() {
        performGlobalAction(GLOBAL_ACTION_HOME)
    }

    fun openRecentApps() {
        performGlobalAction(GLOBAL_ACTION_RECENTS)
    }
}
