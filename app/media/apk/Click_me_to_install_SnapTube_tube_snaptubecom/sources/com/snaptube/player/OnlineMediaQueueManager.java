package com.snaptube.player;

import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.a;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;
import o.cr3;
import o.d61;
import o.fb1;
import o.lc3;
import o.nn1;
import o.ru0;
import o.sh5;
import o.tu2;
import o.u54;
import o.wu0;
import o.z35;
import o.zd0;
import rx.c;
/* loaded from: classes3.dex */
public final class OnlineMediaQueueManager {
    public static final OnlineMediaQueueManager a = new OnlineMediaQueueManager();
    public static Cache b;
    public static u54 c;

    static {
        Cache c2 = ((a) fb1.a(GlobalConfig.getAppContext())).c();
        cr3.e(c2, "get<AppComponent>(Global…tAppContext()).exoCache()");
        b = c2;
        u54 j0 = ((a) fb1.a(GlobalConfig.getAppContext())).j0();
        cr3.e(j0, "get<AppComponent>(Global…xt()).localFileProvider()");
        c = j0;
    }

    public static final Long C() {
        return Long.valueOf(a.p());
    }

    public static final sh5 F(String str) {
        cr3.f(str, "$mediaId");
        return a.D().n(str);
    }

    public static /* synthetic */ void k(OnlineMediaQueueManager onlineMediaQueueManager, List list, boolean z, long j, String str, String str2, int i, Object obj) {
        String str3;
        String str4;
        if ((i & 8) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 16) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        onlineMediaQueueManager.j(list, z, j, str3, str4);
    }

