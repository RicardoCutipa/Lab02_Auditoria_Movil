package o;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.navigation.NavigationBarItemViewV2;
/* loaded from: classes4.dex */
public final class ic0 {
    public static final ic0 a = new ic0();

    public static final View a(Context context) {
        cr3.f(context, "context");
        return a.b(context);
    }

    public static final void c(Context context, TextView textView, int i, boolean z) {
        cr3.f(context, "context");
        cr3.f(textView, "tabTv");
        if (v45.b(context) && z) {
            textView.setTextColor(ContextCompat.getColorStateList(context, i));
        }
    }

    public final View b(Context context) {
        return new NavigationBarItemViewV2(context);
    }
}
