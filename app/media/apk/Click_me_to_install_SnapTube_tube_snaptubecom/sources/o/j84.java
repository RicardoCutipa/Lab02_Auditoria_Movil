package o;

import java.util.LinkedHashSet;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class j84 {
    public static androidx.core.os.a a(androidx.core.os.a aVar, androidx.core.os.a aVar2) {
        Locale d;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < aVar.g() + aVar2.g(); i++) {
            if (i < aVar.g()) {
                d = aVar.d(i);
            } else {
                d = aVar2.d(i - aVar.g());
            }
            if (d != null) {
                linkedHashSet.add(d);
            }
        }
        return androidx.core.os.a.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    public static androidx.core.os.a b(androidx.core.os.a aVar, androidx.core.os.a aVar2) {
        if (aVar != null && !aVar.f()) {
            return a(aVar, aVar2);
        }
        return androidx.core.os.a.e();
    }
}