    public static /* synthetic */ void n(OnlineMediaQueueManager onlineMediaQueueManager, sh5 sh5Var, boolean z, boolean z2, tu2 tu2Var, long j, String str, int i, Object obj) {
        boolean z3;
        boolean z4;
        tu2 tu2Var2;
        long j2;
        if ((i & 2) != 0) {
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 4) != 0) {
            z4 = true;
        } else {
            z4 = z2;
        }
        String str2 = null;
        if ((i & 8) != 0) {
            tu2Var2 = null;
        } else {
            tu2Var2 = tu2Var;
        }
        if ((i & 16) != 0) {
            j2 = -1;
        } else {
            j2 = j;
        }
        if ((i & 32) == 0) {
            str2 = str;
        }
        onlineMediaQueueManager.m(sh5Var, z3, z4, tu2Var2, j2, str2);
    }

    public static final List y() {
        return a.D().k();
    }

    public final sh5 A() {
        return D().a0();
    }

    public final c B() {
        c K = c.K(new Callable() { // from class: o.jh5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Long C;
                C = OnlineMediaQueueManager.C();
                return C;
            }
        });
        cr3.e(K, "fromCallable { blockGetMediaCount() }");
        return K;
    }

    public final lc3 D() {
        lc3 C = PhoenixApplication.B().C();
        cr3.e(C, "getInstance().mediaDB");
        return C;
    }

    public final c E(final String str) {
        cr3.f(str, "mediaId");
        c K = c.K(new Callable() { // from class: o.lh5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                sh5 F;
                F = OnlineMediaQueueManager.F(str);
                return F;
            }
        });
        cr3.e(K, "fromCallable { getMediaD…nlineMediaInfo(mediaId) }");
        return K;
    }

    public final List G(long j, int i) {
        return D().O(j, i);
    }

    public final List H(long j, int i) {
        return D().t(j, i);
    }

    public final boolean I(long j, String str, String str2) {
        cr3.f(str2, "referrerUrl");
        if (z35.B(GlobalConfig.getAppContext())) {
            return true;
        }
        return J(j, str, str2);
    }

    public final boolean J(long j, String str, String str2) {
        cr3.f(str2, "referrerUrl");
        if ((str != null && j == b.getCachedLength(str, 0L, j)) || !TextUtils.isEmpty(c.a(str2))) {
            return true;
        }
        return false;
    }

    public final boolean K(long j) {
        if (j >= Config.e1()) {
            return true;
        }
        return false;
    }

    public final boolean L() {
        return K(p());
    }

    public final void M(List list, Object obj, int i) {
        int indexOf = list.indexOf(obj);
        if (indexOf < 0) {
            return;
        }
        list.remove(indexOf);
        if (indexOf >= i) {
            list.add(i, obj);
        } else {
            list.add(i - 1, obj);
        }
    }

    public final void N(String str) {
        List list;
        lc3 D = D();
        if (D.n(str) == null) {
            return;
        }
        List<sh5> k = D.k();
        if (k != null) {
            ArrayList arrayList = new ArrayList(wu0.t(k, 10));
            for (sh5 sh5Var : k) {
                arrayList.add(sh5Var.j());
            }
            list = CollectionsKt___CollectionsKt.M0(arrayList);
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            String E0 = Config.E0();
            if (E0.length() == 0) {
                E0 = (String) list.get(0);
            }
            cr3.e(E0, "getLastOnlineAudioMediaI…Empty { onlineMedias[0] }");
            M(list, str, list.indexOf(E0) + 1);
            D.y(list);
        }
    }

    public final void j(List list, boolean z, long j, String str, String str2) {
        cr3.f(list, "medias");
        if (ru0.c(list)) {
            return;
        }
        if (list.size() == 1) {
            m((sh5) CollectionsKt___CollectionsKt.X(list), z, true, null, -1L, str2);
            return;
        }
        zd0.d(d61.a(nn1.b()), null, null, new OnlineMediaQueueManager$addPlayListToQueue$1(r(list), new Ref$IntRef(), str, j, str2, z, null), 3, null);
    }

    public final void l(sh5 sh5Var) {
        cr3.f(sh5Var, "media");
        n(this, sh5Var, false, false, null, 0L, null, 62, null);
    }

    public final void m(sh5 sh5Var, boolean z, boolean z2, tu2 tu2Var, long j, String str) {
        cr3.f(sh5Var, "media");
        if (sh5Var.p()) {
            zd0.d(d61.a(nn1.b()), null, null, new OnlineMediaQueueManager$addToQueue$1(tu2Var, sh5Var, z2, j, str, z, null), 3, null);
            return;
        }
        ProductionEnv.throwExceptForDebugging("IllegalParamsException", new IllegalArgumentException("media info is invalid:" + sh5Var));
    }

    public final int o(List list, lc3 lc3Var) {
        return lc3Var.T(list);
    }

    public final long p() {
        return D().S();
    }

    public final void q() {
        zd0.d(d61.a(nn1.b()), null, null, new OnlineMediaQueueManager$clear$1(null), 3, null);
    }

    public final List r(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (linkedHashSet.add(((sh5) obj).j())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.M0(arrayList);
    }

    public final void s(String str) {
        cr3.f(str, "mediaId");
        zd0.d(d61.a(nn1.b()), null, null, new OnlineMediaQueueManager$deleteFromQueue$1(str, null), 3, null);
    }

    public final void t(List list, lc3 lc3Var) {
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((sh5) it2.next()).j());
        }
        for (String str : CollectionsKt___CollectionsKt.O0(arrayList)) {
            lc3Var.F(str);
        }
    }

    public final int u(List list, List list2, lc3 lc3Var) {
        if (list2 != null && !list2.isEmpty()) {
            String E0 = Config.E0();
            cr3.e(E0, "getLastOnlineAudioMediaId()");
            if (TextUtils.isEmpty(E0)) {
                E0 = ((sh5) CollectionsKt___CollectionsKt.X(list)).j();
                Config.T5(E0);
            }
            Iterator it2 = list2.iterator();
            int i = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (cr3.a(((sh5) it2.next()).j(), E0)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                t(list, lc3Var);
                return lc3Var.T(list);
            }
            List<sh5> subList = list2.subList(i + 1, list2.size());
            ArrayList arrayList = new ArrayList(wu0.t(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList.add(((sh5) it3.next()).j());
            }
            ArrayList arrayList2 = new ArrayList(wu0.t(subList, 10));
            for (sh5 sh5Var : subList) {
                arrayList2.add(sh5Var.j());
            }
            for (String str : CollectionsKt___CollectionsKt.O0(CollectionsKt___CollectionsKt.r0(arrayList, arrayList2))) {
                lc3Var.F(str);
            }
            int T = lc3Var.T(list);
            for (sh5 sh5Var2 : subList) {
                sh5Var2.s();
            }
            lc3Var.T(subList);
            return T;
        }
        return lc3Var.T(list);
    }

    public final long v(String str) {
        return D().e(str);
    }

    public final List w() {
        List k = D().k();
        cr3.e(k, "getMediaDb().allOnlineMedias");
        return k;
    }

    public final c x() {
        c K = c.K(new Callable() { // from class: o.kh5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List y;
                y = OnlineMediaQueueManager.y();
                return y;
            }
        });
        cr3.e(K, "fromCallable { getMediaDb().allOnlineMedias }");
        return K;
    }

    public final List z(long j, int i) {
        return D().r(j, i);
    }
}
