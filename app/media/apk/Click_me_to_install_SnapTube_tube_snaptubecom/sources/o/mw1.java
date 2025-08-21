package o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.dayuwuxian.clean.util.AppUtil;
import com.wandoujia.base.config.GlobalConfig;
import o.qc1;
/* loaded from: classes2.dex */
public final class mw1 implements qc1 {
    public final Context a;
    public final ko b;

    public mw1(Context context, ko koVar) {
        cr3.f(context, "mContext");
        cr3.f(koVar, "mModel");
        this.a = context;
        this.b = koVar;
    }

    @Override // o.qc1
    public Class a() {
        return Drawable.class;
    }

    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        Drawable x;
        cr3.f(priority, "priority");
        cr3.f(aVar, "callback");
        try {
            if (this.b.a() != null) {
                ApplicationInfo a = this.b.a();
                cr3.c(a);
                x = a.loadIcon(this.a.getPackageManager());
            } else {
                x = AppUtil.x(this.b.b());
            }
            aVar.f(x);
        } catch (Exception unused) {
            aVar.f(ContextCompat.getDrawable(GlobalConfig.getAppContext(), 17629184));
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.LOCAL;
    }

    @Override // o.qc1
    public void b() {
    }

    @Override // o.qc1
    public void cancel() {
    }
}
