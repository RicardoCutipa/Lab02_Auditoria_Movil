package o;

import android.view.View;
import android.view.Window;
import androidx.activity.SystemBarStyle;
import androidx.annotation.DoNotInline;
import com.mbridge.msdk.MBridgeConstans;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class v02 implements w02 {
    @Override // o.w02
    @DoNotInline
    public void a(@NotNull SystemBarStyle systemBarStyle, @NotNull SystemBarStyle systemBarStyle2, @NotNull Window window, @NotNull View view, boolean z, boolean z2) {
        cr3.f(systemBarStyle, "statusBarStyle");
        cr3.f(systemBarStyle2, "navigationBarStyle");
        cr3.f(window, "window");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        boolean z3 = false;
        n29.b(window, false);
        window.setStatusBarColor(systemBarStyle.f(z));
        window.setNavigationBarColor(systemBarStyle2.f(z2));
        window.setStatusBarContrastEnforced(false);
        if (systemBarStyle2.d() == 0) {
            z3 = true;
        }
        window.setNavigationBarContrastEnforced(z3);
        androidx.core.view.c cVar = new androidx.core.view.c(window, view);
        cVar.c(!z);
        cVar.b(true ^ z2);
    }
}
