package o;

import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class zy3 {
    public static boolean a;
    public static final zy3 b = new zy3();

    public final void a(String str) {
        cr3.g(str, "msg");
        if (!a) {
            return;
        }
        System.out.println((Object) str);
        int i = 0;
        for (String str2 : StringsKt__StringsKt.C0(str, new String[]{"\n"}, false, 0, 6, null)) {
            if (str2.length() > i) {
                i = str2.length();
            }
        }
        while (true) {
            int i2 = i - 1;
            if (i > 0) {
                System.out.print((Object) "#");
                i = i2;
            } else {
                System.out.println();
                return;
            }
        }
    }
}
