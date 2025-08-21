package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.d;
import java.util.ArrayList;
import java.util.List;
import o.gb4;
import o.p59;
import o.q49;
/* loaded from: classes.dex */
public class b {
    public static final String e = gb4.f("ConstraintsCmdHandler");
    public final Context a;
    public final int b;
    public final d c;
    public final q49 d;

    public b(Context context, int i, d dVar) {
        this.a = context;
        this.b = i;
        this.c = dVar;
        this.d = new q49(context, dVar.f(), null);
    }

    public void a() {
        List<p59> d = this.c.g().u().r().d();
        ConstraintProxy.a(this.a, d);
        this.d.d(d);
        ArrayList<p59> arrayList = new ArrayList(d.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (p59 p59Var : d) {
            String str = p59Var.a;
            if (currentTimeMillis >= p59Var.a() && (!p59Var.b() || this.d.c(str))) {
                arrayList.add(p59Var);
            }
        }
        for (p59 p59Var2 : arrayList) {
            String str2 = p59Var2.a;
            Intent b = a.b(this.a, str2);
            gb4.c().a(e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            d dVar = this.c;
            dVar.k(new d.b(dVar, b, this.b));
        }
        this.d.e();
    }
}
