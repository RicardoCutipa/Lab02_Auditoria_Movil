package com.snaptube.ad.mediation.repository;

import android.util.Log;
import androidx.lifecycle.LiveData;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.base.ktx.AdFrequencyControlService;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.Result;
import kotlin.c;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.c61;
import o.cr3;
import o.d61;
import o.i14;
import o.it3;
import o.nf1;
import o.nn1;
import o.tb;
import o.tu2;
import o.vb;
import o.xd0;
import o.xp4;
import o.ys7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdRepositoryServiceImpl implements tb {
    public static final a b = new a(null);
    public final i14 a = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.repository.AdRepositoryServiceImpl$internalScope$2
        @Override // o.tu2
        @NotNull
        public final c61 invoke() {
            return d61.a(nn1.b().plus(ys7.b(null, 1, null)));
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends xp4 {
        public final /* synthetic */ Ref$ObjectRef m;

        public b(Ref$ObjectRef ref$ObjectRef) {
            this.m = ref$ObjectRef;
        }

        @Override // o.xp4, androidx.lifecycle.LiveData
        public void l() {
            super.l();
            it3 it3Var = (it3) this.m.element;
            if (it3Var != null) {
                it3.a.a(it3Var, null, 1, null);
            }
        }
    }

    @Override // o.tb
    public void a(String str, tu2 tu2Var) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(tu2Var, "action");
        AdRepositoryManager.k.a(vb.e.a(str).b()).t(tu2Var);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, o.it3] */
    @Override // o.tb
    public LiveData b(vb vbVar, long j) {
        cr3.f(vbVar, AdActivity.REQUEST_KEY_EXTRA);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        b bVar = new b(ref$ObjectRef);
        ref$ObjectRef.element = xd0.d(f(), null, null, new AdRepositoryServiceImpl$getAd$5$1(vbVar, j, bVar, null), 3, null);
        return bVar;
    }

    @Override // o.tb
    public void c(vb vbVar) {
        cr3.f(vbVar, AdActivity.REQUEST_KEY_EXTRA);
        AdRepositoryManager.v(AdRepositoryManager.k.a(vbVar.b()), vbVar, 0, 2, null);
    }

    @Override // o.tb
    public boolean d(String str) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return AdRepositoryManager.k.a(vb.e.a(str).b()).w();
    }

    @Override // o.tb
    public PubnativeAdModel e(vb vbVar) {
        Object m508constructorimpl;
        cr3.f(vbVar, AdActivity.REQUEST_KEY_EXTRA);
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(Boolean.valueOf(AdFrequencyControlService.c(AdFrequencyControlService.f.a(), vbVar.d(), null, 2, null)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(c.a(th));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
            return null;
        }
        PubnativeAdModel l = AdRepositoryManager.k.a(vbVar.b()).l(vbVar);
        if (l != null) {
            l.setRealAdPos(vbVar.d());
        }
        String d = vbVar.d();
        Log.d("AdRepositoryService", d + " sync getAd = " + l);
        return l;
    }

    public final c61 f() {
        return (c61) this.a.getValue();
    }
}
