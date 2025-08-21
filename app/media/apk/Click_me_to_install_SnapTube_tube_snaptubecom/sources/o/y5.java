package o;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
/* loaded from: classes3.dex */
public abstract class y5 {
    public static final WebView a(Activity activity) {
        View view;
        ViewGroup viewGroup;
        View decorView;
        cr3.f(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            view = decorView.findViewById(16908290);
        } else {
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return null;
        }
        return ts8.a(viewGroup);
    }
}
