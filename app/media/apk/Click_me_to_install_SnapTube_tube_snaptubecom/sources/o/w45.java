package o;

import android.view.View;
import android.widget.LinearLayout;
/* loaded from: classes4.dex */
public final class w45 implements es8 {
    public final LinearLayout a;

    public w45(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    public static w45 a(View view) {
        if (view != null) {
            return new w45((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public LinearLayout b() {
        return this.a;
    }
}
