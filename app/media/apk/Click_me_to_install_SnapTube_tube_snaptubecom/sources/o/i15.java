package o;

import com.snaptube.premium.R;
import com.snaptube.taskManager.M4a2Mp3Task;
import o.oc3;
/* loaded from: classes4.dex */
public class i15 extends n50 {
    public M4a2Mp3Task d;
    public gx7 e;
    public String f;
    public String g;
    public int h;

    /* loaded from: classes4.dex */
    public class a implements M4a2Mp3Task.a {
        public final /* synthetic */ long a;
        public final /* synthetic */ oc3.a b;

        /* renamed from: o.i15$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0528a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0528a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                i15.this.e.m0(this.a, this.b, true);
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ long b;

            public b(boolean z, long j) {
                this.a = z;
                this.b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                oc3.a aVar = a.this.b;
                if (aVar != null) {
                    boolean z = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("native process ");
                    if (this.a) {
                        str = "succ";
                    } else {
                        str = "fail";
                    }
                    sb.append(str);
                    aVar.a(z, sb.toString());
                }
                if (this.a) {
                    tc2.c(i15.this.e.I(), "process_m4a_mp3", this.b, "native_succ", "");
                } else {
                    tc2.c(i15.this.e.I(), "process_m4a_mp3", this.b, "native_fail", "");
                }
                tc2.c(i15.this.e.I(), "process_m4a_mp3", this.b, "native_finish", "");
            }
        }

        public a(long j, oc3.a aVar) {
            this.a = j;
            this.b = aVar;
        }

        @Override // com.snaptube.taskManager.M4a2Mp3Task.a
        public void a(boolean z) {
            i15.this.a.post(new b(z, System.currentTimeMillis() - this.a));
        }

        @Override // com.snaptube.taskManager.M4a2Mp3Task.a
        public void b(int i) {
            i15.this.a.post(new RunnableC0528a(i, i15.this.b.getResources().getString(R.string.converting)));
        }
    }

    public i15(gx7 gx7Var, String str, String str2, int i) {
        this.e = gx7Var;
        this.f = str;
        this.g = str2;
        this.h = i;
    }

    @Override // o.oc3
    public void a(oc3.a aVar) {
        b();
        tc2.c(this.e.I(), "process_m4a_mp3", 0L, "native_start", "");
        long currentTimeMillis = System.currentTimeMillis();
        M4a2Mp3Task m4a2Mp3Task = new M4a2Mp3Task(this.f, this.g, this.h, this.e.I().n());
        this.d = m4a2Mp3Task;
        m4a2Mp3Task.setListener(new a(currentTimeMillis, aVar));
        o18.i(this.d);
    }

    @Override // o.oc3
    public void b() {
        M4a2Mp3Task m4a2Mp3Task = this.d;
        if (m4a2Mp3Task != null) {
            m4a2Mp3Task.setListener(null);
            this.d.cancel();
            this.d = null;
        }
    }
}
