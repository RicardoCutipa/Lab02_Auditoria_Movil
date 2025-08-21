package o;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
/* loaded from: classes2.dex */
public final class ug4 {
    public static final ug4 a = new ug4();

    public final SharedPreferences a(Context context, int i) {
        cr3.f(context, "context");
        SharedPreferences d = tg4.b().d(context, b(context), i);
        cr3.e(d, "getInstance().getSharedP…encesName(context), mode)");
        return d;
    }

    public final String b(Context context) {
        return cr3.o(context.getPackageName(), "_preferences");
    }

    public final SharedPreferences c(Context context, String str, int i) {
        cr3.f(context, "context");
        cr3.f(str, "name");
        SharedPreferences d = tg4.b().d(context, str, i);
        cr3.e(d, "getInstance().getSharedP…nces(context, name, mode)");
        return d;
    }

    public final void d(Context context, Map map) {
        cr3.f(context, "context");
        cr3.f(map, "preferenceNameMode");
        for (Map.Entry entry : map.entrySet()) {
            tg4.b().c(context, (String) entry.getKey(), ((Number) entry.getValue()).intValue());
        }
    }
}
