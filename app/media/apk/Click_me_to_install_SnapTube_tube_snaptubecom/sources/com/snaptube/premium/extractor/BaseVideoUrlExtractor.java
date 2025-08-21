package com.snaptube.premium.extractor;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.extractor.BaseVideoUrlExtractor;
import com.snaptube.premium.extractor.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
import o.au3;
import o.gn6;
import o.hb2;
import o.nb2;
import o.nr7;
import o.oa3;
import o.ol0;
import o.pd3;
import o.pu6;
import o.v3;
import o.w18;
import rx.c;
/* loaded from: classes4.dex */
public abstract class BaseVideoUrlExtractor {
    public final hb2 a;
    public final nb2 b;
    public final oa3 c;
    public final Context d;
    public final LruCache e;

    /* loaded from: classes4.dex */
    public @interface ExtractPos {
    }

    public BaseVideoUrlExtractor(Context context, String str) {
        hb2 hb2Var = new hb2();
        this.a = hb2Var;
        this.e = new LruCache(20);
        this.d = context;
        ArrayList arrayList = new ArrayList();
        List q = q();
        if (q != null) {
            arrayList.addAll(q);
        }
        arrayList.add(new ol0(str));
        this.b = new nb2(hb2Var, arrayList);
        oa3 f = f();
        this.c = f;
        d(f);
    }

    public static /* synthetic */ void n(nr7 nr7Var, ExtractResult extractResult) {
        if (nr7Var.isUnsubscribed()) {
            return;
        }
        ExtractException c = w18.c(extractResult);
        if (c != null) {
            nr7Var.onError(new Exception(c));
            return;
        }
        VideoInfo j = extractResult.j();
        if (VideoInfo.isVideoInfoValid(j)) {
            nr7Var.onNext(j);
        }
    }

    public void d(oa3 oa3Var) {
        this.a.c(oa3Var);
    }

    public boolean e(String str) {
        if (!m(str)) {
            return false;
        }
        try {
            return this.b.isUrlSupported(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public abstract oa3 f();

    public Context g() {
        return this.d;
    }

    public final c h(final a aVar, final int i) {
        return c.m(new c.a() { // from class: o.q70
            @Override // o.w3
            public final void call(Object obj) {
                BaseVideoUrlExtractor.this.o(aVar, i, (nr7) obj);
            }
        });
    }

    public oa3 i() {
        return this.b;
    }

    public final c j(final a aVar, int i) {
        return h(aVar, i).x0(pu6.d()).t(new v3() { // from class: o.r70
            @Override // o.v3
            public final void call() {
                BaseVideoUrlExtractor.this.p(aVar);
            }
        }).h0().V0();
    }

    public boolean k(String str) {
        if (!m(str)) {
            return false;
        }
        try {
            return this.b.hostMatches(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean l(String str) {
        if (!m(str) || !au3.h()) {
            return false;
        }
        try {
            return this.b.isJavaScriptControlled(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean m(String str) {
        if (str == null) {
            return false;
        }
        return !TextUtils.isEmpty(Uri.parse(str).getHost());
    }

    public final /* synthetic */ void o(a aVar, int i, final nr7 nr7Var) {
        gn6.g("queryVideoInfo");
        VideoInfo v = v(aVar, i, new pd3() { // from class: o.s70
            @Override // o.pd3
            public final void a(ExtractResult extractResult) {
                BaseVideoUrlExtractor.n(nr7.this, extractResult);
            }
        });
        if (nr7Var.isUnsubscribed()) {
            return;
        }
        if (!VideoInfo.isVideoInfoValid(v)) {
            if (aVar != null) {
                nr7Var.onError(new Exception(aVar.l() + " Invalid video info: " + v));
                return;
            }
            nr7Var.onError(new Exception("Invalid video info: " + v));
            return;
        }
        nr7Var.onNext(v);
        nr7Var.onCompleted();
    }

    public final /* synthetic */ void p(a aVar) {
        this.e.remove(aVar.l());
    }

    public abstract List q();

    public c r(a aVar) {
        return s(aVar, 0);
    }

    public c s(a aVar, int i) {
        if (aVar.m()) {
            return h(aVar, i);
        }
        String l = aVar.l();
        c cVar = (c) this.e.get(l);
        if (cVar == null) {
            synchronized (this) {
                try {
                    cVar = (c) this.e.get(l);
                    if (cVar == null) {
                        c j = j(aVar, i);
                        this.e.put(l, j);
                        return j;
                    }
                } finally {
                }
            }
        }
        return cVar;
    }

    public synchronized void t(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.b(str);
    }

    public VideoInfo u(a aVar) {
        return w(aVar, null);
    }

    public final VideoInfo v(a aVar, int i, pd3 pd3Var) {
        VideoInfo w = w(aVar, pd3Var);
        if (w != null) {
            return w;
        }
        for (int i2 = 0; i2 < i; i2++) {
            a.C0405a c = aVar.n().c(true);
            VideoInfo w2 = w(c.b("EXTRACT_FROM_RETRY:" + i2).a(), pd3Var);
            if (w2 != null) {
                return w2;
            }
        }
        return null;
    }

    public VideoInfo w(a aVar, pd3 pd3Var) {
        if (aVar.m()) {
            this.b.b(aVar.l());
        }
        PageContext pageContext = new PageContext();
        pageContext.r(aVar.l());
        pageContext.o(aVar.j());
        pageContext.n("EXTRACT_POS", aVar.k());
        pageContext.n("is_play_mux_enabled", Boolean.valueOf(GlobalConfig.isVideoAudioMuxEnabled()));
        pageContext.n("is_extract_background_web_enabled", Boolean.valueOf(GlobalConfig.isBackgroundWebExtractEnabled()));
        pageContext.m(aVar.i());
        pageContext.n("is_remove_unplayable", Boolean.valueOf(GlobalConfig.isRemoveUnplayableFormats()));
        try {
            ExtractResult a = this.b.a(pageContext, aVar.m(), pd3Var);
            if (a == null) {
                return null;
            }
            return a.j();
        } catch (Throwable th) {
            ExtractResult d = w18.d(th);
            if (d != null && pd3Var != null) {
                pd3Var.a(d);
            }
            ProductionEnv.printStacktrace(th);
            return null;
        }
    }
}
