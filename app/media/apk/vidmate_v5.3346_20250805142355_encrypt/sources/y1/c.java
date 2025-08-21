package y1;

import a1.n;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p1.e5;
import p1.j4;
import p1.j5;
import p1.m4;
import p1.y6;
import y1.a;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: c  reason: collision with root package name */
    public static volatile c f4767c;

    /* renamed from: a  reason: collision with root package name */
    public final AppMeasurement f4768a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f4769b;

    public c(AppMeasurement appMeasurement) {
        n.g(appMeasurement);
        this.f4768a = appMeasurement;
        this.f4769b = new ConcurrentHashMap();
    }

    @Override // y1.a
    public final void a(String str) {
        this.f4768a.clearConditionalUserProperty(str, null, null);
    }

    @Override // y1.a
    public final b b(String str, b2.a aVar) {
        boolean z5;
        Object eVar;
        if (!z1.a.a(str)) {
            return null;
        }
        if (!str.isEmpty() && this.f4769b.containsKey(str) && this.f4769b.get(str) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            return null;
        }
        AppMeasurement appMeasurement = this.f4768a;
        if ("fiam".equals(str)) {
            eVar = new z1.c(appMeasurement, aVar);
        } else if (!"crash".equals(str) && !"clx".equals(str)) {
            eVar = null;
        } else {
            eVar = new z1.e(appMeasurement, aVar);
        }
        if (eVar == null) {
            return null;
        }
        this.f4769b.put(str, eVar);
        return new b();
    }

    @Override // y1.a
    public final void c(a.b bVar) {
        boolean z5;
        Object obj;
        String str;
        String str2;
        String str3;
        HashSet hashSet = z1.a.f4839a;
        String str4 = bVar.f4753a;
        if (str4 != null && !str4.isEmpty() && (((obj = bVar.f4755c) == null || c1.a.q(obj) != null) && z1.a.a(str4) && z1.a.c(str4, bVar.f4754b) && (((str = bVar.f4762k) == null || (z1.a.b(str, bVar.f4763l) && z1.a.d(str4, bVar.f4762k, bVar.f4763l))) && (((str2 = bVar.f4759h) == null || (z1.a.b(str2, bVar.f4760i) && z1.a.d(str4, bVar.f4759h, bVar.f4760i))) && ((str3 = bVar.f4757f) == null || (z1.a.b(str3, bVar.f4758g) && z1.a.d(str4, bVar.f4757f, bVar.f4758g))))))) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return;
        }
        AppMeasurement appMeasurement = this.f4768a;
        AppMeasurement.ConditionalUserProperty conditionalUserProperty = new AppMeasurement.ConditionalUserProperty();
        conditionalUserProperty.mOrigin = bVar.f4753a;
        conditionalUserProperty.mActive = bVar.f4765n;
        conditionalUserProperty.mCreationTimestamp = bVar.f4764m;
        conditionalUserProperty.mExpiredEventName = bVar.f4762k;
        if (bVar.f4763l != null) {
            conditionalUserProperty.mExpiredEventParams = new Bundle(bVar.f4763l);
        }
        conditionalUserProperty.mName = bVar.f4754b;
        conditionalUserProperty.mTimedOutEventName = bVar.f4757f;
        if (bVar.f4758g != null) {
            conditionalUserProperty.mTimedOutEventParams = new Bundle(bVar.f4758g);
        }
        conditionalUserProperty.mTimeToLive = bVar.f4761j;
        conditionalUserProperty.mTriggeredEventName = bVar.f4759h;
        if (bVar.f4760i != null) {
            conditionalUserProperty.mTriggeredEventParams = new Bundle(bVar.f4760i);
        }
        conditionalUserProperty.mTriggeredTimestamp = bVar.f4766o;
        conditionalUserProperty.mTriggerEventName = bVar.f4756d;
        conditionalUserProperty.mTriggerTimeout = bVar.e;
        Object obj2 = bVar.f4755c;
        if (obj2 != null) {
            conditionalUserProperty.mValue = c1.a.q(obj2);
        }
        appMeasurement.setConditionalUserProperty(conditionalUserProperty);
    }

    @Override // y1.a
    public final Map d() {
        List<y6> list;
        AppMeasurement appMeasurement = this.f4768a;
        boolean z5 = false;
        if (appMeasurement.f448c) {
            return appMeasurement.f447b.m(null, null, false);
        }
        e5 n6 = appMeasurement.f446a.n();
        n6.d();
        n6.y();
        n6.k().f3775o.b("Getting user properties (FE)");
        j4 i6 = n6.i();
        i6.getClass();
        if (Thread.currentThread() == i6.f3652d) {
            z5 = true;
        }
        if (z5) {
            n6.k().f3767g.b("Cannot get all user properties from analytics worker thread");
            list = Collections.emptyList();
        } else if (u1.a.O()) {
            n6.k().f3767g.b("Cannot get all user properties from main thread");
            list = Collections.emptyList();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            ((m4) n6.f98b).i().v(atomicReference, 5000L, "get user properties", new j5(n6, atomicReference));
            List list2 = (List) atomicReference.get();
            if (list2 == null) {
                n6.k().f3767g.a(Boolean.FALSE, "Timed out waiting for get user properties, includeInternal");
                list = Collections.emptyList();
            } else {
                list = list2;
            }
        }
        d.b bVar = new d.b(list.size());
        for (y6 y6Var : list) {
            bVar.put(y6Var.f4071b, y6Var.h());
        }
        return bVar;
    }

    @Override // y1.a
    public final ArrayList e(String str) {
        ArrayList arrayList = new ArrayList();
        for (AppMeasurement.ConditionalUserProperty conditionalUserProperty : this.f4768a.getConditionalUserProperties(str, "")) {
            HashSet hashSet = z1.a.f4839a;
            a.b bVar = new a.b();
            bVar.f4753a = conditionalUserProperty.mOrigin;
            bVar.f4765n = conditionalUserProperty.mActive;
            bVar.f4764m = conditionalUserProperty.mCreationTimestamp;
            bVar.f4762k = conditionalUserProperty.mExpiredEventName;
            if (conditionalUserProperty.mExpiredEventParams != null) {
                bVar.f4763l = new Bundle(conditionalUserProperty.mExpiredEventParams);
            }
            bVar.f4754b = conditionalUserProperty.mName;
            bVar.f4757f = conditionalUserProperty.mTimedOutEventName;
            if (conditionalUserProperty.mTimedOutEventParams != null) {
                bVar.f4758g = new Bundle(conditionalUserProperty.mTimedOutEventParams);
            }
            bVar.f4761j = conditionalUserProperty.mTimeToLive;
            bVar.f4759h = conditionalUserProperty.mTriggeredEventName;
            if (conditionalUserProperty.mTriggeredEventParams != null) {
                bVar.f4760i = new Bundle(conditionalUserProperty.mTriggeredEventParams);
            }
            bVar.f4766o = conditionalUserProperty.mTriggeredTimestamp;
            bVar.f4756d = conditionalUserProperty.mTriggerEventName;
            bVar.e = conditionalUserProperty.mTriggerTimeout;
            Object obj = conditionalUserProperty.mValue;
            if (obj != null) {
                bVar.f4755c = c1.a.q(obj);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @Override // y1.a
    public final void f(String str) {
        if (!z1.a.a("fcm") || !z1.a.c("fcm", "_ln")) {
            return;
        }
        AppMeasurement appMeasurement = this.f4768a;
        appMeasurement.getClass();
        n.d("fcm");
        if (appMeasurement.f448c) {
            appMeasurement.f447b.k(str);
        } else {
            appMeasurement.f446a.n().H("fcm", "_ln", str);
        }
    }

    @Override // y1.a
    public final void g(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!z1.a.a(str) || !z1.a.b(str2, bundle) || !z1.a.d(str, str2, bundle)) {
            return;
        }
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
        this.f4768a.logEventInternal(str, str2, bundle);
    }

    @Override // y1.a
    public final int h(String str) {
        return this.f4768a.getMaxUserProperties(str);
    }
}
