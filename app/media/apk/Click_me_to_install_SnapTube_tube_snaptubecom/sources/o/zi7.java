package o;

import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.specialclean.SpecialScanBean;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public final class zi7 {
    public static final zi7 a = new zi7();
    public static AtomicBoolean b = new AtomicBoolean(true);

    public static final Boolean g() {
        boolean z;
        try {
            a.e();
            if (no5.g()) {
                GlobalConfig.setLastSpecialCleanScanTime(System.currentTimeMillis());
            }
            z = true;
            b.set(true);
        } catch (Exception unused) {
            z = false;
            b.set(false);
        }
        return Boolean.valueOf(z);
    }

    public static final Boolean h() {
        b.set(true);
        return Boolean.TRUE;
    }

    public final boolean c() {
        return b.get();
    }

    public final boolean d() {
        if (Math.abs(System.currentTimeMillis() - CleanModule.SPECIAL_APP.getLastBackgroundScanTime()) > TimeUnit.HOURS.toMillis(24L)) {
            return true;
        }
        return false;
    }

    public final void e() {
        cj7.a.a();
        com.dayuwuxian.clean.specialclean.a aVar = com.dayuwuxian.clean.specialclean.a.a;
        SpecialScanBean j = br0.j();
        cr3.e(j, "getOnlineSpecialScanBean()");
        aVar.c(j);
        CleanModule.SPECIAL_APP.saveLastBackgroundScanTime();
    }

    public final vc5 f() {
        b.set(false);
        boolean isNeedSpecialCleanScan = GlobalConfig.isNeedSpecialCleanScan();
        ProductionEnv.d("SpecialCleanManager", "startSpecialScan " + isNeedSpecialCleanScan);
        if (GlobalConfig.isNeedSpecialCleanScan()) {
            vc5 B = vc5.l(new Callable() { // from class: o.xi7
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean g;
                    g = zi7.g();
                    return g;
                }
            }).B(ou6.c());
            cr3.e(B, "fromCallable {\n        t…scribeOn(Schedulers.io())");
            return B;
        }
        vc5 B2 = vc5.l(new Callable() { // from class: o.yi7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean h;
                h = zi7.h();
                return h;
            }
        }).B(ou6.c());
        cr3.e(B2, "fromCallable {\n        i…scribeOn(Schedulers.io())");
        return B2;
    }
}
