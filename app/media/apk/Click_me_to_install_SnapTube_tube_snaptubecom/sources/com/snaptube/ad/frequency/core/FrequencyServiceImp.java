package com.snaptube.ad.frequency.core;

import android.content.Context;
import android.os.Bundle;
import com.snaptube.ad.frequency.core.a;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.b;
import o.bu2;
import o.cr3;
import o.cu2;
import o.i14;
import o.ke;
import o.tu2;
import o.vl5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class FrequencyServiceImp {
    public static final FrequencyServiceImp a;
    public static final Context b;
    public static final i14 c;
    public static final a d;
    public static final a.C0364a e;

    static {
        FrequencyServiceImp frequencyServiceImp = new FrequencyServiceImp();
        a = frequencyServiceImp;
        Context appContext = GlobalConfig.getAppContext();
        b = appContext;
        c = b.b(new tu2() { // from class: com.snaptube.ad.frequency.core.FrequencyServiceImp$config$2
            @Override // o.tu2
            @NotNull
            public final bu2 invoke() {
                Context context;
                context = FrequencyServiceImp.b;
                return cu2.d(ke.a(context).q());
            }
        });
        cr3.e(appContext, "appContext");
        a aVar = new a(appContext, frequencyServiceImp.c());
        d = aVar;
        e = aVar.A();
    }

    public final boolean b(Bundle bundle) {
        if (vl5.k(bundle) && ke.a(b).e("internal") <= 1) {
            return true;
        }
        return false;
    }

    public final bu2 c() {
        return (bu2) c.getValue();
    }

    public int d(String str) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return d.A().e(str, null);
    }

    public final a.C0364a e() {
        return e;
    }

    public void f(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        d.n(str, bundle);
    }

    public void g(String str) {
        cr3.f(str, AdFbPostKey.AD_POS);
        d.o(str, true, false);
    }

    public void h(String str, long j) {
        cr3.f(str, AdFbPostKey.AD_POS);
        if (j > c().l(str)) {
            d.o(str, true, true);
        }
    }
}
