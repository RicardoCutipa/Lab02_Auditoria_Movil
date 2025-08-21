package o;

import android.view.View;
import android.widget.LinearLayout;
/* loaded from: classes4.dex */
public final class f14 implements es8 {
    public final LinearLayout a;
    public final LinearLayout b;

    public f14(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = linearLayout2;
    }

    public static f14 a(View view) {
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new f14(linearLayout, linearLayout);
        }
        throw new NullPointerException("rootView");
    }

    public LinearLayout b() {
        return this.a;
    }
}
