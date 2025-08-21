package o;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.work.WorkInfo;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import o.p59;
/* loaded from: classes.dex */
public final class r59 implements q59 {
    public final RoomDatabase a;
    public final b42 b;
    public final n87 c;
    public final n87 d;
    public final n87 e;
    public final n87 f;
    public final n87 g;
    public final n87 h;
    public final n87 i;
    public final n87 j;

    /* loaded from: classes.dex */
    public class a extends b42 {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // o.b42
        /* renamed from: l */
        public void g(mt7 mt7Var, p59 p59Var) {
            String str = p59Var.a;
            if (str == null) {
                mt7Var.k0(1);
            } else {
                mt7Var.X(1, str);
            }
            mt7Var.c0(2, x59.j(p59Var.b));
            String str2 = p59Var.c;
            if (str2 == null) {
                mt7Var.k0(3);
            } else {
                mt7Var.X(3, str2);
            }
            String str3 = p59Var.d;
            if (str3 == null) {
                mt7Var.k0(4);
            } else {
                mt7Var.X(4, str3);
            }
            byte[] k = androidx.work.b.k(p59Var.e);
            if (k == null) {
                mt7Var.k0(5);
            } else {
                mt7Var.f0(5, k);
            }
            byte[] k2 = androidx.work.b.k(p59Var.f);
            if (k2 == null) {
                mt7Var.k0(6);
            } else {
                mt7Var.f0(6, k2);
            }
            mt7Var.c0(7, p59Var.g);
            mt7Var.c0(8, p59Var.h);
            mt7Var.c0(9, p59Var.i);
            mt7Var.c0(10, p59Var.k);
            mt7Var.c0(11, x59.a(p59Var.l));
            mt7Var.c0(12, p59Var.m);
            mt7Var.c0(13, p59Var.n);
            mt7Var.c0(14, p59Var.f628o);
            mt7Var.c0(15, p59Var.p);
            mt7Var.c0(16, p59Var.q ? 1L : 0L);
            mt7Var.c0(17, x59.i(p59Var.r));
            h31 h31Var = p59Var.j;
            if (h31Var != null) {
                mt7Var.c0(18, x59.h(h31Var.b()));
                mt7Var.c0(19, h31Var.g() ? 1L : 0L);
                mt7Var.c0(20, h31Var.h() ? 1L : 0L);
                mt7Var.c0(21, h31Var.f() ? 1L : 0L);
                mt7Var.c0(22, h31Var.i() ? 1L : 0L);
                mt7Var.c0(23, h31Var.c());
                mt7Var.c0(24, h31Var.d());
                byte[] c = x59.c(h31Var.a());
                if (c == null) {
                    mt7Var.k0(25);
                    return;
                } else {
                    mt7Var.f0(25, c);
                    return;
                }
            }
            mt7Var.k0(18);
            mt7Var.k0(19);
            mt7Var.k0(20);
            mt7Var.k0(21);
            mt7Var.k0(22);
            mt7Var.k0(23);
            mt7Var.k0(24);
            mt7Var.k0(25);
        }
    }

