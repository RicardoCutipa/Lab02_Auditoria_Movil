package p1;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;
import w0.a;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class w3 extends x4 {
    public static final Pair<String, Long> F = new Pair<>("", 0L);
    public z3 A;
    public final b4 B;
    public final b4 C;
    public final z3 D;
    public final a4 E;

    /* renamed from: d  reason: collision with root package name */
    public SharedPreferences f4017d;
    public c4 e;

    /* renamed from: f  reason: collision with root package name */
    public final z3 f4018f;

    /* renamed from: g  reason: collision with root package name */
    public final z3 f4019g;

    /* renamed from: h  reason: collision with root package name */
    public final z3 f4020h;

    /* renamed from: i  reason: collision with root package name */
    public final z3 f4021i;

    /* renamed from: j  reason: collision with root package name */
    public final z3 f4022j;

    /* renamed from: k  reason: collision with root package name */
    public final z3 f4023k;

    /* renamed from: l  reason: collision with root package name */
    public final z3 f4024l;

    /* renamed from: m  reason: collision with root package name */
    public final b4 f4025m;

    /* renamed from: n  reason: collision with root package name */
    public String f4026n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4027o;

    /* renamed from: p  reason: collision with root package name */
    public long f4028p;

    /* renamed from: q  reason: collision with root package name */
    public final z3 f4029q;

    /* renamed from: r  reason: collision with root package name */
    public final z3 f4030r;

    /* renamed from: s  reason: collision with root package name */
    public final y3 f4031s;

    /* renamed from: t  reason: collision with root package name */
    public final b4 f4032t;

    /* renamed from: u  reason: collision with root package name */
    public final y3 f4033u;

    /* renamed from: v  reason: collision with root package name */
    public final y3 f4034v;

    /* renamed from: w  reason: collision with root package name */
    public final z3 f4035w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f4036x;

    /* renamed from: y  reason: collision with root package name */
    public y3 f4037y;

    /* renamed from: z  reason: collision with root package name */
    public y3 f4038z;

    public w3(m4 m4Var) {
        super(m4Var);
        this.f4018f = new z3(this, "last_upload", 0L);
        this.f4019g = new z3(this, "last_upload_attempt", 0L);
        this.f4020h = new z3(this, "backoff", 0L);
        this.f4021i = new z3(this, "last_delete_stale", 0L);
        this.f4029q = new z3(this, "time_before_start", 10000L);
        this.f4030r = new z3(this, "session_timeout", 1800000L);
        this.f4031s = new y3(this, "start_new_session", true);
        this.f4035w = new z3(this, "last_pause_time", 0L);
        this.f4032t = new b4(this, "non_personalized_ads");
        this.f4033u = new y3(this, "use_dynamite_api", false);
        this.f4034v = new y3(this, "allow_remote_dynamite", false);
        this.f4022j = new z3(this, "midnight_offset", 0L);
        this.f4023k = new z3(this, "first_open_time", 0L);
        this.f4024l = new z3(this, "app_install_time", 0L);
        this.f4025m = new b4(this, "app_instance_id");
        this.f4037y = new y3(this, "app_backgrounded", false);
        this.f4038z = new y3(this, "deep_link_retrieval_complete", false);
        this.A = new z3(this, "deep_link_retrieval_attempts", 0L);
        this.B = new b4(this, "firebase_feature_rollouts");
        this.C = new b4(this, "deferred_attribution_cache");
        this.D = new z3(this, "deferred_attribution_cache_timestamp", 0L);
        this.E = new a4(this);
    }

    public final SharedPreferences A() {
        n();
        s();
        return this.f4017d;
    }

    public final Boolean B() {
        n();
        if (A().contains("measurement_enabled")) {
            return Boolean.valueOf(A().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    @Override // p1.x4
    public final boolean u() {
        return true;
    }

    public final void v() {
        SharedPreferences sharedPreferences = l().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f4017d = sharedPreferences;
        boolean z5 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f4036x = z5;
        if (!z5) {
            SharedPreferences.Editor edit = this.f4017d.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.e = new c4(this, Math.max(0L, m.f3715c.a(null).longValue()));
    }

    public final Pair<String, Boolean> w(String str) {
        n();
        ((u1.a) j()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f4026n != null && elapsedRealtime < this.f4028p) {
            return new Pair<>(this.f4026n, Boolean.valueOf(this.f4027o));
        }
        this.f4028p = r().s(str, m.f3713b) + elapsedRealtime;
        try {
            a.C0062a b6 = w0.a.b(l());
            String str2 = b6.f4572a;
            this.f4026n = str2;
            this.f4027o = b6.f4573b;
            if (str2 == null) {
                this.f4026n = "";
            }
        } catch (Exception e) {
            k().f3774n.a(e, "Unable to get advertising id");
            this.f4026n = "";
        }
        return new Pair<>(this.f4026n, Boolean.valueOf(this.f4027o));
    }

    public final boolean x(long j6) {
        if (j6 - this.f4030r.a() > this.f4035w.a()) {
            return true;
        }
        return false;
    }

    public final String y(String str) {
        n();
        String str2 = (String) w(str).first;
        MessageDigest x02 = c7.x0();
        if (x02 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, x02.digest(str2.getBytes())));
    }

    public final void z(boolean z5) {
        n();
        k().f3775o.a(Boolean.valueOf(z5), "App measurement setting deferred collection");
        SharedPreferences.Editor edit = A().edit();
        edit.putBoolean("deferred_analytics_collection", z5);
        edit.apply();
    }
}
