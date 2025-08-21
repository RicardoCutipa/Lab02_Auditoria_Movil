package r4;

import java.util.Collections;
import java.util.Map;
/* compiled from: MapsJVM.kt */
/* loaded from: classes.dex */
public class k extends u1.a {
    public static final <K, V> Map<K, V> T(q4.d<? extends K, ? extends V> dVar) {
        y4.f.f(dVar, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(dVar.f4122a, dVar.f4123b);
        y4.f.e(singletonMap, "singletonMap(...)");
        return singletonMap;
    }
}
