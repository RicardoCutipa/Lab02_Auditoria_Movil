package o;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
/* loaded from: classes3.dex */
public class av8 {
    public static void a(View view) {
        ViewParent parent;
        if (view != null && (parent = view.getParent()) != null) {
            ((ViewGroup) parent).removeView(view);
        }
    }
}
