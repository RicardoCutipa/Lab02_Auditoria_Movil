package com.phoenix.menu;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.util.concurrent.TimeUnit;
import o.fy8;
import o.l74;
import o.q18;
import o.w3;
import o.yh;
import rx.subjects.PublishSubject;
/* loaded from: classes3.dex */
public class a {
    public static a k;
    public int a;
    public int b;
    public int c;
    public boolean d = false;
    public Runnable e = null;
    public final fy8 f;
    public final PublishSubject g;
    public final ContentObserver h;
    public final l74.d i;
    public final l74.c j;

    /* renamed from: com.phoenix.menu.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0346a implements w3 {
        public C0346a() {
        }

        @Override // o.w3
        public void call(Object obj) {
            a.this.v();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends ContentObserver {
        public b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            a.this.g.onNext(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            a.this.g.onNext(null);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fy8.b b = a.this.f.b();
            while (true) {
                j jVar = (j) b.next();
                if (jVar != null) {
                    jVar.onDataChanged();
                } else {
                    return;
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {

        /* renamed from: com.phoenix.menu.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class RunnableC0347a implements Runnable {
            public final /* synthetic */ i a;
            public final /* synthetic */ int b;

            public RunnableC0347a(i iVar, int i) {
                this.a = iVar;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d = false;
                this.a.a(Integer.valueOf(this.b));
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            int i2 = 0;
            for (TaskInfo taskInfo : TaskInfoDBUtils.F0()) {
                if (taskInfo.i == TaskInfo.TaskStatus.RUNNING) {
                    i++;
                } else {
                    i2++;
                }
            }
            int P0 = TaskInfoDBUtils.P0();
            PhoenixApplication.L().post(new RunnableC0347a(new i(i, i2), P0));
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!a.this.d) {
                a.this.w();
                a.this.e = null;
                return;
            }
            PhoenixApplication.L().postDelayed(this, 200L);
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.e != null) {
                return;
            }
            if (a.this.d) {
                a.this.x();
            } else {
                a.this.w();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class g implements l74.d {
        public g() {
        }

        @Override // o.l74.d
        public void a() {
            a.this.v();
        }
    }

    /* loaded from: classes3.dex */
    public class h implements l74.c {
        public h() {
        }

        @Override // o.l74.c
        public void a(long j, LocalVideoAlbumInfo localVideoAlbumInfo) {
            a.this.v();
        }
    }

    /* loaded from: classes3.dex */
    public class i {
        public int a;
        public int b;
        public int c = 0;

        public i(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a(Integer num) {
            boolean z;
            this.c = num.intValue();
            if (this.a == a.this.a && this.b == a.this.b && this.c == a.this.c) {
                z = false;
            } else {
                z = true;
            }
            a.this.a = this.a;
            a.this.b = this.b;
            a.this.c = this.c;
            if (z) {
                a.this.t();
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface j {
        void onDataChanged();
    }

    public a() {
        PublishSubject W0 = PublishSubject.W0();
        this.g = W0;
        b bVar = new b(new Handler(Looper.getMainLooper()));
        this.h = bVar;
        g gVar = new g();
        this.i = gVar;
        h hVar = new h();
        this.j = hVar;
        l74.i().e(gVar);
        l74.i().d(hVar);
        W0.n(500L, TimeUnit.MILLISECONDS).x0(q18.b).W(yh.c()).r0(new C0346a());
        PhoenixApplication.y().getContentResolver().registerContentObserver(TaskInfoDBUtils.F(), true, bVar);
        PhoenixApplication.y().getContentResolver().registerContentObserver(TaskInfoDBUtils.K(), true, bVar);
        this.f = new fy8();
        v();
    }

    public static synchronized a r() {
        a aVar;
        synchronized (a.class) {
            try {
                if (k == null) {
                    k = new a();
                }
                aVar = k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public int q() {
        return this.a;
    }

    public int s() {
        return Config.b2();
    }

    public final void t() {
        PhoenixApplication.L().post(new c());
    }

    public void u(j jVar) {
        this.f.c(jVar);
    }

    public final void v() {
        f fVar = new f();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            fVar.run();
        } else {
            PhoenixApplication.L().post(fVar);
        }
    }

    public final void w() {
        this.d = true;
        TaskInfoDBUtils.A().execute(new d());
    }

    public final void x() {
        this.e = new e();
        PhoenixApplication.L().postDelayed(this.e, 200L);
    }
}
