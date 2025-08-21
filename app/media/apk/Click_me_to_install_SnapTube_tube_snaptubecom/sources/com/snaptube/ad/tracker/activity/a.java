package com.snaptube.ad.tracker.activity;

import android.os.SystemClock;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashMap;
import java.util.Map;
import o.cr3;
import o.nf1;
/* loaded from: classes3.dex */
public final class a {
    public final b a;
    public final String b;
    public C0369a c;
    public C0369a d;
    public C0369a e;
    public C0369a f;
    public boolean g;

    /* renamed from: com.snaptube.ad.tracker.activity.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0369a {
        public long a;
        public long b;

        public C0369a() {
            this(false, 1, null);
        }

        public final void a() {
            this.a += SystemClock.elapsedRealtime() - this.b;
        }

        public final long b() {
            return SystemClock.elapsedRealtime() - this.b;
        }

        public final long c() {
            return this.a;
        }

        public final void d() {
            this.b = -1L;
            this.a = -1L;
        }

        public final void e() {
            this.b = SystemClock.elapsedRealtime();
        }

        public C0369a(boolean z) {
            this.a = -1L;
            this.b = z ? SystemClock.elapsedRealtime() : -1L;
        }

        public /* synthetic */ C0369a(boolean z, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? false : z);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void onLifecycleLeave(Map map);

        void onLifecycleNoTrack(Map map);

        void onLifecycleStart();

        void onLifecycleTrack(Map map);
    }

    public a(b bVar, String str) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cr3.f(str, Format.Fields.TAG);
        this.a = bVar;
        this.b = str;
        this.e = new C0369a(false, 1, null);
        this.f = new C0369a(false, 1, null);
    }

    public final void a() {
        this.c = new C0369a(true);
    }

    public final void b() {
        C0369a c0369a = this.c;
        if (c0369a != null) {
            c0369a.a();
        }
        e();
    }

    public final void c() {
        if (this.d == null) {
            this.d = new C0369a(true);
        }
        this.e.d();
        this.e.e();
        this.f.e();
        this.a.onLifecycleStart();
        this.g = false;
    }

    public final void d(boolean z) {
        C0369a c0369a = this.d;
        if (c0369a != null && c0369a.c() == -1) {
            c0369a.a();
        }
        this.e.a();
        this.f.a();
        if (!z) {
            f();
        }
    }

    public final void e() {
        long j;
        HashMap hashMap = new HashMap();
        C0369a c0369a = this.c;
        long j2 = -1;
        if (c0369a != null) {
            j = c0369a.c();
        } else {
            j = -1;
        }
        hashMap.put(IntentUtil.DURATION, Long.valueOf(j));
        C0369a c0369a2 = this.d;
        if (c0369a2 != null) {
            j2 = c0369a2.c();
        }
        hashMap.put("front_duration_start", Long.valueOf(j2));
        hashMap.put("front_duration_end", Long.valueOf(this.e.c()));
        hashMap.put("front_duration", Long.valueOf(this.f.c()));
        hashMap.put("scene_name", this.b);
        hashMap.put("is_leave_application", Boolean.valueOf(this.g));
        this.a.onLifecycleTrack(hashMap);
    }

    public final void f() {
        long j;
        this.g = true;
        HashMap hashMap = new HashMap();
        C0369a c0369a = this.c;
        if (c0369a != null) {
            j = c0369a.b();
        } else {
            j = -1;
        }
        hashMap.put(IntentUtil.DURATION, Long.valueOf(j));
        hashMap.put("front_duration_end", Long.valueOf(this.e.c()));
        hashMap.put("scene_name", this.b);
        this.a.onLifecycleLeave(hashMap);
    }
}
