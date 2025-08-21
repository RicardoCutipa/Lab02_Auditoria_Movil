package o;

import java.util.List;
/* loaded from: classes.dex */
public abstract class vm3 {
    public static final String a = gb4.f("InputMerger");

    public static vm3 a(String str) {
        try {
            return (vm3) Class.forName(str).newInstance();
        } catch (Exception e) {
            gb4 c = gb4.c();
            String str2 = a;
            c.b(str2, "Trouble instantiating + " + str, e);
            return null;
        }
    }

    public abstract androidx.work.b b(List list);
}
