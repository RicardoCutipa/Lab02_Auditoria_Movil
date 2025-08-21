package kotlinx.coroutines.flow;

import o.dn7;
import o.io2;
import o.mo2;
import o.p87;
/* loaded from: classes5.dex */
public final class StartedLazily implements p87 {
    @Override // o.p87
    public io2 a(dn7 dn7Var) {
        return mo2.E(new StartedLazily$command$1(dn7Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
