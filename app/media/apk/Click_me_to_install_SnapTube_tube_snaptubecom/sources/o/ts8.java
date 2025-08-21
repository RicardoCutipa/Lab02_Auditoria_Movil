package o;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
/* loaded from: classes3.dex */
public abstract class ts8 {
    public static final WebView a(ViewGroup viewGroup) {
        WebView a;
        cr3.f(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            cr3.e(childAt, "getChildAt(i)");
            if (childAt instanceof WebView) {
                return (WebView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (a = a((ViewGroup) childAt)) != null) {
                return a;
            }
        }
        return null;
    }
}
