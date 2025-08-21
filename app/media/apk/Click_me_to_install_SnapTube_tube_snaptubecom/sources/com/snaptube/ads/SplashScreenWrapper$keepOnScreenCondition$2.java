package com.snaptube.ads;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.nk7;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/nk7$d;", "invoke", "()Lo/nk7$d;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class SplashScreenWrapper$keepOnScreenCondition$2 extends Lambda implements tu2 {
    public static final SplashScreenWrapper$keepOnScreenCondition$2 INSTANCE = new SplashScreenWrapper$keepOnScreenCondition$2();

    public SplashScreenWrapper$keepOnScreenCondition$2() {
        super(0);
    }

    public static final boolean b() {
        boolean z;
        z = SplashScreenWrapper.c;
        return z;
    }

    @Override // o.tu2
    @NotNull
    public final nk7.d invoke() {
        return new nk7.d() { // from class: com.snaptube.ads.b
            @Override // o.nk7.d
            public final boolean a() {
                boolean b;
                b = SplashScreenWrapper$keepOnScreenCondition$2.b();
                return b;
            }
        };
    }
}
