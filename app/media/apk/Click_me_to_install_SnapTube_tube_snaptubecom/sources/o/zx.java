package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public class zx implements vl3 {
    public static final long h = TimeUnit.SECONDS.toMillis(8);
    public final List a;
    public final String b;
    public final int c;
    public final long d;
    public long e;
    public int f;
    public vl3 g;

    public zx(String str, int i) {
        this(str, i, h, null);
    }

    @Override // o.vl3
    public View a(int i) {
        int i2 = this.f;
        if (i2 < 1) {
            return null;
        }
        if (i2 == 1) {
            this.a.add(Integer.valueOf(i));
            long currentTimeMillis = System.currentTimeMillis() - this.e;
            if (this.a.size() == this.c || currentTimeMillis > this.d) {
                this.f = 2;
                c();
            }
        }
        return this.g.a(i);
    }

    @Override // o.vl3
    public void b(Context context, int i, View view, ViewGroup viewGroup) {
        this.g.b(context, i, view, viewGroup);
    }

    public final void c() {
        StringBuilder sb = new StringBuilder();
        for (Integer num : this.a) {
            sb.append(num);
            sb.append(RequestTimeModel.DELIMITER);
        }
        String sb2 = sb.toString();
        GlobalConfig.c.b().edit().putString(this.b, sb2).apply();
        ProductionEnv.d("InflatePool", "save ids: " + sb2);
    }

    public zx(String str, int i, long j, vl3 vl3Var) {
        this.a = new LinkedList();
        this.f = 0;
        this.b = "pre_inflate_ids" + str;
        this.c = i < 0 ? 8 : i;
        this.d = j < 0 ? h : j;
        this.g = vl3Var == null ? new fb6() : vl3Var;
    }
}
