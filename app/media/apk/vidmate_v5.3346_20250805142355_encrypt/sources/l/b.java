package l;

import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.video.fun.app.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import l.e;
/* compiled from: KeyEventDispatcher.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2203a = false;

    /* renamed from: b  reason: collision with root package name */
    public static Method f2204b;

    public static boolean a(View view, KeyEvent keyEvent) {
        int indexOfKey;
        int i6 = e.f2206a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList<WeakReference<View>> arrayList = e.f.f2209d;
            e.f fVar = (e.f) view.getTag(R.id.tag_unhandled_key_event_manager);
            if (fVar == null) {
                fVar = new e.f();
                view.setTag(R.id.tag_unhandled_key_event_manager, fVar);
            }
            WeakReference<KeyEvent> weakReference = fVar.f2212c;
            if (weakReference == null || weakReference.get() != keyEvent) {
                fVar.f2212c = new WeakReference<>(keyEvent);
                WeakReference<View> weakReference2 = null;
                if (fVar.f2211b == null) {
                    fVar.f2211b = new SparseArray<>();
                }
                SparseArray<WeakReference<View>> sparseArray = fVar.f2211b;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference2 = sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference2 == null) {
                    weakReference2 = sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference2 != null) {
                    View view2 = weakReference2.get();
                    if (view2 == null || !e.a.b(view2)) {
                        return true;
                    }
                    e.f.b(view2, keyEvent);
                    return true;
                }
            }
        }
        return false;
    }
}
