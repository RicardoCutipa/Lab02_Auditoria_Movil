package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import o.uu;
/* loaded from: classes4.dex */
public class vu implements uu.a {
    public int a;
    public LinkedList b;
    public List c;
    public final Handler d;
    public final String e;

    /* loaded from: classes4.dex */
    public static class a extends z45 {
        public a(vu vuVar, Looper looper) {
            super(vuVar, looper);
        }

        @Override // o.z45
        /* renamed from: b */
        public void a(vu vuVar, Message message) {
            int i = message.what;
            if (i == 1) {
                vuVar.h((uu) message.obj);
            } else if (i == 2) {
                vuVar.n();
            } else if (i == 3) {
                vuVar.i((uu) message.obj);
            } else if (i == 4) {
                vuVar.m((uu) message.obj);
            }
        }
    }

    public vu(String str, int i) {
        this(str, i, null);
    }

    @Override // o.uu.a
    public synchronized void a(uu uuVar) {
        Handler handler = this.d;
        handler.sendMessage(handler.obtainMessage(4, uuVar));
    }

    public void f(uu uuVar) {
        Handler handler = this.d;
        handler.sendMessage(handler.obtainMessage(3, uuVar));
    }

    public void g(uu uuVar) {
        uuVar.p(this);
        Handler handler = this.d;
        handler.sendMessage(handler.obtainMessage(1, uuVar));
    }

    public final void h(uu uuVar) {
        this.b.add(uuVar);
        p();
        j(uuVar);
    }

    public final void i(uu uuVar) {
        boolean z;
        boolean z2 = true;
        if (this.b.contains(uuVar)) {
            this.b.remove(uuVar);
            z = true;
        } else {
            z = false;
        }
        if (this.c.contains(uuVar)) {
            this.c.remove(uuVar);
            uuVar.n();
        } else {
            z2 = z;
        }
        if (z2) {
            p();
            k(uuVar);
        }
    }

    public final void m(uu uuVar) {
        if (this.b.remove(uuVar) || this.c.remove(uuVar)) {
            p();
            l(uuVar);
        }
    }

    public final void n() {
        while (!this.b.isEmpty() && this.c.size() < this.a) {
            uu uuVar = (uu) this.b.removeLast();
            this.c.add(uuVar);
            uuVar.q();
        }
    }

    public void o(int i) {
        this.a = i;
        p();
    }

    public final void p() {
        this.d.sendEmptyMessage(2);
    }

    public vu(String str, int i, Looper looper) {
        this.b = new LinkedList();
        this.c = new ArrayList();
        this.e = str;
        this.a = i <= 0 ? Integer.MAX_VALUE : i;
        this.d = new a(this, looper == null ? Looper.getMainLooper() : looper);
    }

    public void j(uu uuVar) {
    }

    public void k(uu uuVar) {
    }

    public void l(uu uuVar) {
    }
}
