package net.pubnative.mediation.utils;

import kotlin.Metadata;
import kotlin.random.Random;
import o.pp3;
import o.tb6;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lnet/pubnative/mediation/utils/RandomAbility;", "", "()V", "TAG", "", "hitPercentageProbability", "", "percentage", "", "randomFloatBetween", "", "min", "max", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RandomAbility {
    @NotNull
    public static final RandomAbility INSTANCE = new RandomAbility();
    @NotNull
    public static final String TAG = "ProbabilityUtils";

    private RandomAbility() {
    }

    public final boolean hitPercentageProbability(int i) {
        if (i <= 0) {
            return false;
        }
        if (i < 100 && tb6.n(new pp3(1, 100), Random.Default) > i) {
            return false;
        }
        return true;
    }

    public final float randomFloatBetween(float f, float f2) {
        return f + ((f2 - f) * Random.Default.nextFloat());
    }
}
