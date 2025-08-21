package com.snaptube.ad.tracker.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.ad.tracker.activity.a;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.nf1;
import o.ta7;
/* loaded from: classes3.dex */
public final class AdActivityTracker {
    public static final a h = new a(null);
    public final a.b a;
    public List b;
    public b c;
    public Application d;
    public String e;
    public int f;
    public long g;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/snaptube/ad/tracker/activity/AdActivityTracker$TrackLifecycle;", "Lo/jg1;", "Landroid/app/Activity;", "activity", "Lcom/snaptube/ad/tracker/activity/a$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", Format.Fields.TAG, "<init>", "(Landroid/app/Activity;Lcom/snaptube/ad/tracker/activity/a$b;Ljava/lang/String;)V", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onStart", "onStop", "onDestroy", "a", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Lcom/snaptube/ad/tracker/activity/a;", "b", "Lcom/snaptube/ad/tracker/activity/a;", "tracker", "ad_tracker_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class TrackLifecycle implements jg1 {
        public final Activity a;
        public final com.snaptube.ad.tracker.activity.a b;

        public TrackLifecycle(Activity activity, a.b bVar, String str) {
            cr3.f(activity, "activity");
            cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            cr3.f(str, Format.Fields.TAG);
            this.a = activity;
            this.b = new com.snaptube.ad.tracker.activity.a(bVar, str);
        }

        @Override // o.jg1
        public /* synthetic */ void F(j24 j24Var) {
            ig1.c(this, j24Var);
        }

        @Override // o.jg1
        public /* synthetic */ void M(j24 j24Var) {
            ig1.d(this, j24Var);
        }

        @Override // o.jg1
        public void onDestroy(j24 j24Var) {
            cr3.f(j24Var, "owner");
            this.b.b();
        }

        @Override // o.jg1
        public void onStart(j24 j24Var) {
            cr3.f(j24Var, "owner");
            this.b.c();
        }

        @Override // o.jg1
        public void onStop(j24 j24Var) {
            cr3.f(j24Var, "owner");
            this.b.d(this.a.isFinishing());
        }

        @Override // o.jg1
        public void u(j24 j24Var) {
            cr3.f(j24Var, "owner");
            this.b.a();
        }
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentActivity fragmentActivity, a.b bVar) {
            cr3.f(fragmentActivity, "activity");
            cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            String simpleName = fragmentActivity.getClass().getSimpleName();
            cr3.e(simpleName, "activity.javaClass.simpleName");
            lifecycle.a(new TrackLifecycle(fragmentActivity, bVar, simpleName));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public final class b extends ta7 {
        public final Map a = new LinkedHashMap();
        public boolean b;

        public b() {
        }

        public final boolean a() {
            return this.b;
        }

        public final boolean b() {
            return !this.a.isEmpty();
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            cr3.f(activity, "activity");
            List list = AdActivityTracker.this.b;
            if (list != null && list.contains(activity.getClass())) {
                Map map = this.a;
                a.b f = AdActivityTracker.this.f();
                String simpleName = activity.getClass().getSimpleName();
                cr3.e(simpleName, "activity.javaClass.simpleName");
                com.snaptube.ad.tracker.activity.a aVar = new com.snaptube.ad.tracker.activity.a(f, simpleName);
                aVar.a();
                map.put(activity, aVar);
                this.b = true;
            }
            if (AdActivityTracker.this.f <= 5) {
                AdActivityTracker adActivityTracker = AdActivityTracker.this;
                String str = adActivityTracker.e;
                String simpleName2 = activity.getClass().getSimpleName();
                adActivityTracker.e = str + simpleName2 + "|";
            }
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Application application;
            cr3.f(activity, "activity");
            com.snaptube.ad.tracker.activity.a aVar = (com.snaptube.ad.tracker.activity.a) this.a.get(activity);
            if (aVar != null) {
                AdActivityTracker adActivityTracker = AdActivityTracker.this;
                aVar.b();
                this.a.remove(activity);
                if (this.a.isEmpty() && (application = adActivityTracker.d) != null) {
                    application.unregisterActivityLifecycleCallbacks(this);
                }
            }
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            cr3.f(activity, "activity");
            com.snaptube.ad.tracker.activity.a aVar = (com.snaptube.ad.tracker.activity.a) this.a.get(activity);
            if (aVar != null) {
                aVar.c();
            }
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            cr3.f(activity, "activity");
            com.snaptube.ad.tracker.activity.a aVar = (com.snaptube.ad.tracker.activity.a) this.a.get(activity);
            if (aVar != null) {
                aVar.d(activity.isFinishing());
            }
        }
    }

    public AdActivityTracker(a.b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = bVar;
        this.c = new b();
        this.e = "";
        this.g = -1L;
    }

    public static final void g(FragmentActivity fragmentActivity, a.b bVar) {
        h.a(fragmentActivity, bVar);
    }

    public final a.b f() {
        return this.a;
    }

    public final void h(Context context, List list) {
        cr3.f(context, "context");
        this.b = list;
        Context applicationContext = context.getApplicationContext();
        cr3.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        this.d = application;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.c);
        }
        this.g = SystemClock.elapsedRealtime();
    }

    public final void i() {
        Application application;
        if (!this.c.b() && (application = this.d) != null) {
            application.unregisterActivityLifecycleCallbacks(this.c);
        }
        if (!this.c.a()) {
            long j = -1;
            if (this.g != -1) {
                j = SystemClock.elapsedRealtime() - this.g;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(IntentUtil.DURATION, Long.valueOf(j));
            hashMap.put("error", this.e);
            this.a.onLifecycleNoTrack(hashMap);
        }
    }
}
