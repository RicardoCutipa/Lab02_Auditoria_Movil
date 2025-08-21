package o;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.DeviceUtil;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.w30;
/* loaded from: classes4.dex */
public class qc2 extends w30 {
    public static final int b;

    /* loaded from: classes4.dex */
    public class a extends w30.a {
        public final /* synthetic */ kc2 c;
        public final /* synthetic */ String[] d;
        public final /* synthetic */ mc2 e;
        public final /* synthetic */ String f;

        /* renamed from: o.qc2$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0554a implements nc2 {
            public final /* synthetic */ w30.a a;

            public C0554a(w30.a aVar) {
                this.a = aVar;
            }

            @Override // o.jk6
            public void a(boolean z) {
                a aVar = a.this;
                aVar.e.b(aVar.f, "process finish");
            }

            @Override // o.nc2
            public void b(String str) {
                tc2.b(a.this.f, "ffmpeg_process_destory", str);
            }

            @Override // o.nc2
            public void c(String str) {
                a.this.e.a((int) (Float.parseFloat(str) * 100.0f));
            }

            @Override // o.nc2
            public void onFailure(String str) {
                a aVar = a.this;
                aVar.e.d(aVar.f, str);
            }

            @Override // o.jk6
            public void onStart() {
                String arrays = Arrays.toString(a.this.d);
                a aVar = a.this;
                mc2 mc2Var = aVar.e;
                String str = aVar.f;
                mc2Var.e(str, "cmd start " + arrays, this.a);
            }

            @Override // o.nc2
            public void onSuccess(String str) {
                a aVar = a.this;
                aVar.e.c(aVar.f, str);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kc2 kc2Var, String[] strArr, mc2 mc2Var, String str) {
            super();
            this.c = kc2Var;
            this.d = strArr;
            this.e = mc2Var;
            this.f = str;
        }

        @Override // o.w30.a
        public void a() {
            this.c.e();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.c(qc2.this.a, wg2.a(this.d), new C0554a(this));
        }
    }

    static {
        int i;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        if (DeviceUtil.f()) {
            i = Config.F();
        } else {
            i = 3;
        }
        b = Math.min(availableProcessors, i);
    }

    @Override // o.w30
    public void a(String str, String str2, String str3, mc2 mc2Var) {
        j("process_combine_hd", wg2.b(str2, str, str3), mc2Var);
    }

    @Override // o.w30
    public void b(String str, String str2, String str3, long j, mc2 mc2Var) {
        j("process_combine_images", wg2.c(str, str2, str3, j), mc2Var);
    }

    @Override // o.w30
    public void c(String str, String str2, mc2 mc2Var) {
        j("process_combine_ts", wg2.d(str, str2), mc2Var);
    }

    @Override // o.w30
    public void d(String str, String str2, mc2 mc2Var) {
        j("process_extract_mp3", wg2.f(str, str2), mc2Var);
    }

    @Override // o.w30
    public void e(String str, String str2, int i, mc2 mc2Var) {
        j("process_m4a_mp3", wg2.e(str, i, str2), mc2Var);
    }

    @Override // o.w30
    public void f(String str, String str2, String str3, mc2 mc2Var) {
        j("process_webm", wg2.i(str2, str, str3), mc2Var);
    }

    @Override // o.w30
    public void g(String str, String str2, int i, mc2 mc2Var) {
        j("process_mp3", wg2.e(str, wg2.j(i / 1000), str2), mc2Var);
    }

    @Override // o.w30
    public int h() {
        return b;
    }

    public void i() {
        if (this.a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(h(), h(), 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new w30.b("ffProcess"));
            this.a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
    }

    public final void j(String str, String[] strArr, mc2 mc2Var) {
        i();
        try {
            new a(new kc2(PhoenixApplication.y()), strArr, mc2Var, str).run();
        } catch (Throwable th) {
            mc2Var.d(str, "process fail : " + th.toString());
            mc2Var.b(str, "process error : " + th.toString());
        }
    }
}
