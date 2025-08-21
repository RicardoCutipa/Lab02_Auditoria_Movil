package com.snaptube.premium.shorts.preload;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.coroutines.Continuation;
import o.cr3;
import o.gu4;
import o.it3;
import o.je4;
import o.k24;
import o.li0;
import o.nf1;
import o.nn1;
import o.ph1;
import o.xd0;
import o.xe3;
import o.zd0;
import rx.c;
/* loaded from: classes4.dex */
public final class ShortsPreloadHelper implements xe3 {
    public static final a e = new a(null);
    public final WeakReference a;
    public final xe3 b;
    public int c;
    public final je4 d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ShortsPreloadHelper(WeakReference weakReference, xe3 xe3Var) {
        cr3.f(weakReference, "weakFragment");
        cr3.f(xe3Var, "preloadTrigger");
        this.a = weakReference;
        this.b = xe3Var;
        this.c = -1;
        this.d = new je4(50);
    }

    public final Object d(VideoDetailInfo videoDetailInfo, Continuation continuation) {
        return xd0.g(nn1.b(), new ShortsPreloadHelper$doPreload$2(videoDetailInfo, this, null), continuation);
    }

    public final void e(VideoDetailInfo videoDetailInfo) {
        LifecycleCoroutineScope a2;
        if (this.d.get(videoDetailInfo.n) != null) {
            return;
        }
        MixedListFragment mixedListFragment = (MixedListFragment) this.a.get();
        it3 it3Var = null;
        if (mixedListFragment != null && (a2 = k24.a(mixedListFragment)) != null) {
            it3Var = zd0.d(a2, null, null, new ShortsPreloadHelper$startPreloadTask$1(this, videoDetailInfo, null), 3, null);
        }
        if (it3Var != null) {
            it3 it3Var2 = (it3) this.d.put(videoDetailInfo.n, it3Var);
        }
    }

    public final void f(int i) {
        List list;
        boolean z;
        gu4 o3;
        MixedListFragment mixedListFragment = (MixedListFragment) this.a.get();
        VideoDetailInfo videoDetailInfo = null;
        if (mixedListFragment != null && (o3 = mixedListFragment.o3()) != null) {
            list = o3.t();
        } else {
            list = null;
        }
        if (list != null && i >= 0 && i < list.size() && i > this.c) {
            Object obj = list.get(i);
            cr3.e(obj, "cards[position]");
            VideoDetailInfo g = li0.g((Card) obj);
            if (g != null) {
                String str = g.n;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    videoDetailInfo = g;
                }
                if (videoDetailInfo != null) {
                    this.c = Math.max(this.c, i);
                    e(videoDetailInfo);
                }
            }
        }
    }

    @Override // o.xe3
    public c j2(VideoDetailInfo videoDetailInfo) {
        String str;
        if (videoDetailInfo != null) {
            str = videoDetailInfo.n;
        } else {
            str = null;
        }
        ProductionEnv.d("ShortsPreloadHelper", "startPreload " + str);
        if (videoDetailInfo != null) {
            e(videoDetailInfo);
        }
        return null;
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        String str;
        String str2;
        it3 it3Var;
        if (videoDetailInfo != null) {
            str = videoDetailInfo.n;
        } else {
            str = null;
        }
        ProductionEnv.d("ShortsPreloadHelper", "stopPreload " + str);
        if (videoDetailInfo != null && (str2 = videoDetailInfo.n) != null && (it3Var = (it3) this.d.remove(str2)) != null) {
            cr3.e(it3Var, "remove(it)");
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public /* synthetic */ ShortsPreloadHelper(WeakReference weakReference, xe3 xe3Var, int i, nf1 nf1Var) {
        this(weakReference, (i & 2) != 0 ? ph1.a : xe3Var);
    }
}
