package o;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Printer;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class gj4 {
    public static volatile HandlerThread a;
    public static volatile Handler b;
    public static volatile Handler c = new Handler(Looper.getMainLooper());
    public static HashSet d = new HashSet();
    public static boolean e = false;

    /* loaded from: classes4.dex */
    public static final class a implements Printer, t83 {
        public ConcurrentHashMap a = new ConcurrentHashMap();
        public boolean b;

        /* renamed from: o.gj4$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0523a {
            public String a;
            public int b;

            public C0523a() {
            }

            public String toString() {
                return this.a + ":" + this.b;
            }
        }

        public a() {
            ProcessUILifecycleOwner processUILifecycleOwner = ProcessUILifecycleOwner.y;
            processUILifecycleOwner.e(this);
            this.b = processUILifecycleOwner.p();
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (!this.b && str.charAt(0) == '>') {
                int indexOf = str.indexOf("} ");
                int indexOf2 = str.indexOf("@", indexOf);
                if (indexOf >= 0 && indexOf2 >= 0) {
                    String substring = str.substring(indexOf, indexOf2);
                    C0523a c0523a = (C0523a) this.a.get(substring);
                    if (c0523a == null) {
                        c0523a = new C0523a();
                        c0523a.a = substring;
                        this.a.put(substring, c0523a);
                    }
                    c0523a.b++;
                }
            }
        }
    }

    public static Handler a() {
        if (b == null) {
            b();
        }
        return b;
    }

    public static HandlerThread b() {
        HandlerThread handlerThread;
        a aVar;
        synchronized (gj4.class) {
            try {
                if (a == null) {
                    a = new HandlerThread("default_matrix_thread");
                    a.start();
                    b = new Handler(a.getLooper());
                    Looper looper = a.getLooper();
                    if (e) {
                        aVar = new a();
                    } else {
                        aVar = null;
                    }
                    looper.setMessageLogging(aVar);
                }
                handlerThread = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handlerThread;
    }

    public static HandlerThread c(String str, int i) {
        Iterator it2 = d.iterator();
        while (it2.hasNext()) {
            if (!((HandlerThread) it2.next()).isAlive()) {
                it2.remove();
            }
        }
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        d.add(handlerThread);
        return handlerThread;
    }
}
