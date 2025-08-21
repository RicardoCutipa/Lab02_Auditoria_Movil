package o;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.builders.SetBuilder;
/* loaded from: classes5.dex */
public class g57 {
    public static Set a(Set set) {
        cr3.f(set, "builder");
        return ((SetBuilder) set).build();
    }

    public static Set b() {
        return new SetBuilder();
    }

    public static Set c(int i) {
        return new SetBuilder(i);
    }

    public static Set d(Object obj) {
        Set singleton = Collections.singleton(obj);
        cr3.e(singleton, "singleton(...)");
        return singleton;
    }
}
