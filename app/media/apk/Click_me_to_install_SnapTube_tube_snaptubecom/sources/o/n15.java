package o;

import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.taskManager.CombinTask;
import java.util.concurrent.Callable;
import o.oc3;
/* loaded from: classes4.dex */
public class n15 extends n50 {
    public gx7 d;
    public String e;
    public String f;
    public String g;
    public int h;

    /* loaded from: classes4.dex */
    public class a implements Callable {
        public final /* synthetic */ long a;
        public final /* synthetic */ oc3.a b;

        /* renamed from: o.n15$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0544a implements CombinTask.a {

            /* renamed from: o.n15$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public class RunnableC0545a implements Runnable {
                public final /* synthetic */ String a;

                public RunnableC0545a(String str) {
                    this.a = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    n15.this.d.m0(n15.this.h, this.a, true);
                }
            }

            /* renamed from: o.n15$a$a$b */
            /* loaded from: classes4.dex */
            public class b implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ long b;

                public b(int i, long j) {
                    this.a = i;
                    this.b = j;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.a == 0) {
                        oc3.a aVar = a.this.b;
                        if (aVar != null) {
                            aVar.a(true, "success");
                        }
                        tc2.c(n15.this.d.I(), "process_combine_hd", this.b, "native_succ", "");
                    } else {
                        oc3.a aVar2 = a.this.b;
                        if (aVar2 != null) {
                            aVar2.a(false, "native process fail");
                        }
                        tc2.c(n15.this.d.I(), "process_combine_hd", this.b, "native_fail", "");
                    }
                    tc2.c(n15.this.d.I(), "process_combine_hd", this.b, "native_finish", "");
                }
            }

            public C0544a() {
            }

            @Override // com.snaptube.taskManager.CombinTask.a
            public void a(int i) {
                n15.this.h = 0;
                long currentTimeMillis = System.currentTimeMillis();
                a aVar = a.this;
                n15.this.a.post(new b(i, currentTimeMillis - aVar.a));
            }

            @Override // com.snaptube.taskManager.CombinTask.a
            public void b(int i, int i2) {
                int i3 = (i * 100) / i2;
                n15 n15Var = n15.this;
                n15Var.h = kd2.b(i3, n15Var.h);
                n15.this.a.post(new RunnableC0545a(n15.this.b.getResources().getString(R.string.converting)));
            }
        }

        public a(long j, oc3.a aVar) {
            this.a = j;
            this.b = aVar;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            gn6.g(PluginId.PLUGIN_FFMPEG);
            CombinTask combinTask = new CombinTask(n15.this.e, n15.this.f, n15.this.g);
            combinTask.setListener(new C0544a());
            combinTask.run();
            return null;
        }
    }

    public n15(gx7 gx7Var, String str, String str2, String str3) {
        this.d = gx7Var;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }

    @Override // o.oc3
    public void a(oc3.a aVar) {
        tc2.c(this.d.I(), "process_combine_hd", 0L, "native_start", "");
        rx.c K = rx.c.K(new a(System.currentTimeMillis(), aVar));
        if (o18.c()) {
            K.x0(pu6.d()).v0(new y22());
        } else {
            K.v0(new y22());
        }
    }

    @Override // o.oc3
    public void b() {
    }
}
