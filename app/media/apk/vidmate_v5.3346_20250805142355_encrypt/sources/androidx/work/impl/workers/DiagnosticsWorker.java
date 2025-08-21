package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import g0.g;
import g0.i;
import g0.k;
import g0.l;
import g0.o;
import g0.p;
import g0.q;
import g0.s;
import g0.t;
import g0.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import u1.a;
import x.b;
import x.h;
import y.j;
/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    static {
        h.b("DiagnosticsWrkr");
    }

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static void h(k kVar, s sVar, g0.h hVar, ArrayList arrayList) {
        String str;
        if (Build.VERSION.SDK_INT >= 23) {
            str = "Job Id";
        } else {
            str = "Alarm Id";
        }
        String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", str);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            g a6 = ((i) hVar).a(oVar.f1451a);
            Integer num = null;
            if (a6 != null) {
                num = Integer.valueOf(a6.f1439b);
            }
            String str2 = oVar.f1451a;
            l lVar = (l) kVar;
            lVar.getClass();
            p.k a7 = p.k.a(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                a7.G(1);
            } else {
                a7.H(1, str2);
            }
            lVar.f1445a.b();
            Cursor g6 = lVar.f1445a.g(a7);
            try {
                ArrayList arrayList2 = new ArrayList(g6.getCount());
                while (g6.moveToNext()) {
                    arrayList2.add(g6.getString(0));
                }
                g6.close();
                a7.I();
                String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", oVar.f1451a, oVar.f1453c, num, oVar.f1452b.name(), TextUtils.join(",", arrayList2), TextUtils.join(",", ((t) sVar).a(oVar.f1451a)));
            } catch (Throwable th) {
                g6.close();
                a7.I();
                throw th;
            }
        }
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.a.c g() {
        p.k kVar;
        int q6;
        int q7;
        int q8;
        int q9;
        int q10;
        int q11;
        int q12;
        int q13;
        int q14;
        int q15;
        int q16;
        int q17;
        int q18;
        int q19;
        g0.h hVar;
        k kVar2;
        s sVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        WorkDatabase workDatabase = j.b(this.f202a).f4716c;
        p n6 = workDatabase.n();
        k l6 = workDatabase.l();
        s o6 = workDatabase.o();
        g0.h k6 = workDatabase.k();
        q qVar = (q) n6;
        qVar.getClass();
        p.k a6 = p.k.a(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        a6.F(1, System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        qVar.f1470a.b();
        Cursor g6 = qVar.f1470a.g(a6);
        try {
            q6 = a.q(g6, "required_network_type");
            q7 = a.q(g6, "requires_charging");
            q8 = a.q(g6, "requires_device_idle");
            q9 = a.q(g6, "requires_battery_not_low");
            q10 = a.q(g6, "requires_storage_not_low");
            q11 = a.q(g6, "trigger_content_update_delay");
            q12 = a.q(g6, "trigger_max_content_delay");
            q13 = a.q(g6, "content_uri_triggers");
            q14 = a.q(g6, "id");
            q15 = a.q(g6, "state");
            q16 = a.q(g6, "worker_class_name");
            q17 = a.q(g6, "input_merger_class_name");
            q18 = a.q(g6, "input");
            q19 = a.q(g6, "output");
            kVar = a6;
        } catch (Throwable th) {
            th = th;
            kVar = a6;
        }
        try {
            int q20 = a.q(g6, "initial_delay");
            int q21 = a.q(g6, "interval_duration");
            int q22 = a.q(g6, "flex_duration");
            int q23 = a.q(g6, "run_attempt_count");
            int q24 = a.q(g6, "backoff_policy");
            int q25 = a.q(g6, "backoff_delay_duration");
            int q26 = a.q(g6, "period_start_time");
            int q27 = a.q(g6, "minimum_retention_duration");
            int q28 = a.q(g6, "schedule_requested_at");
            int q29 = a.q(g6, "run_in_foreground");
            int q30 = a.q(g6, "out_of_quota_policy");
            int i6 = q19;
            ArrayList arrayList = new ArrayList(g6.getCount());
            while (g6.moveToNext()) {
                String string = g6.getString(q14);
                int i7 = q14;
                String string2 = g6.getString(q16);
                int i8 = q16;
                b bVar = new b();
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
                int i11 = q8;
                bVar.f4598f = g6.getLong(q11);
                bVar.f4599g = g6.getLong(q12);
                bVar.f4600h = u.a(g6.getBlob(q13));
                o oVar = new o(string, string2);
                oVar.f1452b = u.e(g6.getInt(q15));
                oVar.f1454d = g6.getString(q17);
                oVar.e = androidx.work.b.a(g6.getBlob(q18));
                int i12 = i6;
                oVar.f1455f = androidx.work.b.a(g6.getBlob(i12));
                int i13 = q15;
                i6 = i12;
                int i14 = q20;
                oVar.f1456g = g6.getLong(i14);
                int i15 = q17;
                int i16 = q21;
                oVar.f1457h = g6.getLong(i16);
                int i17 = q18;
                int i18 = q22;
                oVar.f1458i = g6.getLong(i18);
                int i19 = q23;
                oVar.f1460k = g6.getInt(i19);
                int i20 = q24;
                oVar.f1461l = u.b(g6.getInt(i20));
                q22 = i18;
                int i21 = q25;
                oVar.f1462m = g6.getLong(i21);
                int i22 = q26;
                oVar.f1463n = g6.getLong(i22);
                q26 = i22;
                int i23 = q27;
                oVar.f1464o = g6.getLong(i23);
                q27 = i23;
                int i24 = q28;
                oVar.f1465p = g6.getLong(i24);
                int i25 = q29;
                if (g6.getInt(i25) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                oVar.f1466q = z9;
                int i26 = q30;
                oVar.f1467r = u.d(g6.getInt(i26));
                oVar.f1459j = bVar;
                arrayList.add(oVar);
                q30 = i26;
                q7 = i10;
                q15 = i13;
                q17 = i15;
                q28 = i24;
                q16 = i8;
                q6 = i9;
                q8 = i11;
                q29 = i25;
                q20 = i14;
                q14 = i7;
                q25 = i21;
                q18 = i17;
                q21 = i16;
                q23 = i19;
                q24 = i20;
            }
            g6.close();
            kVar.I();
            ArrayList d2 = qVar.d();
            ArrayList b6 = qVar.b();
            if (!arrayList.isEmpty()) {
                h.a().getClass();
                h a7 = h.a();
                hVar = k6;
                kVar2 = l6;
                sVar = o6;
                h(kVar2, sVar, hVar, arrayList);
                a7.getClass();
            } else {
                hVar = k6;
                kVar2 = l6;
                sVar = o6;
            }
            if (!d2.isEmpty()) {
                h.a().getClass();
                h a8 = h.a();
                h(kVar2, sVar, hVar, d2);
                a8.getClass();
            }
            if (!b6.isEmpty()) {
                h.a().getClass();
                h a9 = h.a();
                h(kVar2, sVar, hVar, b6);
                a9.getClass();
            }
            return new ListenableWorker.a.c();
        } catch (Throwable th2) {
            th = th2;
            g6.close();
            kVar.I();
            throw th;
        }
    }
}
