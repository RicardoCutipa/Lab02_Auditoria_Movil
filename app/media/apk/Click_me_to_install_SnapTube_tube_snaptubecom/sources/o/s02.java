package o;

import android.view.View;
import android.view.Window;
import androidx.activity.SystemBarStyle;
import androidx.annotation.DoNotInline;
import com.mbridge.msdk.MBridgeConstans;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class s02 implements w02 {
    @Override // o.w02
    @DoNotInline
    public void a(@NotNull SystemBarStyle systemBarStyle, @NotNull SystemBarStyle systemBarStyle2, @NotNull Window window, @NotNull View view, boolean z, boolean z2) {
        cr3.f(systemBarStyle, "statusBarStyle");
        cr3.f(systemBarStyle2, "navigationBarStyle");
        cr3.f(window, "window");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        n29.b(window, false);
        window.setStatusBarColor(systemBarStyle.e(z));
        window.setNavigationBarColor(systemBarStyle2.e(z2));
        androidx.core.view.c cVar = new androidx.core.view.c(window, view);
        cVar.c(!z);
        cVar.b(!z2);
    }
}
