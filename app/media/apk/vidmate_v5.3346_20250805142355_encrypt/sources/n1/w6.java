package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class w6 implements t6 {
    public static final p1 A;
    public static final p1 B;
    public static final p1 C;
    public static final p1 D;
    public static final p1 E;
    public static final o1 F;
    public static final p1 G;

    /* renamed from: a  reason: collision with root package name */
    public static final p1 f3122a;

    /* renamed from: b  reason: collision with root package name */
    public static final p1 f3123b;

    /* renamed from: c  reason: collision with root package name */
    public static final o1 f3124c;

    /* renamed from: d  reason: collision with root package name */
    public static final o1 f3125d;
    public static final p1 e;

    /* renamed from: f  reason: collision with root package name */
    public static final p1 f3126f;

    /* renamed from: g  reason: collision with root package name */
    public static final p1 f3127g;

    /* renamed from: h  reason: collision with root package name */
    public static final p1 f3128h;

    /* renamed from: i  reason: collision with root package name */
    public static final p1 f3129i;

    /* renamed from: j  reason: collision with root package name */
    public static final p1 f3130j;

    /* renamed from: k  reason: collision with root package name */
    public static final p1 f3131k;

    /* renamed from: l  reason: collision with root package name */
    public static final p1 f3132l;

    /* renamed from: m  reason: collision with root package name */
    public static final p1 f3133m;

    /* renamed from: n  reason: collision with root package name */
    public static final p1 f3134n;

    /* renamed from: o  reason: collision with root package name */
    public static final p1 f3135o;

    /* renamed from: p  reason: collision with root package name */
    public static final p1 f3136p;

    /* renamed from: q  reason: collision with root package name */
    public static final p1 f3137q;

    /* renamed from: r  reason: collision with root package name */
    public static final p1 f3138r;

    /* renamed from: s  reason: collision with root package name */
    public static final p1 f3139s;

    /* renamed from: t  reason: collision with root package name */
    public static final p1 f3140t;

    /* renamed from: u  reason: collision with root package name */
    public static final p1 f3141u;

    /* renamed from: v  reason: collision with root package name */
    public static final p1 f3142v;

    /* renamed from: w  reason: collision with root package name */
    public static final p1 f3143w;

    /* renamed from: x  reason: collision with root package name */
    public static final p1 f3144x;

    /* renamed from: y  reason: collision with root package name */
    public static final p1 f3145y;

    /* renamed from: z  reason: collision with root package name */
    public static final p1 f3146z;

    static {
        r1 r1Var = new r1(l1.a());
        f3122a = r1Var.c(10000L, "measurement.ad_id_cache_time");
        f3123b = r1Var.c(86400000L, "measurement.config.cache_time");
        r1Var.a("measurement.log_tag", "FA");
        f3124c = r1Var.a("measurement.config.url_authority", "app-measurement.com");
        f3125d = r1Var.a("measurement.config.url_scheme", "https");
        e = r1Var.c(1000L, "measurement.upload.debug_upload_interval");
        f3126f = r1Var.c(4L, "measurement.lifetimevalue.max_currency_tracked");
        f3127g = r1Var.c(100000L, "measurement.store.max_stored_events_per_app");
        f3128h = r1Var.c(50L, "measurement.experiment.max_ids");
        f3129i = r1Var.c(200L, "measurement.audience.filter_result_max_count");
        f3130j = r1Var.c(60000L, "measurement.alarm_manager.minimum_interval");
        f3131k = r1Var.c(500L, "measurement.upload.minimum_delay");
        f3132l = r1Var.c(86400000L, "measurement.monitoring.sample_period_millis");
        f3133m = r1Var.c(10000L, "measurement.upload.realtime_upload_interval");
        f3134n = r1Var.c(604800000L, "measurement.upload.refresh_blacklisted_config_interval");
        r1Var.c(3600000L, "measurement.config.cache_time.service");
        f3135o = r1Var.c(5000L, "measurement.service_client.idle_disconnect_millis");
        r1Var.a("measurement.log_tag.service", "FA-SVC");
        f3136p = r1Var.c(86400000L, "measurement.upload.stale_data_deletion_interval");
        f3137q = r1Var.c(43200000L, "measurement.upload.backoff_period");
        f3138r = r1Var.c(15000L, "measurement.upload.initial_upload_delay_time");
        f3139s = r1Var.c(3600000L, "measurement.upload.interval");
        f3140t = r1Var.c(65536L, "measurement.upload.max_bundle_size");
        f3141u = r1Var.c(100L, "measurement.upload.max_bundles");
        f3142v = r1Var.c(500L, "measurement.upload.max_conversions_per_day");
        f3143w = r1Var.c(1000L, "measurement.upload.max_error_events_per_day");
        f3144x = r1Var.c(1000L, "measurement.upload.max_events_per_bundle");
        f3145y = r1Var.c(100000L, "measurement.upload.max_events_per_day");
        f3146z = r1Var.c(50000L, "measurement.upload.max_public_events_per_day");
        A = r1Var.c(2419200000L, "measurement.upload.max_queue_time");
        B = r1Var.c(10L, "measurement.upload.max_realtime_events_per_day");
        C = r1Var.c(65536L, "measurement.upload.max_batch_size");
        D = r1Var.c(6L, "measurement.upload.retry_count");
        E = r1Var.c(1800000L, "measurement.upload.retry_time");
        F = r1Var.a("measurement.upload.url", "https://app-measurement.com/a");
        G = r1Var.c(3600000L, "measurement.upload.window_interval");
    }

    @Override // n1.t6
    public final long A() {
        return ((Long) E.c()).longValue();
    }

    @Override // n1.t6
    public final long B() {
        return ((Long) f3139s.c()).longValue();
    }

    @Override // n1.t6
    public final long C() {
        return ((Long) f3135o.c()).longValue();
    }

    @Override // n1.t6
    public final long D() {
        return ((Long) f3131k.c()).longValue();
    }

    @Override // n1.t6
    public final long E() {
        return ((Long) B.c()).longValue();
    }

    @Override // n1.t6
    public final long F() {
        return ((Long) f3144x.c()).longValue();
    }

    @Override // n1.t6
    public final String G() {
        return (String) F.c();
    }

    @Override // n1.t6
    public final long H() {
        return ((Long) f3140t.c()).longValue();
    }

    @Override // n1.t6
    public final long a() {
        return ((Long) f3122a.c()).longValue();
    }

    @Override // n1.t6
    public final long b() {
        return ((Long) f3123b.c()).longValue();
    }

    @Override // n1.t6
    public final String c() {
        return (String) f3124c.c();
    }

    @Override // n1.t6
    public final String d() {
        return (String) f3125d.c();
    }

    @Override // n1.t6
    public final long e() {
        return ((Long) e.c()).longValue();
    }

    @Override // n1.t6
    public final long f() {
        return ((Long) f3126f.c()).longValue();
    }

    @Override // n1.t6
    public final long h() {
        return ((Long) f3141u.c()).longValue();
    }

    @Override // n1.t6
    public final long i() {
        return ((Long) f3137q.c()).longValue();
    }

    @Override // n1.t6
    public final long j() {
        return ((Long) f3133m.c()).longValue();
    }

    @Override // n1.t6
    public final long k() {
        return ((Long) f3138r.c()).longValue();
    }

    @Override // n1.t6
    public final long l() {
        return ((Long) f3134n.c()).longValue();
    }

    @Override // n1.t6
    public final long m() {
        return ((Long) f3127g.c()).longValue();
    }

    @Override // n1.t6
    public final long n() {
        return ((Long) f3136p.c()).longValue();
    }

    @Override // n1.t6
    public final long o() {
        return ((Long) f3132l.c()).longValue();
    }

    @Override // n1.t6
    public final long p() {
        return ((Long) C.c()).longValue();
    }

    @Override // n1.t6
    public final long q() {
        return ((Long) f3145y.c()).longValue();
    }

    @Override // n1.t6
    public final long r() {
        return ((Long) f3128h.c()).longValue();
    }

    @Override // n1.t6
    public final long s() {
        return ((Long) G.c()).longValue();
    }

    @Override // n1.t6
    public final long t() {
        return ((Long) f3146z.c()).longValue();
    }

    @Override // n1.t6
    public final long u() {
        return ((Long) f3142v.c()).longValue();
    }

    @Override // n1.t6
    public final long v() {
        return ((Long) f3129i.c()).longValue();
    }

    @Override // n1.t6
    public final long w() {
        return ((Long) D.c()).longValue();
    }

    @Override // n1.t6
    public final long x() {
        return ((Long) f3130j.c()).longValue();
    }

    @Override // n1.t6
    public final long y() {
        return ((Long) A.c()).longValue();
    }

    @Override // n1.t6
    public final long z() {
        return ((Long) f3143w.c()).longValue();
    }
}
