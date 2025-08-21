package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.el0;
import o.pq7;
import o.vu0;
import o.vu2;
import o.wq7;
import o.wu0;
import o.yq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class StringsKt__IndentKt extends pq7 {
    public static final vu2 b(final String str) {
        if (str.length() == 0) {
            return new vu2() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$1
                @Override // o.vu2
                @NotNull
                public final String invoke(@NotNull String str2) {
                    cr3.f(str2, "line");
                    return str2;
                }
            };
        }
        return new vu2() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final String invoke(@NotNull String str2) {
                cr3.f(str2, "line");
                return str + str2;
            }
        };
    }

    public static final int c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i < length) {
                if (!el0.c(str.charAt(i))) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return str.length();
        }
        return i;
    }

    public static final String d(String str, String str2) {
        int i;
        String str3;
        cr3.f(str, "<this>");
        cr3.f(str2, "newIndent");
        List k0 = StringsKt__StringsKt.k0(str);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : k0) {
            if (!wq7.A((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (String str4 : arrayList) {
            arrayList2.add(Integer.valueOf(c(str4)));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.o0(arrayList2);
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int length = str.length() + (str2.length() * k0.size());
        vu2 b = b(str2);
        int l = vu0.l(k0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : k0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            String str5 = (String) obj2;
            if ((i2 == 0 || i2 == l) && wq7.A(str5)) {
                str5 = null;
            } else {
                String b1 = yq7.b1(str5, i);
                if (b1 != null && (str3 = (String) b.invoke(b1)) != null) {
                    str5 = str3;
                }
            }
            if (str5 != null) {
                arrayList3.add(str5);
            }
            i2 = i3;
        }
        String sb = ((StringBuilder) CollectionsKt___CollectionsKt.g0(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        cr3.e(sb, "toString(...)");
        return sb;
    }

    public static final String e(String str, String str2, String str3) {
        int i;
        String str4;
        cr3.f(str, "<this>");
        cr3.f(str2, "newIndent");
        cr3.f(str3, "marginPrefix");
        if (!wq7.A(str3)) {
            List k0 = StringsKt__StringsKt.k0(str);
            int length = str.length() + (str2.length() * k0.size());
            vu2 b = b(str2);
            int l = vu0.l(k0);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : k0) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vu0.s();
                }
                String str5 = (String) obj;
                String str6 = null;
                if ((i2 == 0 || i2 == l) && wq7.A(str5)) {
                    str5 = null;
                } else {
                    int length2 = str5.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            if (!el0.c(str5.charAt(i4))) {
                                i = i4;
                                break;
                            }
                            i4++;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    if (i != -1) {
                        int i5 = i;
                        if (wq7.L(str5, str3, i, false, 4, null)) {
                            cr3.d(str5, "null cannot be cast to non-null type java.lang.String");
                            str6 = str5.substring(i5 + str3.length());
                            cr3.e(str6, "substring(...)");
                        }
                    }
                    if (str6 != null && (str4 = (String) b.invoke(str6)) != null) {
                        str5 = str4;
                    }
                }
                if (str5 != null) {
                    arrayList.add(str5);
                }
                i2 = i3;
            }
            String sb = ((StringBuilder) CollectionsKt___CollectionsKt.g0(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
            cr3.e(sb, "toString(...)");
            return sb;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    public static String f(String str) {
        cr3.f(str, "<this>");
        return d(str, "");
    }

    public static final String g(String str, String str2) {
        cr3.f(str, "<this>");
        cr3.f(str2, "marginPrefix");
        return e(str, "", str2);
    }

    public static /* synthetic */ String h(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return g(str, str2);
    }
}
