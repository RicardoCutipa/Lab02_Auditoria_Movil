package g0;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import g0.o;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: WorkSpecDao_Impl.java */
/* loaded from: classes.dex */
public final class q implements p {

    /* renamed from: a  reason: collision with root package name */
    public final p.h f1470a;

    /* renamed from: b  reason: collision with root package name */
    public final a f1471b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1472c;

    /* renamed from: d  reason: collision with root package name */
    public final c f1473d;
    public final d e;

    /* renamed from: f  reason: collision with root package name */
    public final e f1474f;

    /* renamed from: g  reason: collision with root package name */
    public final f f1475g;

    /* renamed from: h  reason: collision with root package name */
    public final g f1476h;

    /* renamed from: i  reason: collision with root package name */
    public final h f1477i;

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends p.b<o> {
        public a(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:45|(2:46|(2:47|48))|(4:50|51|(2:52|(1:54)(1:55))|56)|57|59|60|61) */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x01c1, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x01c2, code lost:
            r0.printStackTrace();
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01d2  */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r3v28 */
        /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ObjectOutputStream] */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // p.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void d(t.e r17, g0.o r18) {
            /*
                Method dump skipped, instructions count: 524
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: g0.q.a.d(t.e, java.lang.Object):void");
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends p.m {
        public b(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class c extends p.m {
        public c(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class d extends p.m {
        public d(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class e extends p.m {
        public e(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class f extends p.m {
        public f(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class g extends p.m {
        public g(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    public class h extends p.m {
        public h(p.h hVar) {
            super(hVar);
        }

        @Override // p.m
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    public q(p.h hVar) {
        this.f1470a = hVar;
        this.f1471b = new a(hVar);
        this.f1472c = new b(hVar);
        this.f1473d = new c(hVar);
        this.e = new d(hVar);
        this.f1474f = new e(hVar);
        this.f1475g = new f(hVar);
        this.f1476h = new g(hVar);
        this.f1477i = new h(hVar);
        new AtomicBoolean(false);
    }

    public final void a(String str) {
        this.f1470a.b();
        t.e a6 = this.f1472c.a();
        if (str == null) {
            a6.F(1);
        } else {
            a6.G(1, str);
        }
        this.f1470a.c();
        try {
            a6.H();
            this.f1470a.h();
        } finally {
            this.f1470a.f();
            this.f1472c.c(a6);
        }
    }

    public final ArrayList b() {
        p.k kVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        p.k a6 = p.k.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        a6.F(1, 200);
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "required_network_type");
            int q7 = u1.a.q(g6, "requires_charging");
            int q8 = u1.a.q(g6, "requires_device_idle");
            int q9 = u1.a.q(g6, "requires_battery_not_low");
            int q10 = u1.a.q(g6, "requires_storage_not_low");
            int q11 = u1.a.q(g6, "trigger_content_update_delay");
            int q12 = u1.a.q(g6, "trigger_max_content_delay");
            int q13 = u1.a.q(g6, "content_uri_triggers");
            int q14 = u1.a.q(g6, "id");
            int q15 = u1.a.q(g6, "state");
            int q16 = u1.a.q(g6, "worker_class_name");
            int q17 = u1.a.q(g6, "input_merger_class_name");
            int q18 = u1.a.q(g6, "input");
            int q19 = u1.a.q(g6, "output");
            kVar = a6;
            try {
                int q20 = u1.a.q(g6, "initial_delay");
                int q21 = u1.a.q(g6, "interval_duration");
                int q22 = u1.a.q(g6, "flex_duration");
                int q23 = u1.a.q(g6, "run_attempt_count");
                int q24 = u1.a.q(g6, "backoff_policy");
                int q25 = u1.a.q(g6, "backoff_delay_duration");
                int q26 = u1.a.q(g6, "period_start_time");
                int q27 = u1.a.q(g6, "minimum_retention_duration");
                int q28 = u1.a.q(g6, "schedule_requested_at");
                int q29 = u1.a.q(g6, "run_in_foreground");
                int q30 = u1.a.q(g6, "out_of_quota_policy");
                int i6 = q19;
                ArrayList arrayList = new ArrayList(g6.getCount());
                while (g6.moveToNext()) {
                    String string = g6.getString(q14);
                    int i7 = q14;
                    String string2 = g6.getString(q16);
                    int i8 = q16;
                    x.b bVar = new x.b();
                    int i9 = q6;
                    bVar.f4594a = u.c(g6.getInt(q6));
                    if (g6.getInt(q7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bVar.f4595b = z5;
                    if (g6.getInt(q8) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.f4596c = z6;
                    if (g6.getInt(q9) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.f4597d = z7;
                    if (g6.getInt(q10) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.e = z8;
                    int i10 = q7;
                    bVar.f4598f = g6.getLong(q11);
                    bVar.f4599g = g6.getLong(q12);
                    bVar.f4600h = u.a(g6.getBlob(q13));
                    o oVar = new o(string, string2);
                    oVar.f1452b = u.e(g6.getInt(q15));
                    oVar.f1454d = g6.getString(q17);
                    oVar.e = androidx.work.b.a(g6.getBlob(q18));
                    int i11 = i6;
                    oVar.f1455f = androidx.work.b.a(g6.getBlob(i11));
                    int i12 = q18;
                    i6 = i11;
                    int i13 = q20;
                    oVar.f1456g = g6.getLong(i13);
                    q20 = i13;
                    int i14 = q8;
                    int i15 = q21;
                    oVar.f1457h = g6.getLong(i15);
                    q21 = i15;
                    int i16 = q22;
                    oVar.f1458i = g6.getLong(i16);
                    int i17 = q23;
                    oVar.f1460k = g6.getInt(i17);
                    int i18 = q24;
                    q23 = i17;
                    oVar.f1461l = u.b(g6.getInt(i18));
                    q22 = i16;
                    int i19 = q25;
                    oVar.f1462m = g6.getLong(i19);
                    q25 = i19;
                    int i20 = q26;
                    oVar.f1463n = g6.getLong(i20);
                    q26 = i20;
                    int i21 = q27;
                    oVar.f1464o = g6.getLong(i21);
                    q27 = i21;
                    int i22 = q28;
                    oVar.f1465p = g6.getLong(i22);
                    int i23 = q29;
                    if (g6.getInt(i23) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    oVar.f1466q = z9;
                    int i24 = q30;
                    q29 = i23;
                    oVar.f1467r = u.d(g6.getInt(i24));
                    oVar.f1459j = bVar;
                    arrayList.add(oVar);
                    q30 = i24;
                    q28 = i22;
                    q18 = i12;
                    q14 = i7;
                    q16 = i8;
                    q6 = i9;
                    q7 = i10;
                    q24 = i18;
                    q8 = i14;
                }
                g6.close();
                kVar.I();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                g6.close();
                kVar.I();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = a6;
        }
    }

    public final ArrayList c(int i6) {
        p.k kVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        p.k a6 = p.k.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        a6.F(1, i6);
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "required_network_type");
            int q7 = u1.a.q(g6, "requires_charging");
            int q8 = u1.a.q(g6, "requires_device_idle");
            int q9 = u1.a.q(g6, "requires_battery_not_low");
            int q10 = u1.a.q(g6, "requires_storage_not_low");
            int q11 = u1.a.q(g6, "trigger_content_update_delay");
            int q12 = u1.a.q(g6, "trigger_max_content_delay");
            int q13 = u1.a.q(g6, "content_uri_triggers");
            int q14 = u1.a.q(g6, "id");
            int q15 = u1.a.q(g6, "state");
            int q16 = u1.a.q(g6, "worker_class_name");
            int q17 = u1.a.q(g6, "input_merger_class_name");
            int q18 = u1.a.q(g6, "input");
            int q19 = u1.a.q(g6, "output");
            kVar = a6;
            try {
                int q20 = u1.a.q(g6, "initial_delay");
                int q21 = u1.a.q(g6, "interval_duration");
                int q22 = u1.a.q(g6, "flex_duration");
                int q23 = u1.a.q(g6, "run_attempt_count");
                int q24 = u1.a.q(g6, "backoff_policy");
                int q25 = u1.a.q(g6, "backoff_delay_duration");
                int q26 = u1.a.q(g6, "period_start_time");
                int q27 = u1.a.q(g6, "minimum_retention_duration");
                int q28 = u1.a.q(g6, "schedule_requested_at");
                int q29 = u1.a.q(g6, "run_in_foreground");
                int q30 = u1.a.q(g6, "out_of_quota_policy");
                int i7 = q19;
                ArrayList arrayList = new ArrayList(g6.getCount());
                while (g6.moveToNext()) {
                    String string = g6.getString(q14);
                    int i8 = q14;
                    String string2 = g6.getString(q16);
                    int i9 = q16;
                    x.b bVar = new x.b();
                    int i10 = q6;
                    bVar.f4594a = u.c(g6.getInt(q6));
                    if (g6.getInt(q7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bVar.f4595b = z5;
                    if (g6.getInt(q8) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.f4596c = z6;
                    if (g6.getInt(q9) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.f4597d = z7;
                    if (g6.getInt(q10) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.e = z8;
                    int i11 = q7;
                    bVar.f4598f = g6.getLong(q11);
                    bVar.f4599g = g6.getLong(q12);
                    bVar.f4600h = u.a(g6.getBlob(q13));
                    o oVar = new o(string, string2);
                    oVar.f1452b = u.e(g6.getInt(q15));
                    oVar.f1454d = g6.getString(q17);
                    oVar.e = androidx.work.b.a(g6.getBlob(q18));
                    int i12 = i7;
                    oVar.f1455f = androidx.work.b.a(g6.getBlob(i12));
                    int i13 = q20;
                    int i14 = q18;
                    i7 = i12;
                    oVar.f1456g = g6.getLong(i13);
                    int i15 = q8;
                    int i16 = q21;
                    oVar.f1457h = g6.getLong(i16);
                    q21 = i16;
                    int i17 = q22;
                    oVar.f1458i = g6.getLong(i17);
                    int i18 = q23;
                    oVar.f1460k = g6.getInt(i18);
                    int i19 = q24;
                    q23 = i18;
                    oVar.f1461l = u.b(g6.getInt(i19));
                    q22 = i17;
                    int i20 = q25;
                    oVar.f1462m = g6.getLong(i20);
                    q25 = i20;
                    int i21 = q26;
                    oVar.f1463n = g6.getLong(i21);
                    q26 = i21;
                    int i22 = q27;
                    oVar.f1464o = g6.getLong(i22);
                    q27 = i22;
                    int i23 = q28;
                    oVar.f1465p = g6.getLong(i23);
                    int i24 = q29;
                    if (g6.getInt(i24) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    oVar.f1466q = z9;
                    int i25 = q30;
                    q29 = i24;
                    oVar.f1467r = u.d(g6.getInt(i25));
                    oVar.f1459j = bVar;
                    arrayList.add(oVar);
                    q18 = i14;
                    q30 = i25;
                    q28 = i23;
                    q20 = i13;
                    q14 = i8;
                    q16 = i9;
                    q6 = i10;
                    q7 = i11;
                    q24 = i19;
                    q8 = i15;
                }
                g6.close();
                kVar.I();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                g6.close();
                kVar.I();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = a6;
        }
    }

    public final ArrayList d() {
        p.k kVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        p.k a6 = p.k.a(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "required_network_type");
            int q7 = u1.a.q(g6, "requires_charging");
            int q8 = u1.a.q(g6, "requires_device_idle");
            int q9 = u1.a.q(g6, "requires_battery_not_low");
            int q10 = u1.a.q(g6, "requires_storage_not_low");
            int q11 = u1.a.q(g6, "trigger_content_update_delay");
            int q12 = u1.a.q(g6, "trigger_max_content_delay");
            int q13 = u1.a.q(g6, "content_uri_triggers");
            int q14 = u1.a.q(g6, "id");
            int q15 = u1.a.q(g6, "state");
            int q16 = u1.a.q(g6, "worker_class_name");
            int q17 = u1.a.q(g6, "input_merger_class_name");
            int q18 = u1.a.q(g6, "input");
            int q19 = u1.a.q(g6, "output");
            kVar = a6;
            try {
                int q20 = u1.a.q(g6, "initial_delay");
                int q21 = u1.a.q(g6, "interval_duration");
                int q22 = u1.a.q(g6, "flex_duration");
                int q23 = u1.a.q(g6, "run_attempt_count");
                int q24 = u1.a.q(g6, "backoff_policy");
                int q25 = u1.a.q(g6, "backoff_delay_duration");
                int q26 = u1.a.q(g6, "period_start_time");
                int q27 = u1.a.q(g6, "minimum_retention_duration");
                int q28 = u1.a.q(g6, "schedule_requested_at");
                int q29 = u1.a.q(g6, "run_in_foreground");
                int q30 = u1.a.q(g6, "out_of_quota_policy");
                int i6 = q19;
                ArrayList arrayList = new ArrayList(g6.getCount());
                while (g6.moveToNext()) {
                    String string = g6.getString(q14);
                    int i7 = q14;
                    String string2 = g6.getString(q16);
                    int i8 = q16;
                    x.b bVar = new x.b();
                    int i9 = q6;
                    bVar.f4594a = u.c(g6.getInt(q6));
                    if (g6.getInt(q7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bVar.f4595b = z5;
                    if (g6.getInt(q8) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.f4596c = z6;
                    if (g6.getInt(q9) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.f4597d = z7;
                    if (g6.getInt(q10) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.e = z8;
                    int i10 = q7;
                    bVar.f4598f = g6.getLong(q11);
                    bVar.f4599g = g6.getLong(q12);
                    bVar.f4600h = u.a(g6.getBlob(q13));
                    o oVar = new o(string, string2);
                    oVar.f1452b = u.e(g6.getInt(q15));
                    oVar.f1454d = g6.getString(q17);
                    oVar.e = androidx.work.b.a(g6.getBlob(q18));
                    int i11 = i6;
                    oVar.f1455f = androidx.work.b.a(g6.getBlob(i11));
                    int i12 = q18;
                    i6 = i11;
                    int i13 = q20;
                    oVar.f1456g = g6.getLong(i13);
                    q20 = i13;
                    int i14 = q8;
                    int i15 = q21;
                    oVar.f1457h = g6.getLong(i15);
                    q21 = i15;
                    int i16 = q22;
                    oVar.f1458i = g6.getLong(i16);
                    int i17 = q23;
                    oVar.f1460k = g6.getInt(i17);
                    int i18 = q24;
                    q23 = i17;
                    oVar.f1461l = u.b(g6.getInt(i18));
                    q22 = i16;
                    int i19 = q25;
                    oVar.f1462m = g6.getLong(i19);
                    q25 = i19;
                    int i20 = q26;
                    oVar.f1463n = g6.getLong(i20);
                    q26 = i20;
                    int i21 = q27;
                    oVar.f1464o = g6.getLong(i21);
                    q27 = i21;
                    int i22 = q28;
                    oVar.f1465p = g6.getLong(i22);
                    int i23 = q29;
                    if (g6.getInt(i23) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    oVar.f1466q = z9;
                    int i24 = q30;
                    q29 = i23;
                    oVar.f1467r = u.d(g6.getInt(i24));
                    oVar.f1459j = bVar;
                    arrayList.add(oVar);
                    q30 = i24;
                    q28 = i22;
                    q18 = i12;
                    q14 = i7;
                    q16 = i8;
                    q6 = i9;
                    q7 = i10;
                    q24 = i18;
                    q8 = i14;
                }
                g6.close();
                kVar.I();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                g6.close();
                kVar.I();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = a6;
        }
    }

    public final ArrayList e() {
        p.k kVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        p.k a6 = p.k.a(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "required_network_type");
            int q7 = u1.a.q(g6, "requires_charging");
            int q8 = u1.a.q(g6, "requires_device_idle");
            int q9 = u1.a.q(g6, "requires_battery_not_low");
            int q10 = u1.a.q(g6, "requires_storage_not_low");
            int q11 = u1.a.q(g6, "trigger_content_update_delay");
            int q12 = u1.a.q(g6, "trigger_max_content_delay");
            int q13 = u1.a.q(g6, "content_uri_triggers");
            int q14 = u1.a.q(g6, "id");
            int q15 = u1.a.q(g6, "state");
            int q16 = u1.a.q(g6, "worker_class_name");
            int q17 = u1.a.q(g6, "input_merger_class_name");
            int q18 = u1.a.q(g6, "input");
            int q19 = u1.a.q(g6, "output");
            kVar = a6;
            try {
                int q20 = u1.a.q(g6, "initial_delay");
                int q21 = u1.a.q(g6, "interval_duration");
                int q22 = u1.a.q(g6, "flex_duration");
                int q23 = u1.a.q(g6, "run_attempt_count");
                int q24 = u1.a.q(g6, "backoff_policy");
                int q25 = u1.a.q(g6, "backoff_delay_duration");
                int q26 = u1.a.q(g6, "period_start_time");
                int q27 = u1.a.q(g6, "minimum_retention_duration");
                int q28 = u1.a.q(g6, "schedule_requested_at");
                int q29 = u1.a.q(g6, "run_in_foreground");
                int q30 = u1.a.q(g6, "out_of_quota_policy");
                int i6 = q19;
                ArrayList arrayList = new ArrayList(g6.getCount());
                while (g6.moveToNext()) {
                    String string = g6.getString(q14);
                    int i7 = q14;
                    String string2 = g6.getString(q16);
                    int i8 = q16;
                    x.b bVar = new x.b();
                    int i9 = q6;
                    bVar.f4594a = u.c(g6.getInt(q6));
                    if (g6.getInt(q7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bVar.f4595b = z5;
                    if (g6.getInt(q8) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.f4596c = z6;
                    if (g6.getInt(q9) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.f4597d = z7;
                    if (g6.getInt(q10) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.e = z8;
                    int i10 = q7;
                    bVar.f4598f = g6.getLong(q11);
                    bVar.f4599g = g6.getLong(q12);
                    bVar.f4600h = u.a(g6.getBlob(q13));
                    o oVar = new o(string, string2);
                    oVar.f1452b = u.e(g6.getInt(q15));
                    oVar.f1454d = g6.getString(q17);
                    oVar.e = androidx.work.b.a(g6.getBlob(q18));
                    int i11 = i6;
                    oVar.f1455f = androidx.work.b.a(g6.getBlob(i11));
                    int i12 = q18;
                    i6 = i11;
                    int i13 = q20;
                    oVar.f1456g = g6.getLong(i13);
                    q20 = i13;
                    int i14 = q8;
                    int i15 = q21;
                    oVar.f1457h = g6.getLong(i15);
                    q21 = i15;
                    int i16 = q22;
                    oVar.f1458i = g6.getLong(i16);
                    int i17 = q23;
                    oVar.f1460k = g6.getInt(i17);
                    int i18 = q24;
                    q23 = i17;
                    oVar.f1461l = u.b(g6.getInt(i18));
                    q22 = i16;
                    int i19 = q25;
                    oVar.f1462m = g6.getLong(i19);
                    q25 = i19;
                    int i20 = q26;
                    oVar.f1463n = g6.getLong(i20);
                    q26 = i20;
                    int i21 = q27;
                    oVar.f1464o = g6.getLong(i21);
                    q27 = i21;
                    int i22 = q28;
                    oVar.f1465p = g6.getLong(i22);
                    int i23 = q29;
                    if (g6.getInt(i23) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    oVar.f1466q = z9;
                    int i24 = q30;
                    q29 = i23;
                    oVar.f1467r = u.d(g6.getInt(i24));
                    oVar.f1459j = bVar;
                    arrayList.add(oVar);
                    q30 = i24;
                    q28 = i22;
                    q18 = i12;
                    q14 = i7;
                    q16 = i8;
                    q6 = i9;
                    q7 = i10;
                    q24 = i18;
                    q8 = i14;
                }
                g6.close();
                kVar.I();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                g6.close();
                kVar.I();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = a6;
        }
    }

    public final x.m f(String str) {
        p.k a6 = p.k.a(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1470a.b();
        x.m mVar = null;
        Cursor g6 = this.f1470a.g(a6);
        try {
            if (g6.moveToFirst()) {
                mVar = u.e(g6.getInt(0));
            }
            return mVar;
        } finally {
            g6.close();
            a6.I();
        }
    }

    public final ArrayList g(String str) {
        p.k a6 = p.k.a(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            ArrayList arrayList = new ArrayList(g6.getCount());
            while (g6.moveToNext()) {
                arrayList.add(g6.getString(0));
            }
            return arrayList;
        } finally {
            g6.close();
            a6.I();
        }
    }

    public final o h(String str) {
        p.k kVar;
        o oVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        p.k a6 = p.k.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "required_network_type");
            int q7 = u1.a.q(g6, "requires_charging");
            int q8 = u1.a.q(g6, "requires_device_idle");
            int q9 = u1.a.q(g6, "requires_battery_not_low");
            int q10 = u1.a.q(g6, "requires_storage_not_low");
            int q11 = u1.a.q(g6, "trigger_content_update_delay");
            int q12 = u1.a.q(g6, "trigger_max_content_delay");
            int q13 = u1.a.q(g6, "content_uri_triggers");
            int q14 = u1.a.q(g6, "id");
            int q15 = u1.a.q(g6, "state");
            int q16 = u1.a.q(g6, "worker_class_name");
            int q17 = u1.a.q(g6, "input_merger_class_name");
            int q18 = u1.a.q(g6, "input");
            int q19 = u1.a.q(g6, "output");
            kVar = a6;
            try {
                int q20 = u1.a.q(g6, "initial_delay");
                int q21 = u1.a.q(g6, "interval_duration");
                int q22 = u1.a.q(g6, "flex_duration");
                int q23 = u1.a.q(g6, "run_attempt_count");
                int q24 = u1.a.q(g6, "backoff_policy");
                int q25 = u1.a.q(g6, "backoff_delay_duration");
                int q26 = u1.a.q(g6, "period_start_time");
                int q27 = u1.a.q(g6, "minimum_retention_duration");
                int q28 = u1.a.q(g6, "schedule_requested_at");
                int q29 = u1.a.q(g6, "run_in_foreground");
                int q30 = u1.a.q(g6, "out_of_quota_policy");
                if (g6.moveToFirst()) {
                    String string = g6.getString(q14);
                    String string2 = g6.getString(q16);
                    x.b bVar = new x.b();
                    bVar.f4594a = u.c(g6.getInt(q6));
                    if (g6.getInt(q7) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    bVar.f4595b = z5;
                    if (g6.getInt(q8) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    bVar.f4596c = z6;
                    if (g6.getInt(q9) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    bVar.f4597d = z7;
                    if (g6.getInt(q10) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bVar.e = z8;
                    bVar.f4598f = g6.getLong(q11);
                    bVar.f4599g = g6.getLong(q12);
                    bVar.f4600h = u.a(g6.getBlob(q13));
                    oVar = new o(string, string2);
                    oVar.f1452b = u.e(g6.getInt(q15));
                    oVar.f1454d = g6.getString(q17);
                    oVar.e = androidx.work.b.a(g6.getBlob(q18));
                    oVar.f1455f = androidx.work.b.a(g6.getBlob(q19));
                    oVar.f1456g = g6.getLong(q20);
                    oVar.f1457h = g6.getLong(q21);
                    oVar.f1458i = g6.getLong(q22);
                    oVar.f1460k = g6.getInt(q23);
                    oVar.f1461l = u.b(g6.getInt(q24));
                    oVar.f1462m = g6.getLong(q25);
                    oVar.f1463n = g6.getLong(q26);
                    oVar.f1464o = g6.getLong(q27);
                    oVar.f1465p = g6.getLong(q28);
                    if (g6.getInt(q29) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    oVar.f1466q = z9;
                    oVar.f1467r = u.d(g6.getInt(q30));
                    oVar.f1459j = bVar;
                } else {
                    oVar = null;
                }
                g6.close();
                kVar.I();
                return oVar;
            } catch (Throwable th) {
                th = th;
                g6.close();
                kVar.I();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kVar = a6;
        }
    }

    public final ArrayList i(String str) {
        p.k a6 = p.k.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            a6.G(1);
        } else {
            a6.H(1, str);
        }
        this.f1470a.b();
        Cursor g6 = this.f1470a.g(a6);
        try {
            int q6 = u1.a.q(g6, "id");
            int q7 = u1.a.q(g6, "state");
            ArrayList arrayList = new ArrayList(g6.getCount());
            while (g6.moveToNext()) {
                o.a aVar = new o.a();
                aVar.f1468a = g6.getString(q6);
                aVar.f1469b = u.e(g6.getInt(q7));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            g6.close();
            a6.I();
        }
    }

    public final int j(String str) {
        this.f1470a.b();
        t.e a6 = this.f1474f.a();
        if (str == null) {
            a6.F(1);
        } else {
            a6.G(1, str);
        }
        this.f1470a.c();
        try {
            int H = a6.H();
            this.f1470a.h();
            return H;
        } finally {
            this.f1470a.f();
            this.f1474f.c(a6);
        }
    }

    public final int k(long j6, String str) {
        this.f1470a.b();
        t.e a6 = this.f1476h.a();
        a6.u(1, j6);
        if (str == null) {
            a6.F(2);
        } else {
            a6.G(2, str);
        }
        this.f1470a.c();
        try {
            int H = a6.H();
            this.f1470a.h();
            return H;
        } finally {
            this.f1470a.f();
            this.f1476h.c(a6);
        }
    }

    public final int l(String str) {
        this.f1470a.b();
        t.e a6 = this.f1475g.a();
        if (str == null) {
            a6.F(1);
        } else {
            a6.G(1, str);
        }
        this.f1470a.c();
        try {
            int H = a6.H();
            this.f1470a.h();
            return H;
        } finally {
            this.f1470a.f();
            this.f1475g.c(a6);
        }
    }

    public final void m(String str, androidx.work.b bVar) {
        this.f1470a.b();
        t.e a6 = this.f1473d.a();
        byte[] b6 = androidx.work.b.b(bVar);
        if (b6 == null) {
            a6.F(1);
        } else {
            a6.a(b6, 1);
        }
        if (str == null) {
            a6.F(2);
        } else {
            a6.G(2, str);
        }
        this.f1470a.c();
        try {
            a6.H();
            this.f1470a.h();
        } finally {
            this.f1470a.f();
            this.f1473d.c(a6);
        }
    }

    public final void n(long j6, String str) {
        this.f1470a.b();
        t.e a6 = this.e.a();
        a6.u(1, j6);
        if (str == null) {
            a6.F(2);
        } else {
            a6.G(2, str);
        }
        this.f1470a.c();
        try {
            a6.H();
            this.f1470a.h();
        } finally {
            this.f1470a.f();
            this.e.c(a6);
        }
    }

    public final int o(x.m mVar, String... strArr) {
        this.f1470a.b();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE workspec SET state=");
        sb.append("?");
        sb.append(" WHERE id IN (");
        int length = strArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            sb.append("?");
            if (i6 < length - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        String sb2 = sb.toString();
        p.h hVar = this.f1470a;
        hVar.a();
        hVar.b();
        SQLiteStatement compileStatement = ((t.a) hVar.f3365c.B()).f4423a.compileStatement(sb2);
        compileStatement.bindLong(1, u.f(mVar));
        int i7 = 2;
        for (String str : strArr) {
            if (str == null) {
                compileStatement.bindNull(i7);
            } else {
                compileStatement.bindString(i7, str);
            }
            i7++;
        }
        this.f1470a.c();
        try {
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            this.f1470a.h();
            return executeUpdateDelete;
        } finally {
            this.f1470a.f();
        }
    }
}
