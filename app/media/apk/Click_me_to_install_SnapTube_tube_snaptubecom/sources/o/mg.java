package o;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzef;
import com.google.android.gms.internal.measurement.zzjb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzgz;
import com.google.android.gms.measurement.internal.zziq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import o.lg;
/* loaded from: classes2.dex */
public class mg implements lg {
    public static volatile lg c;
    public final AppMeasurementSdk a;
    public final Map b;

    /* loaded from: classes2.dex */
    public class a implements lg.a {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }
    }

    public mg(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.a = appMeasurementSdk;
        this.b = new ConcurrentHashMap();
    }

    public static lg h(rj2 rj2Var, Context context, or7 or7Var) {
        Preconditions.checkNotNull(rj2Var);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(or7Var);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (c == null) {
            synchronized (mg.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (rj2Var.t()) {
                            or7Var.a(nc1.class, new Executor() { // from class: o.ek9
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new v42() { // from class: o.ik9
                                @Override // o.v42
                                public final void a(m42 m42Var) {
                                    mg.i(m42Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", rj2Var.s());
                        }
                        c = new mg(zzef.zzg(context, null, null, null, bundle).zzd());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static /* synthetic */ void i(m42 m42Var) {
        throw null;
    }

    @Override // o.lg
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (jk9.d(str) && jk9.b(str2, bundle) && jk9.a(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.a.logEvent(str, str2, bundle);
        }
    }

    @Override // o.lg
    public void b(lg.c cVar) {
        String str;
        zzjb zzjbVar = jk9.a;
        if (cVar != null && (str = cVar.a) != null && !str.isEmpty()) {
            Object obj = cVar.c;
            if ((obj == null || zziq.zza(obj) != null) && jk9.d(str) && jk9.e(str, cVar.b)) {
                String str2 = cVar.k;
                if (str2 == null || (jk9.b(str2, cVar.l) && jk9.a(str, cVar.k, cVar.l))) {
                    String str3 = cVar.h;
                    if (str3 == null || (jk9.b(str3, cVar.i) && jk9.a(str, cVar.h, cVar.i))) {
                        String str4 = cVar.f;
                        if (str4 == null || (jk9.b(str4, cVar.g) && jk9.a(str, cVar.f, cVar.g))) {
                            AppMeasurementSdk appMeasurementSdk = this.a;
                            Bundle bundle = new Bundle();
                            String str5 = cVar.a;
                            if (str5 != null) {
                                bundle.putString("origin", str5);
                            }
                            String str6 = cVar.b;
                            if (str6 != null) {
                                bundle.putString("name", str6);
                            }
                            Object obj2 = cVar.c;
                            if (obj2 != null) {
                                zzgz.zzb(bundle, obj2);
                            }
                            String str7 = cVar.d;
                            if (str7 != null) {
                                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str7);
                            }
                            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, cVar.e);
                            String str8 = cVar.f;
                            if (str8 != null) {
                                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, str8);
                            }
                            Bundle bundle2 = cVar.g;
                            if (bundle2 != null) {
                                bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, bundle2);
                            }
                            String str9 = cVar.h;
                            if (str9 != null) {
                                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, str9);
                            }
                            Bundle bundle3 = cVar.i;
                            if (bundle3 != null) {
                                bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, bundle3);
                            }
                            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, cVar.j);
                            String str10 = cVar.k;
                            if (str10 != null) {
                                bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str10);
                            }
                            Bundle bundle4 = cVar.l;
                            if (bundle4 != null) {
                                bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle4);
                            }
                            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, cVar.m);
                            bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, cVar.n);
                            bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, cVar.f600o);
                            appMeasurementSdk.setConditionalUserProperty(bundle);
                        }
                    }
                }
            }
        }
    }

    @Override // o.lg
    public void c(String str, String str2, Object obj) {
        if (!jk9.d(str) || !jk9.e(str, str2)) {
            return;
        }
        this.a.setUserProperty(str, str2, obj);
    }

    @Override // o.lg
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 != null && !jk9.b(str2, bundle)) {
            return;
        }
        this.a.clearConditionalUserProperty(str, str2, bundle);
    }

    @Override // o.lg
    public Map d(boolean z) {
        return this.a.getUserProperties(null, null, z);
    }

    @Override // o.lg
    public lg.a e(String str, lg.b bVar) {
        Object obj;
        Preconditions.checkNotNull(bVar);
        if (!jk9.d(str) || j(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.a;
        if ("fiam".equals(str)) {
            obj = new nk9(appMeasurementSdk, bVar);
        } else if ("clx".equals(str)) {
            obj = new pk9(appMeasurementSdk, bVar);
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        this.b.put(str, obj);
        return new a(str);
    }

    @Override // o.lg
    public int f(String str) {
        return this.a.getMaxUserProperties(str);
    }

    @Override // o.lg
    public List g(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.a.getConditionalUserProperties(str, str2)) {
            zzjb zzjbVar = jk9.a;
            Preconditions.checkNotNull(bundle);
            lg.c cVar = new lg.c();
            cVar.a = (String) Preconditions.checkNotNull((String) zzgz.zza(bundle, "origin", String.class, null));
            cVar.b = (String) Preconditions.checkNotNull((String) zzgz.zza(bundle, "name", String.class, null));
            cVar.c = zzgz.zza(bundle, "value", Object.class, null);
            cVar.d = (String) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
            cVar.e = ((Long) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L)).longValue();
            cVar.f = (String) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
            cVar.g = (Bundle) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
            cVar.h = (String) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
            cVar.i = (Bundle) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
            cVar.j = ((Long) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L)).longValue();
            cVar.k = (String) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
            cVar.l = (Bundle) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
            cVar.n = ((Boolean) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.m = ((Long) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.class, 0L)).longValue();
            cVar.f600o = ((Long) zzgz.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final boolean j(String str) {
        if (!str.isEmpty() && this.b.containsKey(str) && this.b.get(str) != null) {
            return true;
        }
        return false;
    }
}
