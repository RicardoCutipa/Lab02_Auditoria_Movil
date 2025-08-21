package com.mbridge.msdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.e.w;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class k {
    private static x a = null;

    /* renamed from: o  reason: collision with root package name */
    private static String f285o = "";
    private final String b;
    private final m c;
    private Context d;
    private w e;
    private JSONObject f;
    private List<String> g;
    private List<String> h;
    private volatile c i;
    private volatile l j;
    private volatile d k;
    private volatile j l;
    private volatile r m;
    private volatile boolean n = true;
    private n p;

    public k(String str, m mVar) {
        this.b = str;
        this.c = mVar;
    }

    public final String a() {
        if (!y.a((Object) this.d) && !y.a(this.e)) {
            try {
                o().a();
                this.n = false;
                if (TextUtils.isEmpty(f285o)) {
                    f285o = UUID.randomUUID().toString();
                }
                if (!y.a(a)) {
                    try {
                        a.a(b(), this.b, this.c);
                        t.a().b();
                    } catch (Exception e) {
                        if (a.a) {
                            Log.e("TrackManager", "track manager start exception", e);
                        }
                    }
                }
                return f285o;
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "start error", e2);
                }
                this.n = true;
            }
        }
        return "";
    }

    public final String b() {
        if (TextUtils.isEmpty(f285o)) {
            String uuid = UUID.randomUUID().toString();
            f285o = uuid;
            return uuid;
        }
        return f285o;
    }

    public final String c() {
        return this.b;
    }

    public final w d() {
        w wVar = this.e;
        if (wVar == null) {
            w a2 = new w.a().a();
            this.e = a2;
            return a2;
        }
        return wVar;
    }

    public final Context e() {
        return this.d;
    }

    public final JSONObject f() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            this.f = jSONObject2;
            return jSONObject2;
        }
        return jSONObject;
    }

    public final c g() {
        String format;
        if (y.a(this.i)) {
            synchronized (k.class) {
                try {
                    if (y.a(this.i)) {
                        Context context = this.d;
                        if (TextUtils.isEmpty(this.b)) {
                            format = String.format("track_manager_%s.db", "default");
                        } else {
                            format = String.format("track_manager_%s.db", this.b);
                        }
                        this.i = new c(new b(context, format, "event_table"), "event_table");
                    }
                } finally {
                }
            }
        }
        return this.i;
    }

    public final l h() {
        if (y.a(this.j)) {
            synchronized (k.class) {
                try {
                    if (y.a(this.j)) {
                        this.j = new p(new g(g(), o(), i()));
                    }
                } finally {
                }
            }
        }
        return this.j;
    }

    public final j i() {
        if (y.a(this.l)) {
            synchronized (k.class) {
                try {
                    if (y.a(this.l)) {
                        this.l = new j();
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    public final d j() {
        if (y.a(this.k)) {
            this.k = d().h;
        }
        return this.k;
    }

    public final m k() {
        return this.c;
    }

    public final int l() {
        if (d().a < 0) {
            return 50;
        }
        return d().a;
    }

    public final int m() {
        return Math.max(d().b, 0);
    }

    public final int n() {
        return Math.max(d().e, 0);
    }

    public final r o() {
        if (y.a(this.m)) {
            synchronized (k.class) {
                try {
                    if (y.a(this.m)) {
                        this.m = new r(this);
                    }
                } finally {
                }
            }
        }
        return this.m;
    }

    public final boolean p() throws IllegalStateException {
        if (!y.a(d())) {
            if (!y.a(j())) {
                if (!y.a(d().i)) {
                    if (!y.a(d().g) && !y.a(d().g.c())) {
                        if (!TextUtils.isEmpty(d().g.b())) {
                            return true;
                        }
                        throw new IllegalStateException("report url is null");
                    }
                    throw new IllegalStateException("networkStackConfig or stack can not be null");
                }
                throw new IllegalStateException("responseHandler can not be null");
            }
            throw new IllegalStateException("decorate can not be null");
        }
        throw new IllegalStateException("config can not be null");
    }

    public final n q() {
        int i;
        if (y.a(this.p)) {
            synchronized (k.class) {
                try {
                    if (y.a(this.p)) {
                        if (d().d <= 0) {
                            i = 2;
                        } else {
                            i = d().d;
                        }
                        this.p = new n(i, d().g, d().i, d().c);
                    }
                } finally {
                }
            }
        }
        return this.p;
    }

    public final boolean r() {
        return this.n;
    }

    public final void a(Context context) {
        this.d = context;
    }

    public final void a(w wVar) {
        this.e = wVar;
    }

    public final void a(JSONObject jSONObject) {
        this.f = jSONObject;
    }

    public final boolean a(e eVar) {
        if (y.a(eVar)) {
            return false;
        }
        f fVar = d().j;
        if (y.b(fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "event filter apply exception", e);
                }
            }
        }
        String a2 = eVar.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        List<String> list = this.h;
        if (list != null) {
            try {
                return !list.contains(a2);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e2);
                }
            }
        }
        List<String> list2 = this.g;
        if (list2 != null) {
            try {
                return list2.contains(a2);
            } catch (Exception e3) {
                if (a.a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e3);
                }
            }
        }
        return true;
    }
}
