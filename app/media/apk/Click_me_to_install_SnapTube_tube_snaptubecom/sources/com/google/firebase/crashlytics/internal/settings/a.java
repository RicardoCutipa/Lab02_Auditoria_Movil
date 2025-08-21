package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import o.a67;
import o.bg0;
import o.di1;
import o.ei1;
import o.hi3;
import o.i73;
import o.jb4;
import o.lc1;
import o.o57;
import o.tu7;
import o.u57;
import o.u81;
import o.x57;
import o.z57;
import o.zh2;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a implements x57 {
    public final Context a;
    public final z57 b;
    public final u57 c;
    public final u81 d;
    public final bg0 e;
    public final a67 f;
    public final lc1 g;
    public final AtomicReference h;
    public final AtomicReference i;

    /* renamed from: com.google.firebase.crashlytics.internal.settings.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0263a implements SuccessContinuation {
        public C0263a() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: a */
        public Task then(Void r5) {
            JSONObject a = a.this.f.a(a.this.b, true);
            if (a != null) {
                o57 b = a.this.c.b(a);
                a.this.e.c(b.c, a);
                a.this.q(a, "Loaded settings: ");
                a aVar = a.this;
                aVar.r(aVar.b.f);
                a.this.h.set(b);
                ((TaskCompletionSource) a.this.i.get()).trySetResult(b);
            }
            return Tasks.forResult(null);
        }
    }

    public a(Context context, z57 z57Var, u81 u81Var, u57 u57Var, bg0 bg0Var, a67 a67Var, lc1 lc1Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.h = atomicReference;
        this.i = new AtomicReference(new TaskCompletionSource());
        this.a = context;
        this.b = z57Var;
        this.d = u81Var;
        this.c = u57Var;
        this.e = bg0Var;
        this.f = a67Var;
        this.g = lc1Var;
        atomicReference.set(di1.b(u81Var));
    }

    public static a l(Context context, String str, hi3 hi3Var, i73 i73Var, String str2, String str3, zh2 zh2Var, lc1 lc1Var) {
        String g = hi3Var.g();
        tu7 tu7Var = new tu7();
        return new a(context, new z57(str, hi3Var.h(), hi3Var.i(), hi3Var.j(), hi3Var, CommonUtils.h(CommonUtils.n(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(g).getId()), tu7Var, new u57(tu7Var), new bg0(zh2Var), new ei1(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), i73Var), lc1Var);
    }

    @Override // o.x57
    public Task a() {
        return ((TaskCompletionSource) this.i.get()).getTask();
    }

    @Override // o.x57
    public o57 b() {
        return (o57) this.h.get();
    }

    public boolean k() {
        return !n().equals(this.b.f);
    }

    public final o57 m(SettingsCacheBehavior settingsCacheBehavior) {
        o57 o57Var = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject b = this.e.b();
                if (b != null) {
                    o57 b2 = this.c.b(b);
                    if (b2 != null) {
                        q(b, "Loaded cached settings: ");
                        long a = this.d.a();
                        if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && b2.a(a)) {
                            jb4.f().i("Cached settings have expired.");
                        }
                        try {
                            jb4.f().i("Returning cached settings.");
                            o57Var = b2;
                        } catch (Exception e) {
                            e = e;
                            o57Var = b2;
                            jb4.f().e("Failed to get cached settings", e);
                            return o57Var;
                        }
                    } else {
                        jb4.f().e("Failed to parse cached settings data.", null);
                    }
                } else {
                    jb4.f().b("No cached settings data found.");
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return o57Var;
    }

    public final String n() {
        return CommonUtils.r(this.a).getString("existing_instance_identifier", "");
    }

    public Task o(SettingsCacheBehavior settingsCacheBehavior, Executor executor) {
        o57 m;
        if (!k() && (m = m(settingsCacheBehavior)) != null) {
            this.h.set(m);
            ((TaskCompletionSource) this.i.get()).trySetResult(m);
            return Tasks.forResult(null);
        }
        o57 m2 = m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (m2 != null) {
            this.h.set(m2);
            ((TaskCompletionSource) this.i.get()).trySetResult(m2);
        }
        return this.g.j(executor).onSuccessTask(executor, new C0263a());
    }

    public Task p(Executor executor) {
        return o(SettingsCacheBehavior.USE_CACHE, executor);
    }

    public final void q(JSONObject jSONObject, String str) {
        jb4 f = jb4.f();
        f.b(str + jSONObject.toString());
    }

    public final boolean r(String str) {
        SharedPreferences.Editor edit = CommonUtils.r(this.a).edit();
        edit.putString("existing_instance_identifier", str);
        edit.apply();
        return true;
    }
}
