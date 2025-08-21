package com.google.android.gms.measurement;

import a1.n;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import d.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import n1.hb;
import p1.c7;
import p1.e5;
import p1.j4;
import p1.m4;
import p1.n5;
import p1.o5;
import p1.r5;
import p1.y5;
import p1.y6;
import p1.z5;
import r0.e;
import u1.a;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
@Deprecated
/* loaded from: classes.dex */
public class AppMeasurement {

    /* renamed from: d  reason: collision with root package name */
    public static volatile AppMeasurement f445d;

    /* renamed from: a  reason: collision with root package name */
    public final m4 f446a;

    /* renamed from: b  reason: collision with root package name */
    public final r5 f447b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f448c;

    /* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
    /* loaded from: classes.dex */
    public static class ConditionalUserProperty {
        @Keep
        public boolean mActive;
        @Keep
        public String mAppId;
        @Keep
        public long mCreationTimestamp;
        @Keep
        public String mExpiredEventName;
        @Keep
        public Bundle mExpiredEventParams;
        @Keep
        public String mName;
        @Keep
        public String mOrigin;
        @Keep
        public long mTimeToLive;
        @Keep
        public String mTimedOutEventName;
        @Keep
        public Bundle mTimedOutEventParams;
        @Keep
        public String mTriggerEventName;
        @Keep
        public long mTriggerTimeout;
        @Keep
        public String mTriggeredEventName;
        @Keep
        public Bundle mTriggeredEventParams;
        @Keep
        public long mTriggeredTimestamp;
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            n.g(bundle);
            this.mAppId = (String) a.F(bundle, "app_id", String.class, null);
            this.mOrigin = (String) a.F(bundle, "origin", String.class, null);
            this.mName = (String) a.F(bundle, "name", String.class, null);
            this.mValue = a.F(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) a.F(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) a.F(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) a.F(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) a.F(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) a.F(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) a.F(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) a.F(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) a.F(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) a.F(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) a.F(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) a.F(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) a.F(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString("app_id", str);
            }
            String str2 = this.mOrigin;
            if (str2 != null) {
                bundle.putString("origin", str2);
            }
            String str3 = this.mName;
            if (str3 != null) {
                bundle.putString("name", str3);
            }
            Object obj = this.mValue;
            if (obj != null) {
                a.K(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString("trigger_event_name", str4);
            }
            bundle.putLong("trigger_timeout", this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString("timed_out_event_name", str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle("timed_out_event_params", bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString("triggered_event_name", str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle("triggered_event_params", bundle3);
            }
            bundle.putLong("time_to_live", this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString("expired_event_name", str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle("expired_event_params", bundle4);
            }
            bundle.putLong("creation_timestamp", this.mCreationTimestamp);
            bundle.putBoolean("active", this.mActive);
            bundle.putLong("triggered_timestamp", this.mTriggeredTimestamp);
            return bundle;
        }
    }

    public AppMeasurement(m4 m4Var) {
        n.g(m4Var);
        this.f446a = m4Var;
        this.f447b = null;
        this.f448c = false;
    }

    public static AppMeasurement a(Context context, Bundle bundle) {
        if (f445d == null) {
            synchronized (AppMeasurement.class) {
                if (f445d == null) {
                    r5 b6 = b(context, bundle);
                    if (b6 != null) {
                        f445d = new AppMeasurement(b6);
                    } else {
                        f445d = new AppMeasurement(m4.a(context, new hb(0L, 0L, true, null, null, null, bundle), null));
                    }
                }
            }
        }
        return f445d;
    }

    public static r5 b(Context context, Bundle bundle) {
        return (r5) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, bundle);
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f445d == null) {
            synchronized (AppMeasurement.class) {
                if (f445d == null) {
                    r5 b6 = b(context, null);
                    if (b6 != null) {
                        f445d = new AppMeasurement(b6);
                    } else {
                        f445d = new AppMeasurement(m4.a(context, new hb(0L, 0L, true, null, null, null, null), null));
                    }
                }
            }
        }
        return f445d;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        if (this.f448c) {
            this.f447b.h(str);
            return;
        }
        p1.a u5 = this.f446a.u();
        this.f446a.f3788n.getClass();
        u5.z(SystemClock.elapsedRealtime(), str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (this.f448c) {
            this.f447b.n(str, str2, bundle);
            return;
        }
        e5 n6 = this.f446a.n();
        n6.d();
        ((a) n6.j()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        n.d(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        n6.i().a(new e(n6, bundle2, 3));
    }

    @Keep
    public void clearConditionalUserPropertyAs(String str, String str2, String str3, Bundle bundle) {
        if (this.f448c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        e5 n6 = this.f446a.n();
        n6.getClass();
        n.d(str);
        n6.b();
        throw null;
    }

    @Keep
    public void endAdUnitExposure(String str) {
        if (this.f448c) {
            this.f447b.l(str);
            return;
        }
        p1.a u5 = this.f446a.u();
        this.f446a.f3788n.getClass();
        u5.D(SystemClock.elapsedRealtime(), str);
    }

    @Keep
    public long generateEventId() {
        if (this.f448c) {
            return this.f447b.e();
        }
        return this.f446a.o().t0();
    }

    @Keep
    public String getAppInstanceId() {
        if (this.f448c) {
            return this.f447b.c();
        }
        e5 n6 = this.f446a.n();
        n6.d();
        return n6.f3511h.get();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        boolean z5;
        List<Bundle> i02;
        int i6 = 0;
        if (this.f448c) {
            i02 = this.f447b.g(str, str2);
        } else {
            e5 n6 = this.f446a.n();
            n6.d();
            j4 i7 = n6.i();
            i7.getClass();
            if (Thread.currentThread() == i7.f3652d) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                n6.k().f3767g.b("Cannot get conditional user properties from analytics worker thread");
                i02 = new ArrayList<>(0);
            } else if (a.O()) {
                n6.k().f3767g.b("Cannot get conditional user properties from main thread");
                i02 = new ArrayList<>(0);
            } else {
                AtomicReference atomicReference = new AtomicReference();
                ((m4) n6.f98b).i().v(atomicReference, 5000L, "get conditional user properties", new o5(n6, atomicReference, str, str2));
                List list = (List) atomicReference.get();
                if (list == null) {
                    n6.k().f3767g.a(null, "Timed out waiting for get conditional user properties");
                    i02 = new ArrayList<>();
                } else {
                    i02 = c7.i0(list);
                }
            }
        }
        if (i02 != null) {
            i6 = i02.size();
        }
        ArrayList arrayList = new ArrayList(i6);
        for (Bundle bundle : i02) {
            arrayList.add(new ConditionalUserProperty(bundle));
        }
        return arrayList;
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserPropertiesAs(String str, String str2, String str3) {
        if (this.f448c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        e5 n6 = this.f446a.n();
        n6.getClass();
        n.d(str);
        n6.b();
        throw null;
    }

    @Keep
    public String getCurrentScreenClass() {
        if (this.f448c) {
            return this.f447b.b();
        }
        y5 q6 = ((m4) this.f446a.n().f98b).q();
        q6.d();
        z5 z5Var = q6.e;
        if (z5Var != null) {
            return z5Var.f4085b;
        }
        return null;
    }

    @Keep
    public String getCurrentScreenName() {
        if (this.f448c) {
            return this.f447b.a();
        }
        y5 q6 = ((m4) this.f446a.n().f98b).q();
        q6.d();
        z5 z5Var = q6.e;
        if (z5Var != null) {
            return z5Var.f4084a;
        }
        return null;
    }

    @Keep
    public String getGmpAppId() {
        if (this.f448c) {
            return this.f447b.d();
        }
        return this.f446a.n().M();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        if (this.f448c) {
            return this.f447b.i(str);
        }
        this.f446a.n();
        n.d(str);
        return 25;
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z5) {
        boolean z6;
        if (this.f448c) {
            return this.f447b.m(str, str2, z5);
        }
        e5 n6 = this.f446a.n();
        n6.d();
        j4 i6 = n6.i();
        i6.getClass();
        if (Thread.currentThread() == i6.f3652d) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            n6.k().f3767g.b("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        } else if (a.O()) {
            n6.k().f3767g.b("Cannot get user properties from main thread");
            return Collections.emptyMap();
        } else {
            AtomicReference atomicReference = new AtomicReference();
            ((m4) n6.f98b).i().v(atomicReference, 5000L, "get user properties", new n5(n6, atomicReference, str, str2, z5));
            List<y6> list = (List) atomicReference.get();
            if (list == null) {
                n6.k().f3767g.a(Boolean.valueOf(z5), "Timed out waiting for handle get user properties, includeInternal");
                return Collections.emptyMap();
            }
            b bVar = new b(list.size());
            for (y6 y6Var : list) {
                bVar.put(y6Var.f4071b, y6Var.h());
            }
            return bVar;
        }
    }

    @Keep
    public Map<String, Object> getUserPropertiesAs(String str, String str2, String str3, boolean z5) {
        if (this.f448c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        e5 n6 = this.f446a.n();
        n6.getClass();
        n.d(str);
        n6.b();
        throw null;
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f448c) {
            this.f447b.o(str, str2, bundle);
        } else {
            this.f446a.n().D(str, str2, bundle);
        }
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        n.g(conditionalUserProperty);
        if (this.f448c) {
            this.f447b.f(conditionalUserProperty.a());
            return;
        }
        e5 n6 = this.f446a.n();
        Bundle a6 = conditionalUserProperty.a();
        ((a) n6.j()).getClass();
        n6.B(a6, System.currentTimeMillis());
    }

    @Keep
    public void setConditionalUserPropertyAs(ConditionalUserProperty conditionalUserProperty) {
        n.g(conditionalUserProperty);
        if (this.f448c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        e5 n6 = this.f446a.n();
        Bundle a6 = conditionalUserProperty.a();
        n6.getClass();
        n.d(a6.getString("app_id"));
        n6.b();
        throw null;
    }

    public AppMeasurement(r5 r5Var) {
        this.f447b = r5Var;
        this.f446a = null;
        this.f448c = true;
    }
}
