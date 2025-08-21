package p1;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class p4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e7 f3869b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q4 f3870c;

    public /* synthetic */ p4(q4 q4Var, e7 e7Var, int i6) {
        this.f3868a = i6;
        this.f3870c = q4Var;
        this.f3869b = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3868a) {
            case 0:
                this.f3870c.f3883a.I();
                v6 v6Var = this.f3870c.f3883a;
                e7 e7Var = this.f3869b;
                v6Var.i().n();
                v6Var.G();
                a1.n.d(e7Var.f3518a);
                v6Var.A(e7Var);
                return;
            case 1:
                this.f3870c.f3883a.I();
                v6 v6Var2 = this.f3870c.f3883a;
                e7 e7Var2 = this.f3869b;
                if (v6Var2.f4006u != null) {
                    ArrayList arrayList = new ArrayList();
                    v6Var2.f4007v = arrayList;
                    arrayList.addAll(v6Var2.f4006u);
                }
                d D = v6Var2.D();
                String str = e7Var2.f3518a;
                a1.n.d(str);
                D.n();
                D.s();
                try {
                    SQLiteDatabase y5 = D.y();
                    String[] strArr = {str};
                    int delete = y5.delete("apps", "app_id=?", strArr) + 0 + y5.delete("events", "app_id=?", strArr) + y5.delete("user_attributes", "app_id=?", strArr) + y5.delete("conditional_properties", "app_id=?", strArr) + y5.delete("raw_events", "app_id=?", strArr) + y5.delete("raw_events_metadata", "app_id=?", strArr) + y5.delete("queue", "app_id=?", strArr) + y5.delete("audience_filter_values", "app_id=?", strArr) + y5.delete("main_event_params", "app_id=?", strArr);
                    if (delete > 0) {
                        D.k().f3775o.c("Reset analytics data. app, records", str, Integer.valueOf(delete));
                    }
                } catch (SQLiteException e) {
                    D.k().f3767g.c("Error resetting analytics data. appId, error", m3.x(str), e);
                }
                if (e7Var2.f3524h) {
                    v6Var2.y(e7Var2);
                    return;
                }
                return;
            default:
                this.f3870c.f3883a.I();
                this.f3870c.f3883a.y(this.f3869b);
                return;
        }
    }
}
