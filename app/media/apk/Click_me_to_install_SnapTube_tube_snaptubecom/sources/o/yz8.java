package o;

import android.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class yz8 extends uz8 {
    public static final WeakHashMap b = new WeakHashMap();
    public WeakReference a;

    public yz8(WebViewRenderProcess webViewRenderProcess) {
        this.a = new WeakReference(webViewRenderProcess);
    }

    public static yz8 a(WebViewRenderProcess webViewRenderProcess) {
        WeakHashMap weakHashMap = b;
        yz8 yz8Var = (yz8) weakHashMap.get(webViewRenderProcess);
        if (yz8Var != null) {
            return yz8Var;
        }
        yz8 yz8Var2 = new yz8(webViewRenderProcess);
        weakHashMap.put(webViewRenderProcess, yz8Var2);
        return yz8Var2;
    }
}
