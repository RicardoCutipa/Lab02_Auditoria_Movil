package com.snaptube.premium.ads;

import com.snaptube.premium.ads.AdsVideoProvider;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.vu0;
import o.vu2;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0001*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "", "Lcom/snaptube/premium/ads/AdsVideoProvider$b;", "invoke", "(Ljava/lang/Throwable;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
final class AdsVideoProvider$getListObserver$3 extends Lambda implements vu2 {
    public static final AdsVideoProvider$getListObserver$3 INSTANCE = new AdsVideoProvider$getListObserver$3();

    public AdsVideoProvider$getListObserver$3() {
        super(1);
    }

    @Override // o.vu2
    public final List<AdsVideoProvider.b> invoke(Throwable th) {
        ProductionEnv.printStacktrace(th);
        return vu0.j();
    }
}
