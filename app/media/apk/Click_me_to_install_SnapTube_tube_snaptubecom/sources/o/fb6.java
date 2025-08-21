package o;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
/* loaded from: classes3.dex */
public class fb6 extends n40 {
    public final a d;
    public final Handler e;

    /* loaded from: classes3.dex */
    public static class a extends HandlerThread {
        public static final a a;

        static {
            a aVar = new a();
            a = aVar;
            aVar.start();
        }

        public a() {
            super("InflateThread");
        }

        public static /* bridge */ /* synthetic */ a a() {
            return b();
        }

        public static a b() {
            return a;
        }
    }

    public fb6() {
        a a2 = a.a();
        this.d = a2;
        this.e = new Handler(a2.getLooper());
    }

    @Override // o.n40, o.vl3
    public synchronized View a(int i) {
        return super.a(i);
    }
}
