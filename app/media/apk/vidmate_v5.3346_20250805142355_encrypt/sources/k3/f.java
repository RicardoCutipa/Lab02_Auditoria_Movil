package k3;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
import f4.e;
import f4.o;
import f4.q;
import f4.r;
import v3.i;
import x4.l;
/* compiled from: PluginApkUpdater.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2151a;

    /* renamed from: b  reason: collision with root package name */
    public final MyPluginManager f2152b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f2153c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f2154d;

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class a implements l3.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f2155a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ v3.e<d3.b> f2156b;

        public a(h hVar, e.a aVar) {
            this.f2155a = hVar;
            this.f2156b = aVar;
        }

        @Override // l3.c
        public final void a(d3.a aVar, Throwable th) {
            y4.f.f(aVar, "params");
            y4.f.f(th, "e");
            ((e.a) this.f2156b).a(th);
        }

        public final void b(h hVar, d3.b bVar) {
            boolean z5;
            if (y4.f.a(this.f2155a.f1132g, bVar.f1137a)) {
                ((e.a) this.f2156b).a(new k3.a("plugin already downloaded"));
            } else if (bVar.f1146k > 47000) {
                v3.e<d3.b> eVar = this.f2156b;
                StringBuilder c6 = c.b.c("plugin minHostVersion ");
                c6.append(bVar.f1146k);
                c6.append(" is bigger than current 47000");
                ((e.a) eVar).a(new k3.a(c6.toString()));
            } else {
                long j6 = 0;
                if (e3.d.f1201c.exists() && e3.d.f1199a.exists()) {
                    boolean z6 = j3.c.f2079a;
                    j6 = j3.d.a(j3.c.e(e3.d.f1201c));
                } else if (e3.d.f1202d.exists()) {
                    boolean z7 = j3.c.f2079a;
                    j6 = j3.d.a(j3.c.e(e3.d.f1202d));
                }
                boolean z8 = j3.c.f2079a;
                long f6 = j3.c.f(bVar.f1137a);
                if (f6 == j6) {
                    ((e.a) this.f2156b).a(new k3.a(k3.e.d("plugin already downloaded, ver=", f6)));
                    return;
                }
                e.a aVar = (e.a) this.f2156b;
                if (aVar.get() == a4.b.f138a) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    aVar.f1351a.e(bVar);
                }
            }
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class b extends y4.g implements l<d3.b, v3.g<? extends q4.d<? extends d3.b, ? extends String>>> {
        public b() {
            super(1);
        }

        @Override // x4.l
        public final v3.g<? extends q4.d<? extends d3.b, ? extends String>> a(d3.b bVar) {
            d3.b bVar2 = bVar;
            y4.f.f(bVar2, "newPluginInfo");
            return new o(new f4.e(new f3.a(3, bVar2, f.this)));
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class c extends y4.g implements l<q4.d<? extends d3.b, ? extends String>, q4.d<? extends d3.b, ? extends String>> {
        public c() {
            super(1);
        }

        @Override // x4.l
        public final q4.d<? extends d3.b, ? extends String> a(q4.d<? extends d3.b, ? extends String> dVar) {
            q4.d<? extends d3.b, ? extends String> dVar2 = dVar;
            y4.f.f(dVar2, "it");
            f.this.b((d3.b) dVar2.f4122a);
            return dVar2;
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class d extends y4.g implements l<q4.d<? extends d3.b, ? extends String>, q4.h> {
        public d() {
            super(1);
        }

        @Override // x4.l
        public final q4.h a(q4.d<? extends d3.b, ? extends String> dVar) {
            q4.d<? extends d3.b, ? extends String> dVar2 = dVar;
            f.this.f2153c = false;
            g3.c cVar = j3.c.f2080b;
            cVar.c("pluginUpdate", "what", "success", "uuid", dVar2.f4123b, "versionTo", Long.valueOf(j3.d.c((d3.b) dVar2.f4122a)));
            cVar.d();
            return q4.h.f4128a;
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class e extends y4.g implements l<Throwable, q4.h> {
        public e() {
            super(1);
        }

        @Override // x4.l
        public final q4.h a(Throwable th) {
            Throwable th2 = th;
            f.this.f2153c = false;
            g3.c cVar = j3.c.f2080b;
            cVar.c("pluginUpdate", "what", "failed", "reason", th2.toString(), "at", th2.getStackTrace()[0].toString());
            cVar.d();
            f.this.getClass();
            return q4.h.f4128a;
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* renamed from: k3.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0033f extends y4.g implements l<PluginConfig, q4.h> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f2162b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0033f(String str) {
            super(1);
            this.f2162b = str;
        }

        @Override // x4.l
        public final q4.h a(PluginConfig pluginConfig) {
            PluginConfig pluginConfig2 = pluginConfig;
            f.this.f2154d = false;
            g3.c cVar = j3.c.f2080b;
            cVar.c("pluginInstall", "what", "success", "uuid", pluginConfig2.UUID, "from", this.f2162b, "versionTo", j3.d.b(pluginConfig2));
            cVar.d();
            return q4.h.f4128a;
        }
    }

    /* compiled from: PluginApkUpdater.kt */
    /* loaded from: classes.dex */
    public static final class g extends y4.g implements l<Throwable, q4.h> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f2164b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(1);
            this.f2164b = str;
        }

        @Override // x4.l
        public final q4.h a(Throwable th) {
            Throwable th2 = th;
            f.this.f2154d = false;
            boolean z5 = j3.c.f2079a;
            PluginConfig e = j3.c.e(e3.d.f1201c);
            g3.c cVar = j3.c.f2080b;
            cVar.c("pluginInstall", "what", "failed", "reason", th2.toString(), "at", th2.getStackTrace()[0].toString(), "from", this.f2164b, "versionTo", j3.d.b(e));
            cVar.d();
            th2.printStackTrace();
            return q4.h.f4128a;
        }
    }

    public f(Context context, MyPluginManager myPluginManager) {
        y4.f.f(context, "context");
        y4.f.f(myPluginManager, "pluginManager");
        this.f2151a = context;
        this.f2152b = myPluginManager;
    }

    @SuppressLint({"CheckResult"})
    public final void a(PluginConfig pluginConfig) {
        v3.g hVar;
        if (e3.d.f1201c.exists() && e3.d.f1199a.exists()) {
            b(null);
        } else if (this.f2153c) {
        } else {
            this.f2153c = true;
            f4.e eVar = new f4.e(new f3.a(2, this, pluginConfig));
            k3.b bVar = new k3.b(new b(), 0);
            int i6 = v3.a.f4548a;
            b4.b.c(Integer.MAX_VALUE, "maxConcurrency");
            b4.b.c(i6, "bufferSize");
            if (eVar instanceof c4.d) {
                Object call = ((c4.d) eVar).call();
                if (call == null) {
                    hVar = f4.g.f1357a;
                } else {
                    hVar = new q(bVar, call);
                }
            } else {
                hVar = new f4.h(eVar, bVar, i6);
            }
            k3.c cVar = new k3.c(new c(), 0);
            hVar.getClass();
            f4.l lVar = new f4.l(hVar, cVar);
            i iVar = n4.a.f3218b;
            if (iVar != null) {
                new r(lVar, iVar).d(new d4.f(new k3.b(new d(), 1), new k3.c(new e(), 1)));
                return;
            }
            throw new NullPointerException("scheduler is null");
        }
    }

    @SuppressLint({"CheckResult"})
    public final void b(d3.b bVar) {
        String str;
        v3.a dVar;
        if (bVar == null) {
            str = "last";
        } else {
            str = AppSettingsData.STATUS_NEW;
        }
        if (this.f2154d) {
            return;
        }
        this.f2154d = true;
        g4.a aVar = new g4.a(new k3.d(this, str));
        i iVar = n4.a.f3218b;
        if (iVar != null) {
            g4.c cVar = new g4.c(aVar, iVar);
            if (cVar instanceof c4.a) {
                dVar = ((c4.a) cVar).f();
            } else {
                dVar = new g4.d(cVar);
            }
            dVar.getClass();
            new e4.d(new e4.b(dVar)).p(new d4.e(new k3.c(new C0033f(str), 2), new k3.b(new g(str), 2)));
            return;
        }
        throw new NullPointerException("scheduler is null");
    }
}
