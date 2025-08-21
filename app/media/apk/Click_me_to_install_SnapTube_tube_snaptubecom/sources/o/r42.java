package o;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o.r42;
/* loaded from: classes2.dex */
public final class r42 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    /* loaded from: classes2.dex */
    public interface a {
        void a(Object obj);
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final Handler a;
        public final Object b;
        public boolean c;

        public b(Handler handler, Object obj) {
            this.a = handler;
            this.b = obj;
        }

        public void c(final a aVar) {
            this.a.post(new Runnable() { // from class: o.s42
                @Override // java.lang.Runnable
                public final void run() {
                    r42.b.this.d(aVar);
                }
            });
        }

        public final /* synthetic */ void d(a aVar) {
            if (!this.c) {
                aVar.a(this.b);
            }
        }

        public void e() {
            this.c = true;
        }
    }

    public void a(Handler handler, Object obj) {
        boolean z;
        if (handler != null && obj != null) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        c(obj);
        this.a.add(new b(handler, obj));
    }

    public void b(a aVar) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).c(aVar);
        }
    }

    public void c(Object obj) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar.b == obj) {
                bVar.e();
                this.a.remove(bVar);
            }
        }
    }
}
