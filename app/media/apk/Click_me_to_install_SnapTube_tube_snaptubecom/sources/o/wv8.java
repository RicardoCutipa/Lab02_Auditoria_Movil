package o;

import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes3.dex */
public class wv8 {
    public static void a(View view) {
        if (view != null && view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }
}
