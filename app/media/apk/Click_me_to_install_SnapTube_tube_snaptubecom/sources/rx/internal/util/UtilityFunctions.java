package rx.internal.util;

import o.pu2;
/* loaded from: classes5.dex */
public abstract class UtilityFunctions {

    /* loaded from: classes5.dex */
    public enum AlwaysTrue implements pu2 {
        INSTANCE;

        @Override // o.pu2
        public Boolean call(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* loaded from: classes5.dex */
    public enum Identity implements pu2 {
        INSTANCE;

        @Override // o.pu2
        public Object call(Object obj) {
            return obj;
        }
    }

    public static pu2 a() {
        return AlwaysTrue.INSTANCE;
    }

    public static pu2 b() {
        return Identity.INSTANCE;
    }
}
