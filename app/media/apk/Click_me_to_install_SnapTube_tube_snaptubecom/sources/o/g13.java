package o;

import java.util.Map;
/* loaded from: classes4.dex */
public interface g13 {
    public static final g13 a = new a();

    /* loaded from: classes4.dex */
    public static class a implements g13 {
        @Override // o.g13
        public Map a(Object obj) {
            return xj.b(obj);
        }

        @Override // o.g13
        public Map b(Object obj) {
            return xj.a(obj);
        }
    }

    Map a(Object obj);

    Map b(Object obj);
}
