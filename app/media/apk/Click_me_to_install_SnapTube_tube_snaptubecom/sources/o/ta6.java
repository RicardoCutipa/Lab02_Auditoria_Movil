package o;

import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ta6 {
    public static volatile boolean a;
    public static HandlerThread c;
    public static na4 d;
    public static final ta6 e = new ta6();
    public static final r01 b = new r01();

    public final zg3 a() {
        return new w42(this);
    }

    public final synchronized void b() {
        try {
            if (a) {
                return;
            }
            HandlerThread handlerThread = new HandlerThread("QALogInspector");
            c = handlerThread;
            handlerThread.start();
            sa6 sa6Var = new sa6(b);
            HandlerThread handlerThread2 = c;
            if (handlerThread2 == null) {
                cr3.w("handlerThread");
            }
            Looper looper = handlerThread2.getLooper();
            cr3.e(looper, "handlerThread.looper");
            d = new na4(looper, sa6Var);
            a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(ja4 ja4Var) {
        cr3.f(ja4Var, "entity");
        if (!b.a()) {
            Log.w("QALogInspector", "post is disabled");
            return;
        }
        if (!a) {
            b();
        }
        na4 na4Var = d;
        if (na4Var == null) {
            cr3.w("handler");
        }
        na4Var.b(ja4Var);
    }

    public final void d(JSONObject jSONObject) {
        cr3.f(jSONObject, "properties");
        if (!b.a()) {
            return;
        }
        Log.d("QALogInspector", "registerSharedProperties");
        Iterator<String> keys = jSONObject.keys();
        cr3.e(keys, "properties.keys()");
        while (keys.hasNext()) {
            String next = keys.next();
            m87 m87Var = m87.b;
            cr3.e(next, "key");
            Object obj = jSONObject.get(next);
            cr3.e(obj, "properties.get(key)");
            m87Var.b(next, obj);
        }
    }

    public final void e(boolean z) {
        b.c(z);
    }
}
