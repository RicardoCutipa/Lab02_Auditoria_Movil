package com.snaptube.ad.frequency.core.control;

import android.os.Bundle;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.concurrent.TimeUnit;
import o.cr3;
import o.t20;
import o.tu2;
import o.uc;
import o.vl5;
import o.y9;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class HotStartFrequencyControl extends t20 {
    @Override // o.t20, o.du2
    public Bundle a(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        Bundle bundle2 = new Bundle();
        bundle2.putLong("min_imp_second_between_full_screen_ad", d().c().g(str));
        return bundle2;
    }

    @Override // o.t20, o.du2
    public uc b(final String str, final Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return y9.a(y9.a(super.b(str, bundle), new tu2() { // from class: com.snaptube.ad.frequency.core.control.HotStartFrequencyControl$checkShowFrequency$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                uc h;
                h = HotStartFrequencyControl.this.h(str, bundle);
                return h;
            }
        }), new tu2() { // from class: com.snaptube.ad.frequency.core.control.HotStartFrequencyControl$checkShowFrequency$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                uc g;
                g = HotStartFrequencyControl.this.g(str, bundle);
                return g;
            }
        });
    }

    @Override // o.t20, o.du2
    public uc c(final String str, final Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return y9.a(super.c(str, bundle), new tu2() { // from class: com.snaptube.ad.frequency.core.control.HotStartFrequencyControl$checkLoadFrequency$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                uc g;
                g = HotStartFrequencyControl.this.g(str, bundle);
                return g;
            }
        });
    }

    public final uc g(String str, Bundle bundle) {
        long d = vl5.d(bundle);
        long currentTimeMillis = System.currentTimeMillis() - d;
        if (d > 0 && currentTimeMillis <= TimeUnit.SECONDS.toMillis(d().c().g(str))) {
            return new uc.b("in min impression interval", String.valueOf(currentTimeMillis));
        }
        return uc.c.d;
    }

    public final uc h(String str, Bundle bundle) {
        long currentTimeMillis = System.currentTimeMillis() - vl5.c(bundle);
        if (currentTimeMillis <= TimeUnit.SECONDS.toMillis(d().c().f(str))) {
            return new uc.b("in min background stay interval", String.valueOf(currentTimeMillis));
        }
        return uc.c.d;
    }
}
