package o;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public class cu3 extends Handler implements nb3 {
    public WeakReference a;

    /* loaded from: classes4.dex */
    public static class a {
        public String a;
        public String b;
        public boolean c;
        public boolean d;

        public a(String str, String str2, boolean z, boolean z2) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = z2;
        }
    }

    public cu3(au3 au3Var) {
        this.a = new WeakReference(au3Var);
    }

    @Override // o.nb3
    public void a(String str, boolean z, String str2, boolean z2) {
        obtainMessage(1, new a(str, str2, z, z2)).sendToTarget();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        au3 au3Var = (au3) this.a.get();
        if (au3Var != null && message.what == 1) {
            Object obj = message.obj;
            if (obj instanceof a) {
                a aVar = (a) obj;
                au3Var.b(aVar.a, aVar.c, aVar.b, aVar.d);
                return;
            }
            throw new IllegalArgumentException("invalid argument");
        }
    }
}
