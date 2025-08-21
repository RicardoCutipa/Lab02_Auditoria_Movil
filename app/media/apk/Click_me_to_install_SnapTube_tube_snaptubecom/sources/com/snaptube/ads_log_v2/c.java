package com.snaptube.ads_log_v2;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.URLUtil;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import o.e54;
import o.h83;
/* loaded from: classes3.dex */
public class c {
    public final Set a;
    public final Map b;
    public final Handler c;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ h83 a;
        public final /* synthetic */ long b;

        public a(h83 h83Var, long j) {
            this.a = h83Var;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_RESOURCES_IMPRESSION).R(this.a).D(Long.valueOf(this.b)).a());
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ h83 a;
        public final /* synthetic */ long b;

        public b(h83 h83Var, long j) {
            this.a = h83Var;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_IMPRESSION_INTERNAL).R(this.a).f(Long.valueOf(this.b)).a());
        }
    }

    /* renamed from: com.snaptube.ads_log_v2.c$c  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0375c {
        public static final c a = new c();
    }

    /* loaded from: classes3.dex */
    public class d {
        public h83 a;
        public WeakReference b;
        public boolean c;
        public long d = -1;
        public long e = 0;
        public long f = 0;
        public long g = -1;
        public long h = -1;

        public d(View view, h83 h83Var, boolean z) {
            this.b = new WeakReference(view);
            this.a = h83Var;
            this.c = z;
        }
    }

    /* loaded from: classes3.dex */
    public class e extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (c.class) {
                try {
                    Iterator it2 = c.this.a.iterator();
                    while (it2.hasNext()) {
                        if (c.this.f((d) it2.next())) {
                            it2.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c.this.e();
        }

        public e(Looper looper) {
            super(looper);
        }
    }

    public static c h() {
        return C0375c.a;
    }

    public static void k(h83 h83Var, long j) {
        ThreadPool.a(new b(h83Var, j));
    }

    public static void l(h83 h83Var, long j) {
        ThreadPool.a(new a(h83Var, j));
    }

    public void d(String... strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        for (String str : strArr) {
            this.b.put(str, Long.valueOf(currentTimeMillis));
        }
    }

    public final void e() {
        if (i() <= 0) {
            this.c.removeMessages(1);
        } else if (!this.c.hasMessages(1)) {
            this.c.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public final boolean f(d dVar) {
        long j;
        long j2;
        View view = (View) dVar.b.get();
        if (view == null) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (j(view)) {
            long j3 = dVar.d;
            if (j3 <= 0) {
                j2 = 100;
            } else {
                j2 = currentTimeMillis - j3;
            }
            dVar.e += j2;
            String adBannerUrl = dVar.a.getAdBannerUrl();
            if (TextUtils.isEmpty(adBannerUrl) || e54.b().c(adBannerUrl) || ((!TextUtils.isEmpty(adBannerUrl) && !URLUtil.isNetworkUrl(adBannerUrl)) || !dVar.c)) {
                dVar.f += j2;
            }
        }
        if (dVar.e >= 1000 && dVar.g <= 0) {
            dVar.g = currentTimeMillis;
            String adPosParent = dVar.a.getAdPosParent();
            if (!TextUtils.isEmpty(adPosParent) && this.b.containsKey(adPosParent)) {
                j = currentTimeMillis - ((Long) this.b.get(adPosParent)).longValue();
            } else {
                j = 0;
            }
            l(dVar.a, j);
        }
        if (dVar.f >= 1000 && dVar.h <= 0) {
            dVar.h = currentTimeMillis;
            k(dVar.a, currentTimeMillis - dVar.g);
        }
        dVar.d = currentTimeMillis;
        if (dVar.h > 0) {
            return true;
        }
        return false;
    }

    public final boolean g(View view, Rect rect) {
        try {
            if (view.getParent() == null) {
                return false;
            }
            if (!view.getGlobalVisibleRect(rect)) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            ProductionEnv.logException("GetGlobalVisibilityException", e2);
            return false;
        }
    }

    public final int i() {
        int size;
        synchronized (c.class) {
            size = this.a.size();
        }
        return size;
    }

    public final boolean j(View view) {
        if (view.getVisibility() == 0) {
            Rect rect = new Rect();
            if (g(view, rect)) {
                return o(view, rect);
            }
            return false;
        }
        return false;
    }

    public final void m(View view) {
        synchronized (c.class) {
            try {
                Iterator it2 = this.a.iterator();
                while (it2.hasNext()) {
                    View view2 = (View) ((d) it2.next()).b.get();
                    if (view2 == null || view == view2) {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(View view, h83 h83Var, boolean z) {
        if (view != null && h83Var != null) {
            if (h83Var.getAdForm() == AdForm.INTERSTITIAL) {
                return;
            }
            m(view);
            synchronized (c.class) {
                this.a.add(new d(view, h83Var, z));
            }
            e();
            return;
        }
        ProductionEnv.throwExceptForDebugging("NullParamsException", new NullPointerException());
    }

    public final boolean o(View view, Rect rect) {
        if ((rect.right - rect.left) * (rect.bottom - rect.top) > view.getWidth() * view.getHeight() * 0.5f) {
            return true;
        }
        return false;
    }

    public c() {
        this.a = new HashSet();
        this.b = Collections.synchronizedMap(new HashMap());
        this.c = new e(Looper.getMainLooper());
    }
}
