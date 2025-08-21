package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public final class d74 {
    public static final d74 a = new d74();
    public static final Map b = new HashMap();

    public static final void a() {
        b.clear();
    }

    public static final boolean b(String str, String str2) {
        Set set;
        cr3.f(str2, Format.Fields.TAG);
        if (str == null || (set = (Set) b.get(str)) == null) {
            return false;
        }
        return set.contains(str2);
    }

    public static final void c(String str, String str2) {
        cr3.f(str, "source");
        cr3.f(str2, Format.Fields.TAG);
        Map map = b;
        Set set = (Set) map.get(str);
        if (set == null) {
            set = new HashSet(1);
            map.put(str, set);
        }
        set.add(str2);
    }
}