    /* loaded from: classes.dex */
    public class b extends n87 {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class c extends n87 {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class d extends n87 {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class e extends n87 {
        public e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class f extends n87 {
        public f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class g extends n87 {
        public g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* loaded from: classes.dex */
    public class h extends n87 {
        public h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* loaded from: classes.dex */
    public class i extends n87 {
        public i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // o.n87
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r59(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
        this.e = new d(roomDatabase);
        this.f = new e(roomDatabase);
        this.g = new f(roomDatabase);
        this.h = new g(roomDatabase);
        this.i = new h(roomDatabase);
        this.j = new i(roomDatabase);
    }

    @Override // o.q59
    public void a(p59 p59Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.i(p59Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.q59
    public int b(WorkInfo.State state, String... strArr) {
        this.a.assertNotSuspendingTransaction();
        StringBuilder b2 = nq7.b();
        b2.append("UPDATE workspec SET state=");
        b2.append("?");
        b2.append(" WHERE id IN (");
        nq7.a(b2, strArr.length);
        b2.append(")");
        mt7 compileStatement = this.a.compileStatement(b2.toString());
        compileStatement.c0(1, x59.j(state));
        int i2 = 2;
        for (String str : strArr) {
            if (str == null) {
                compileStatement.k0(i2);
            } else {
                compileStatement.X(i2, str);
            }
            i2++;
        }
        this.a.beginTransaction();
        try {
            int H = compileStatement.H();
            this.a.setTransactionSuccessful();
            return H;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.q59
    public List c(long j) {
        tl6 tl6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        c2.c0(1, j);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "required_network_type");
            int e3 = y81.e(b2, "requires_charging");
            int e4 = y81.e(b2, "requires_device_idle");
            int e5 = y81.e(b2, "requires_battery_not_low");
            int e6 = y81.e(b2, "requires_storage_not_low");
            int e7 = y81.e(b2, "trigger_content_update_delay");
            int e8 = y81.e(b2, "trigger_max_content_delay");
            int e9 = y81.e(b2, "content_uri_triggers");
            int e10 = y81.e(b2, "id");
            int e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e12 = y81.e(b2, "worker_class_name");
            int e13 = y81.e(b2, "input_merger_class_name");
            int e14 = y81.e(b2, MetricTracker.Object.INPUT);
            int e15 = y81.e(b2, "output");
            tl6Var = c2;
            try {
                int e16 = y81.e(b2, "initial_delay");
                int e17 = y81.e(b2, "interval_duration");
                int e18 = y81.e(b2, "flex_duration");
                int e19 = y81.e(b2, "run_attempt_count");
                int e20 = y81.e(b2, "backoff_policy");
                int e21 = y81.e(b2, "backoff_delay_duration");
                int e22 = y81.e(b2, "period_start_time");
                int e23 = y81.e(b2, "minimum_retention_duration");
                int e24 = y81.e(b2, "schedule_requested_at");
                int e25 = y81.e(b2, "run_in_foreground");
                int e26 = y81.e(b2, "out_of_quota_policy");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e10);
                    int i3 = e10;
                    String string2 = b2.getString(e12);
                    int i4 = e12;
                    h31 h31Var = new h31();
                    int i5 = e2;
                    h31Var.k(x59.e(b2.getInt(e2)));
                    if (b2.getInt(e3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h31Var.m(z);
                    if (b2.getInt(e4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h31Var.n(z2);
                    if (b2.getInt(e5) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h31Var.l(z3);
                    if (b2.getInt(e6) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    h31Var.o(z4);
                    int i6 = e3;
                    int i7 = e4;
                    h31Var.p(b2.getLong(e7));
                    h31Var.q(b2.getLong(e8));
                    h31Var.j(x59.b(b2.getBlob(e9)));
                    p59 p59Var = new p59(string, string2);
                    p59Var.b = x59.g(b2.getInt(e11));
                    p59Var.d = b2.getString(e13);
                    p59Var.e = androidx.work.b.g(b2.getBlob(e14));
                    int i8 = i2;
                    p59Var.f = androidx.work.b.g(b2.getBlob(i8));
                    int i9 = e16;
                    i2 = i8;
                    p59Var.g = b2.getLong(i9);
                    int i10 = e13;
                    int i11 = e17;
                    p59Var.h = b2.getLong(i11);
                    int i12 = e5;
                    int i13 = e18;
                    p59Var.i = b2.getLong(i13);
                    int i14 = e19;
                    p59Var.k = b2.getInt(i14);
                    int i15 = e20;
                    p59Var.l = x59.d(b2.getInt(i15));
                    e18 = i13;
                    int i16 = e21;
                    p59Var.m = b2.getLong(i16);
                    int i17 = e22;
                    p59Var.n = b2.getLong(i17);
                    e22 = i17;
                    int i18 = e23;
                    p59Var.f628o = b2.getLong(i18);
                    int i19 = e24;
                    p59Var.p = b2.getLong(i19);
                    int i20 = e25;
                    if (b2.getInt(i20) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    p59Var.q = z5;
                    int i21 = e26;
                    p59Var.r = x59.f(b2.getInt(i21));
                    p59Var.j = h31Var;
                    arrayList.add(p59Var);
                    e3 = i6;
                    e26 = i21;
                    e13 = i10;
                    e16 = i9;
                    e17 = i11;
                    e19 = i14;
                    e24 = i19;
                    e10 = i3;
                    e12 = i4;
                    e2 = i5;
                    e25 = i20;
                    e23 = i18;
                    e4 = i7;
                    e21 = i16;
                    e5 = i12;
                    e20 = i15;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // o.q59
    public List d() {
        tl6 tl6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "required_network_type");
            int e3 = y81.e(b2, "requires_charging");
            int e4 = y81.e(b2, "requires_device_idle");
            int e5 = y81.e(b2, "requires_battery_not_low");
            int e6 = y81.e(b2, "requires_storage_not_low");
            int e7 = y81.e(b2, "trigger_content_update_delay");
            int e8 = y81.e(b2, "trigger_max_content_delay");
            int e9 = y81.e(b2, "content_uri_triggers");
            int e10 = y81.e(b2, "id");
            int e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e12 = y81.e(b2, "worker_class_name");
            int e13 = y81.e(b2, "input_merger_class_name");
            int e14 = y81.e(b2, MetricTracker.Object.INPUT);
            int e15 = y81.e(b2, "output");
            tl6Var = c2;
            try {
                int e16 = y81.e(b2, "initial_delay");
                int e17 = y81.e(b2, "interval_duration");
                int e18 = y81.e(b2, "flex_duration");
                int e19 = y81.e(b2, "run_attempt_count");
                int e20 = y81.e(b2, "backoff_policy");
                int e21 = y81.e(b2, "backoff_delay_duration");
                int e22 = y81.e(b2, "period_start_time");
                int e23 = y81.e(b2, "minimum_retention_duration");
                int e24 = y81.e(b2, "schedule_requested_at");
                int e25 = y81.e(b2, "run_in_foreground");
                int e26 = y81.e(b2, "out_of_quota_policy");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e10);
                    int i3 = e10;
                    String string2 = b2.getString(e12);
                    int i4 = e12;
                    h31 h31Var = new h31();
                    int i5 = e2;
                    h31Var.k(x59.e(b2.getInt(e2)));
                    if (b2.getInt(e3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h31Var.m(z);
                    if (b2.getInt(e4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h31Var.n(z2);
                    if (b2.getInt(e5) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h31Var.l(z3);
                    if (b2.getInt(e6) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    h31Var.o(z4);
                    int i6 = e3;
                    int i7 = e4;
                    h31Var.p(b2.getLong(e7));
                    h31Var.q(b2.getLong(e8));
                    h31Var.j(x59.b(b2.getBlob(e9)));
                    p59 p59Var = new p59(string, string2);
                    p59Var.b = x59.g(b2.getInt(e11));
                    p59Var.d = b2.getString(e13);
                    p59Var.e = androidx.work.b.g(b2.getBlob(e14));
                    int i8 = i2;
                    p59Var.f = androidx.work.b.g(b2.getBlob(i8));
                    i2 = i8;
                    int i9 = e16;
                    p59Var.g = b2.getLong(i9);
                    int i10 = e14;
                    int i11 = e17;
                    p59Var.h = b2.getLong(i11);
                    int i12 = e5;
                    int i13 = e18;
                    p59Var.i = b2.getLong(i13);
                    int i14 = e19;
                    p59Var.k = b2.getInt(i14);
                    int i15 = e20;
                    p59Var.l = x59.d(b2.getInt(i15));
                    e18 = i13;
                    int i16 = e21;
                    p59Var.m = b2.getLong(i16);
                    int i17 = e22;
                    p59Var.n = b2.getLong(i17);
                    e22 = i17;
                    int i18 = e23;
                    p59Var.f628o = b2.getLong(i18);
                    int i19 = e24;
                    p59Var.p = b2.getLong(i19);
                    int i20 = e25;
                    if (b2.getInt(i20) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    p59Var.q = z5;
                    int i21 = e26;
                    p59Var.r = x59.f(b2.getInt(i21));
                    p59Var.j = h31Var;
                    arrayList.add(p59Var);
                    e26 = i21;
                    e3 = i6;
                    e14 = i10;
                    e16 = i9;
                    e17 = i11;
                    e19 = i14;
                    e24 = i19;
                    e10 = i3;
                    e12 = i4;
                    e2 = i5;
                    e25 = i20;
                    e23 = i18;
                    e4 = i7;
                    e21 = i16;
                    e5 = i12;
                    e20 = i15;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // o.q59
    public void delete(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.c.a();
        if (str == null) {
            a2.k0(1);
        } else {
            a2.X(1, str);
        }
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.f(a2);
        }
    }

    @Override // o.q59
    public List e(String str) {
        tl6 c2 = tl6.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.q59
    public WorkInfo.State f(String str) {
        tl6 c2 = tl6.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        WorkInfo.State state = null;
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                state = x59.g(b2.getInt(0));
            }
            return state;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.q59
    public p59 g(String str) {
        tl6 tl6Var;
        int e2;
        int e3;
        int e4;
        int e5;
        int e6;
        int e7;
        int e8;
        int e9;
        int e10;
        int e11;
        int e12;
        int e13;
        int e14;
        int e15;
        p59 p59Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            e2 = y81.e(b2, "required_network_type");
            e3 = y81.e(b2, "requires_charging");
            e4 = y81.e(b2, "requires_device_idle");
            e5 = y81.e(b2, "requires_battery_not_low");
            e6 = y81.e(b2, "requires_storage_not_low");
            e7 = y81.e(b2, "trigger_content_update_delay");
            e8 = y81.e(b2, "trigger_max_content_delay");
            e9 = y81.e(b2, "content_uri_triggers");
            e10 = y81.e(b2, "id");
            e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            e12 = y81.e(b2, "worker_class_name");
            e13 = y81.e(b2, "input_merger_class_name");
            e14 = y81.e(b2, MetricTracker.Object.INPUT);
            e15 = y81.e(b2, "output");
            tl6Var = c2;
        } catch (Throwable th) {
            th = th;
            tl6Var = c2;
        }
        try {
            int e16 = y81.e(b2, "initial_delay");
            int e17 = y81.e(b2, "interval_duration");
            int e18 = y81.e(b2, "flex_duration");
            int e19 = y81.e(b2, "run_attempt_count");
            int e20 = y81.e(b2, "backoff_policy");
            int e21 = y81.e(b2, "backoff_delay_duration");
            int e22 = y81.e(b2, "period_start_time");
            int e23 = y81.e(b2, "minimum_retention_duration");
            int e24 = y81.e(b2, "schedule_requested_at");
            int e25 = y81.e(b2, "run_in_foreground");
            int e26 = y81.e(b2, "out_of_quota_policy");
            if (b2.moveToFirst()) {
                String string = b2.getString(e10);
                String string2 = b2.getString(e12);
                h31 h31Var = new h31();
                h31Var.k(x59.e(b2.getInt(e2)));
                if (b2.getInt(e3) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                h31Var.m(z);
                if (b2.getInt(e4) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h31Var.n(z2);
                if (b2.getInt(e5) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                h31Var.l(z3);
                if (b2.getInt(e6) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                h31Var.o(z4);
                h31Var.p(b2.getLong(e7));
                h31Var.q(b2.getLong(e8));
                h31Var.j(x59.b(b2.getBlob(e9)));
                p59 p59Var2 = new p59(string, string2);
                p59Var2.b = x59.g(b2.getInt(e11));
                p59Var2.d = b2.getString(e13);
                p59Var2.e = androidx.work.b.g(b2.getBlob(e14));
                p59Var2.f = androidx.work.b.g(b2.getBlob(e15));
                p59Var2.g = b2.getLong(e16);
                p59Var2.h = b2.getLong(e17);
                p59Var2.i = b2.getLong(e18);
                p59Var2.k = b2.getInt(e19);
                p59Var2.l = x59.d(b2.getInt(e20));
                p59Var2.m = b2.getLong(e21);
                p59Var2.n = b2.getLong(e22);
                p59Var2.f628o = b2.getLong(e23);
                p59Var2.p = b2.getLong(e24);
                if (b2.getInt(e25) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                p59Var2.q = z5;
                p59Var2.r = x59.f(b2.getInt(e26));
                p59Var2.j = h31Var;
                p59Var = p59Var2;
            } else {
                p59Var = null;
            }
            b2.close();
            tl6Var.release();
            return p59Var;
        } catch (Throwable th2) {
            th = th2;
            b2.close();
            tl6Var.release();
            throw th;
        }
    }

    @Override // o.q59
    public List h(String str) {
        tl6 c2 = tl6.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(androidx.work.b.g(b2.getBlob(0)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.q59
    public List i(String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        tl6 c2 = tl6.c("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            Cursor b2 = ea1.b(this.a, c2, true, null);
            int e2 = y81.e(b2, "id");
            int e3 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e4 = y81.e(b2, "output");
            int e5 = y81.e(b2, "run_attempt_count");
            mt mtVar = new mt();
            mt mtVar2 = new mt();
            while (b2.moveToNext()) {
                if (!b2.isNull(e2)) {
                    String string = b2.getString(e2);
                    if (((ArrayList) mtVar.get(string)) == null) {
                        mtVar.put(string, new ArrayList());
                    }
                }
                if (!b2.isNull(e2)) {
                    String string2 = b2.getString(e2);
                    if (((ArrayList) mtVar2.get(string2)) == null) {
                        mtVar2.put(string2, new ArrayList());
                    }
                }
            }
            b2.moveToPosition(-1);
            v(mtVar);
            u(mtVar2);
            ArrayList arrayList3 = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                if (!b2.isNull(e2)) {
                    arrayList = (ArrayList) mtVar.get(b2.getString(e2));
                } else {
                    arrayList = null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (!b2.isNull(e2)) {
                    arrayList2 = (ArrayList) mtVar2.get(b2.getString(e2));
                } else {
                    arrayList2 = null;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                p59.c cVar = new p59.c();
                cVar.a = b2.getString(e2);
                cVar.b = x59.g(b2.getInt(e3));
                cVar.c = androidx.work.b.g(b2.getBlob(e4));
                cVar.d = b2.getInt(e5);
                cVar.e = arrayList;
                cVar.f = arrayList2;
                arrayList3.add(cVar);
            }
            this.a.setTransactionSuccessful();
            b2.close();
            c2.release();
            return arrayList3;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // o.q59
    public List j(int i2) {
        tl6 tl6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        c2.c0(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "required_network_type");
            int e3 = y81.e(b2, "requires_charging");
            int e4 = y81.e(b2, "requires_device_idle");
            int e5 = y81.e(b2, "requires_battery_not_low");
            int e6 = y81.e(b2, "requires_storage_not_low");
            int e7 = y81.e(b2, "trigger_content_update_delay");
            int e8 = y81.e(b2, "trigger_max_content_delay");
            int e9 = y81.e(b2, "content_uri_triggers");
            int e10 = y81.e(b2, "id");
            int e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e12 = y81.e(b2, "worker_class_name");
            int e13 = y81.e(b2, "input_merger_class_name");
            int e14 = y81.e(b2, MetricTracker.Object.INPUT);
            int e15 = y81.e(b2, "output");
            tl6Var = c2;
            try {
                int e16 = y81.e(b2, "initial_delay");
                int e17 = y81.e(b2, "interval_duration");
                int e18 = y81.e(b2, "flex_duration");
                int e19 = y81.e(b2, "run_attempt_count");
                int e20 = y81.e(b2, "backoff_policy");
                int e21 = y81.e(b2, "backoff_delay_duration");
                int e22 = y81.e(b2, "period_start_time");
                int e23 = y81.e(b2, "minimum_retention_duration");
                int e24 = y81.e(b2, "schedule_requested_at");
                int e25 = y81.e(b2, "run_in_foreground");
                int e26 = y81.e(b2, "out_of_quota_policy");
                int i3 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e10);
                    int i4 = e10;
                    String string2 = b2.getString(e12);
                    int i5 = e12;
                    h31 h31Var = new h31();
                    int i6 = e2;
                    h31Var.k(x59.e(b2.getInt(e2)));
                    if (b2.getInt(e3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h31Var.m(z);
                    if (b2.getInt(e4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h31Var.n(z2);
                    if (b2.getInt(e5) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h31Var.l(z3);
                    if (b2.getInt(e6) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    h31Var.o(z4);
                    int i7 = e3;
                    int i8 = e4;
                    h31Var.p(b2.getLong(e7));
                    h31Var.q(b2.getLong(e8));
                    h31Var.j(x59.b(b2.getBlob(e9)));
                    p59 p59Var = new p59(string, string2);
                    p59Var.b = x59.g(b2.getInt(e11));
                    p59Var.d = b2.getString(e13);
                    p59Var.e = androidx.work.b.g(b2.getBlob(e14));
                    int i9 = i3;
                    p59Var.f = androidx.work.b.g(b2.getBlob(i9));
                    i3 = i9;
                    int i10 = e16;
                    p59Var.g = b2.getLong(i10);
                    int i11 = e13;
                    int i12 = e17;
                    p59Var.h = b2.getLong(i12);
                    int i13 = e5;
                    int i14 = e18;
                    p59Var.i = b2.getLong(i14);
                    int i15 = e19;
                    p59Var.k = b2.getInt(i15);
                    int i16 = e20;
                    p59Var.l = x59.d(b2.getInt(i16));
                    e18 = i14;
                    int i17 = e21;
                    p59Var.m = b2.getLong(i17);
                    int i18 = e22;
                    p59Var.n = b2.getLong(i18);
                    e22 = i18;
                    int i19 = e23;
                    p59Var.f628o = b2.getLong(i19);
                    int i20 = e24;
                    p59Var.p = b2.getLong(i20);
                    int i21 = e25;
                    if (b2.getInt(i21) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    p59Var.q = z5;
                    int i22 = e26;
                    p59Var.r = x59.f(b2.getInt(i22));
                    p59Var.j = h31Var;
                    arrayList.add(p59Var);
                    e26 = i22;
                    e3 = i7;
                    e13 = i11;
                    e16 = i10;
                    e17 = i12;
                    e19 = i15;
                    e24 = i20;
                    e10 = i4;
                    e12 = i5;
                    e2 = i6;
                    e25 = i21;
                    e23 = i19;
                    e4 = i8;
                    e21 = i17;
                    e5 = i13;
                    e20 = i16;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // o.q59
    public int k() {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.i.a();
        this.a.beginTransaction();
        try {
            int H = a2.H();
            this.a.setTransactionSuccessful();
            return H;
        } finally {
            this.a.endTransaction();
            this.i.f(a2);
        }
    }

    @Override // o.q59
    public int l(String str, long j) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.h.a();
        a2.c0(1, j);
        if (str == null) {
            a2.k0(2);
        } else {
            a2.X(2, str);
        }
        this.a.beginTransaction();
        try {
            int H = a2.H();
            this.a.setTransactionSuccessful();
            return H;
        } finally {
            this.a.endTransaction();
            this.h.f(a2);
        }
    }

    @Override // o.q59
    public List m(String str) {
        tl6 c2 = tl6.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c2.k0(1);
        } else {
            c2.X(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "id");
            int e3 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                p59.b bVar = new p59.b();
                bVar.a = b2.getString(e2);
                bVar.b = x59.g(b2.getInt(e3));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.q59
    public List n(int i2) {
        tl6 tl6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        c2.c0(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "required_network_type");
            int e3 = y81.e(b2, "requires_charging");
            int e4 = y81.e(b2, "requires_device_idle");
            int e5 = y81.e(b2, "requires_battery_not_low");
            int e6 = y81.e(b2, "requires_storage_not_low");
            int e7 = y81.e(b2, "trigger_content_update_delay");
            int e8 = y81.e(b2, "trigger_max_content_delay");
            int e9 = y81.e(b2, "content_uri_triggers");
            int e10 = y81.e(b2, "id");
            int e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e12 = y81.e(b2, "worker_class_name");
            int e13 = y81.e(b2, "input_merger_class_name");
            int e14 = y81.e(b2, MetricTracker.Object.INPUT);
            int e15 = y81.e(b2, "output");
            tl6Var = c2;
            try {
                int e16 = y81.e(b2, "initial_delay");
                int e17 = y81.e(b2, "interval_duration");
                int e18 = y81.e(b2, "flex_duration");
                int e19 = y81.e(b2, "run_attempt_count");
                int e20 = y81.e(b2, "backoff_policy");
                int e21 = y81.e(b2, "backoff_delay_duration");
                int e22 = y81.e(b2, "period_start_time");
                int e23 = y81.e(b2, "minimum_retention_duration");
                int e24 = y81.e(b2, "schedule_requested_at");
                int e25 = y81.e(b2, "run_in_foreground");
                int e26 = y81.e(b2, "out_of_quota_policy");
                int i3 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e10);
                    int i4 = e10;
                    String string2 = b2.getString(e12);
                    int i5 = e12;
                    h31 h31Var = new h31();
                    int i6 = e2;
                    h31Var.k(x59.e(b2.getInt(e2)));
                    if (b2.getInt(e3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h31Var.m(z);
                    if (b2.getInt(e4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h31Var.n(z2);
                    if (b2.getInt(e5) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h31Var.l(z3);
                    if (b2.getInt(e6) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    h31Var.o(z4);
                    int i7 = e3;
                    int i8 = e4;
                    h31Var.p(b2.getLong(e7));
                    h31Var.q(b2.getLong(e8));
                    h31Var.j(x59.b(b2.getBlob(e9)));
                    p59 p59Var = new p59(string, string2);
                    p59Var.b = x59.g(b2.getInt(e11));
                    p59Var.d = b2.getString(e13);
                    p59Var.e = androidx.work.b.g(b2.getBlob(e14));
                    int i9 = i3;
                    p59Var.f = androidx.work.b.g(b2.getBlob(i9));
                    i3 = i9;
                    int i10 = e16;
                    p59Var.g = b2.getLong(i10);
                    int i11 = e13;
                    int i12 = e17;
                    p59Var.h = b2.getLong(i12);
                    int i13 = e5;
                    int i14 = e18;
                    p59Var.i = b2.getLong(i14);
                    int i15 = e19;
                    p59Var.k = b2.getInt(i15);
                    int i16 = e20;
                    p59Var.l = x59.d(b2.getInt(i16));
                    e18 = i14;
                    int i17 = e21;
                    p59Var.m = b2.getLong(i17);
                    int i18 = e22;
                    p59Var.n = b2.getLong(i18);
                    e22 = i18;
                    int i19 = e23;
                    p59Var.f628o = b2.getLong(i19);
                    int i20 = e24;
                    p59Var.p = b2.getLong(i20);
                    int i21 = e25;
                    if (b2.getInt(i21) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    p59Var.q = z5;
                    int i22 = e26;
                    p59Var.r = x59.f(b2.getInt(i22));
                    p59Var.j = h31Var;
                    arrayList.add(p59Var);
                    e26 = i22;
                    e3 = i7;
                    e13 = i11;
                    e16 = i10;
                    e17 = i12;
                    e19 = i15;
                    e24 = i20;
                    e10 = i4;
                    e12 = i5;
                    e2 = i6;
                    e25 = i21;
                    e23 = i19;
                    e4 = i8;
                    e21 = i17;
                    e5 = i13;
                    e20 = i16;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // o.q59
    public void o(String str, androidx.work.b bVar) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.d.a();
        byte[] k = androidx.work.b.k(bVar);
        if (k == null) {
            a2.k0(1);
        } else {
            a2.f0(1, k);
        }
        if (str == null) {
            a2.k0(2);
        } else {
            a2.X(2, str);
        }
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.f(a2);
        }
    }

    @Override // o.q59
    public List p() {
        tl6 tl6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        tl6 c2 = tl6.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            int e2 = y81.e(b2, "required_network_type");
            int e3 = y81.e(b2, "requires_charging");
            int e4 = y81.e(b2, "requires_device_idle");
            int e5 = y81.e(b2, "requires_battery_not_low");
            int e6 = y81.e(b2, "requires_storage_not_low");
            int e7 = y81.e(b2, "trigger_content_update_delay");
            int e8 = y81.e(b2, "trigger_max_content_delay");
            int e9 = y81.e(b2, "content_uri_triggers");
            int e10 = y81.e(b2, "id");
            int e11 = y81.e(b2, RemoteConfigConstants$ResponseFieldKey.STATE);
            int e12 = y81.e(b2, "worker_class_name");
            int e13 = y81.e(b2, "input_merger_class_name");
            int e14 = y81.e(b2, MetricTracker.Object.INPUT);
            int e15 = y81.e(b2, "output");
            tl6Var = c2;
            try {
                int e16 = y81.e(b2, "initial_delay");
                int e17 = y81.e(b2, "interval_duration");
                int e18 = y81.e(b2, "flex_duration");
                int e19 = y81.e(b2, "run_attempt_count");
                int e20 = y81.e(b2, "backoff_policy");
                int e21 = y81.e(b2, "backoff_delay_duration");
                int e22 = y81.e(b2, "period_start_time");
                int e23 = y81.e(b2, "minimum_retention_duration");
                int e24 = y81.e(b2, "schedule_requested_at");
                int e25 = y81.e(b2, "run_in_foreground");
                int e26 = y81.e(b2, "out_of_quota_policy");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e10);
                    int i3 = e10;
                    String string2 = b2.getString(e12);
                    int i4 = e12;
                    h31 h31Var = new h31();
                    int i5 = e2;
                    h31Var.k(x59.e(b2.getInt(e2)));
                    if (b2.getInt(e3) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h31Var.m(z);
                    if (b2.getInt(e4) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h31Var.n(z2);
                    if (b2.getInt(e5) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h31Var.l(z3);
                    if (b2.getInt(e6) != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    h31Var.o(z4);
                    int i6 = e3;
                    int i7 = e4;
                    h31Var.p(b2.getLong(e7));
                    h31Var.q(b2.getLong(e8));
                    h31Var.j(x59.b(b2.getBlob(e9)));
                    p59 p59Var = new p59(string, string2);
                    p59Var.b = x59.g(b2.getInt(e11));
                    p59Var.d = b2.getString(e13);
                    p59Var.e = androidx.work.b.g(b2.getBlob(e14));
                    int i8 = i2;
                    p59Var.f = androidx.work.b.g(b2.getBlob(i8));
                    i2 = i8;
                    int i9 = e16;
                    p59Var.g = b2.getLong(i9);
                    int i10 = e14;
                    int i11 = e17;
                    p59Var.h = b2.getLong(i11);
                    int i12 = e5;
                    int i13 = e18;
                    p59Var.i = b2.getLong(i13);
                    int i14 = e19;
                    p59Var.k = b2.getInt(i14);
                    int i15 = e20;
                    p59Var.l = x59.d(b2.getInt(i15));
                    e18 = i13;
                    int i16 = e21;
                    p59Var.m = b2.getLong(i16);
                    int i17 = e22;
                    p59Var.n = b2.getLong(i17);
                    e22 = i17;
                    int i18 = e23;
                    p59Var.f628o = b2.getLong(i18);
                    int i19 = e24;
                    p59Var.p = b2.getLong(i19);
                    int i20 = e25;
                    if (b2.getInt(i20) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    p59Var.q = z5;
                    int i21 = e26;
                    p59Var.r = x59.f(b2.getInt(i21));
                    p59Var.j = h31Var;
                    arrayList.add(p59Var);
                    e26 = i21;
                    e3 = i6;
                    e14 = i10;
                    e16 = i9;
                    e17 = i11;
                    e19 = i14;
                    e24 = i19;
                    e10 = i3;
                    e12 = i4;
                    e2 = i5;
                    e25 = i20;
                    e23 = i18;
                    e4 = i7;
                    e21 = i16;
                    e5 = i12;
                    e20 = i15;
                }
                b2.close();
                tl6Var.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                tl6Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            tl6Var = c2;
        }
    }

    @Override // o.q59
    public boolean q() {
        boolean z = false;
        tl6 c2 = tl6.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor b2 = ea1.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                if (b2.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            b2.close();
            c2.release();
        }
    }

    @Override // o.q59
    public int r(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.g.a();
        if (str == null) {
            a2.k0(1);
        } else {
            a2.X(1, str);
        }
        this.a.beginTransaction();
        try {
            int H = a2.H();
            this.a.setTransactionSuccessful();
            return H;
        } finally {
            this.a.endTransaction();
            this.g.f(a2);
        }
    }

    @Override // o.q59
    public int s(String str) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.f.a();
        if (str == null) {
            a2.k0(1);
        } else {
            a2.X(1, str);
        }
        this.a.beginTransaction();
        try {
            int H = a2.H();
            this.a.setTransactionSuccessful();
            return H;
        } finally {
            this.a.endTransaction();
            this.f.f(a2);
        }
    }

    @Override // o.q59
    public void t(String str, long j) {
        this.a.assertNotSuspendingTransaction();
        mt7 a2 = this.e.a();
        a2.c0(1, j);
        if (str == null) {
            a2.k0(2);
        } else {
            a2.X(2, str);
        }
        this.a.beginTransaction();
        try {
            a2.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.f(a2);
        }
    }

    public final void u(mt mtVar) {
        ArrayList arrayList;
        int i2;
        Set<String> keySet = mtVar.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (mtVar.size() > 999) {
            mt mtVar2 = new mt((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = mtVar.size();
            int i3 = 0;
            loop0: while (true) {
                i2 = 0;
                while (i3 < size) {
                    mtVar2.put((String) mtVar.j(i3), (ArrayList) mtVar.n(i3));
                    i3++;
                    i2++;
                    if (i2 == 999) {
                        break;
                    }
                }
                u(mtVar2);
                mtVar2 = new mt((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i2 > 0) {
                u(mtVar2);
                return;
            }
            return;
        }
        StringBuilder b2 = nq7.b();
        b2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        nq7.a(b2, size2);
        b2.append(")");
        tl6 c2 = tl6.c(b2.toString(), size2);
        int i4 = 1;
        for (String str : keySet) {
            if (str == null) {
                c2.k0(i4);
            } else {
                c2.X(i4, str);
            }
            i4++;
        }
        Cursor b3 = ea1.b(this.a, c2, false, null);
        try {
            int d2 = y81.d(b3, "work_spec_id");
            if (d2 == -1) {
                return;
            }
            while (b3.moveToNext()) {
                if (!b3.isNull(d2) && (arrayList = (ArrayList) mtVar.get(b3.getString(d2))) != null) {
                    arrayList.add(androidx.work.b.g(b3.getBlob(0)));
                }
            }
        } finally {
            b3.close();
        }
    }

    public final void v(mt mtVar) {
        ArrayList arrayList;
        int i2;
        Set<String> keySet = mtVar.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (mtVar.size() > 999) {
            mt mtVar2 = new mt((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = mtVar.size();
            int i3 = 0;
            loop0: while (true) {
                i2 = 0;
                while (i3 < size) {
                    mtVar2.put((String) mtVar.j(i3), (ArrayList) mtVar.n(i3));
                    i3++;
                    i2++;
                    if (i2 == 999) {
                        break;
                    }
                }
                v(mtVar2);
                mtVar2 = new mt((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i2 > 0) {
                v(mtVar2);
                return;
            }
            return;
        }
        StringBuilder b2 = nq7.b();
        b2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        nq7.a(b2, size2);
        b2.append(")");
        tl6 c2 = tl6.c(b2.toString(), size2);
        int i4 = 1;
        for (String str : keySet) {
            if (str == null) {
                c2.k0(i4);
            } else {
                c2.X(i4, str);
            }
            i4++;
        }
        Cursor b3 = ea1.b(this.a, c2, false, null);
        try {
            int d2 = y81.d(b3, "work_spec_id");
            if (d2 == -1) {
                return;
            }
            while (b3.moveToNext()) {
                if (!b3.isNull(d2) && (arrayList = (ArrayList) mtVar.get(b3.getString(d2))) != null) {
                    arrayList.add(b3.getString(0));
                }
            }
        } finally {
            b3.close();
        }
    }
}
