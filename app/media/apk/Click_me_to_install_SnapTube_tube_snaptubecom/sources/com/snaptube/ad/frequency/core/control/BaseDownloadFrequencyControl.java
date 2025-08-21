package com.snaptube.ad.frequency.core.control;

import android.os.Bundle;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import o.cr3;
import o.t20;
import o.tu2;
import o.uc;
import o.y9;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class BaseDownloadFrequencyControl extends t20 {
    @Override // o.t20, o.du2
    public Bundle a(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        Bundle bundle2 = new Bundle();
        bundle2.putLong("min_impression_seconds_for_reward", d().c().h(str, bundle));
        return bundle2;
    }

    @Override // o.t20, o.du2
    public uc b(final String str, final Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return y9.a(y9.a(d().e().b(str, bundle), new tu2() { // from class: com.snaptube.ad.frequency.core.control.BaseDownloadFrequencyControl$checkShowFrequency$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                return BaseDownloadFrequencyControl.this.d().e().d(str, bundle);
            }
        }), new tu2() { // from class: com.snaptube.ad.frequency.core.control.BaseDownloadFrequencyControl$checkShowFrequency$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final uc invoke() {
                uc b;
                b = super/*o.t20*/.b(str, bundle);
                return b;
            }
        });
    }

    @Override // o.t20, o.du2
    public uc c(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return uc.c.d;
    }
}
