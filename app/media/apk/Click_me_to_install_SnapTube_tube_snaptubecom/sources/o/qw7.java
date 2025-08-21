package o;

import android.os.Bundle;
import com.phoenix.extensions.PagerSlidingTabStrip;
/* loaded from: classes4.dex */
public class qw7 {
    public final String a;
    public PagerSlidingTabStrip.f b;
    public Class c;
    public Bundle d;

    public qw7(String str, PagerSlidingTabStrip.f fVar, Class cls, Bundle bundle) {
        this.a = str;
        this.b = fVar;
        this.c = cls;
        this.d = bundle;
    }

    public Bundle a() {
        return this.d;
    }

    public Class b() {
        return this.c;
    }

    public PagerSlidingTabStrip.f c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public void e(Bundle bundle) {
        this.d = bundle;
    }

    public qw7(PagerSlidingTabStrip.f fVar, Class cls, Bundle bundle) {
        this("unknown", fVar, cls, bundle);
    }
}
