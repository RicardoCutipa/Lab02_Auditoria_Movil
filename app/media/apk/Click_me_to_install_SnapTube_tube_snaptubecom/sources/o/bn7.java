package o;

import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class bn7 {
    public static final Set c = new HashSet();
    public final String a;
    public final String b;

    /* loaded from: classes.dex */
    public static class a extends bn7 {
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends bn7 {
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    public bn7(String str, String str2) {
        this.a = str;
        this.b = str2;
        c.add(this);
    }
}
