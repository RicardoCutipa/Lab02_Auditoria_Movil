package o;

import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class b23 implements Iterable, ix3 {
    public static final b b = new b(null);
    public final String[] a;

    /* loaded from: classes5.dex */
    public static final class a {
        public final List a = new ArrayList(20);

        public final a a(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            b bVar = b23.b;
            bVar.d(str);
            bVar.e(str2, str);
            d(str, str2);
            return this;
        }

        public final a b(b23 b23Var) {
            cr3.f(b23Var, Format.Fields.HEADERS);
            int size = b23Var.size();
            for (int i = 0; i < size; i++) {
                d(b23Var.b(i), b23Var.g(i));
            }
            return this;
        }

        public final a c(String str) {
            cr3.f(str, "line");
            int b0 = StringsKt__StringsKt.b0(str, ':', 1, false, 4, null);
            if (b0 != -1) {
                String substring = str.substring(0, b0);
                cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = str.substring(b0 + 1);
                cr3.e(substring2, "this as java.lang.String).substring(startIndex)");
                d(substring, substring2);
            } else if (str.charAt(0) == ':') {
                String substring3 = str.substring(1);
                cr3.e(substring3, "this as java.lang.String).substring(startIndex)");
                d("", substring3);
            } else {
                d("", str);
            }
            return this;
        }

        public final a d(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            h().add(str);
            h().add(StringsKt__StringsKt.a1(str2).toString());
            return this;
        }

        public final a e(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            b23.b.d(str);
            d(str, str2);
            return this;
        }

        public final b23 f() {
            Object[] array = this.a.toArray(new String[0]);
            if (array != null) {
                return new b23((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public final String g(String str) {
            cr3.f(str, "name");
            int size = this.a.size() - 2;
            int c = x56.c(size, 0, -2);
            if (c > size) {
                return null;
            }
            while (true) {
                int i = size - 2;
                if (wq7.x(str, (String) this.a.get(size), true)) {
                    return (String) this.a.get(size + 1);
                }
                if (size != c) {
                    size = i;
                } else {
                    return null;
                }
            }
        }

        public final List h() {
            return this.a;
        }

        public final a i(String str) {
            cr3.f(str, "name");
            int i = 0;
            while (i < h().size()) {
                if (wq7.x(str, (String) h().get(i), true)) {
                    h().remove(i);
                    h().remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public final a j(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            b bVar = b23.b;
            bVar.d(str);
            bVar.e(str2, str);
            i(str);
            d(str, str2);
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final void d(String str) {
            if (str.length() > 0) {
                int length = str.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    char charAt = str.charAt(i);
                    if ('!' <= charAt && charAt < 127) {
                        i = i2;
                    } else {
                        throw new IllegalArgumentException(si8.t("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        public final void e(String str, String str2) {
            String o2;
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                    String t = si8.t("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2);
                    if (si8.H(str2)) {
                        o2 = "";
                    } else {
                        o2 = cr3.o(": ", str);
                    }
                    throw new IllegalArgumentException(cr3.o(t, o2).toString());
                }
                i = i2;
            }
        }

        public final String f(String[] strArr, String str) {
            int length = strArr.length - 2;
            int c = x56.c(length, 0, -2);
            if (c > length) {
                return null;
            }
            while (true) {
                int i = length - 2;
                if (wq7.x(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length != c) {
                    length = i;
                } else {
                    return null;
                }
            }
        }

        public final b23 g(Map map) {
            cr3.f(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String obj = StringsKt__StringsKt.a1((String) entry.getKey()).toString();
                String obj2 = StringsKt__StringsKt.a1((String) entry.getValue()).toString();
                d(obj);
                e(obj2, obj);
                strArr[i] = obj;
                strArr[i + 1] = obj2;
                i += 2;
            }
            return new b23(strArr, null);
        }

        public final b23 h(String... strArr) {
            cr3.f(strArr, "namesAndValues");
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                int length = strArr2.length;
                int i = 0;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    String str = strArr2[i2];
                    if (str != null) {
                        strArr2[i2] = StringsKt__StringsKt.a1(str).toString();
                        i2 = i3;
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                }
                int c = x56.c(0, strArr2.length - 1, 2);
                if (c >= 0) {
                    while (true) {
                        int i4 = i + 2;
                        String str2 = strArr2[i];
                        String str3 = strArr2[i + 1];
                        d(str2);
                        e(str3, str2);
                        if (i == c) {
                            break;
                        }
                        i = i4;
                    }
                }
                return new b23(strArr2, null);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ b23(String[] strArr, nf1 nf1Var) {
        this(strArr);
    }

    public static final b23 e(String... strArr) {
        return b.h(strArr);
    }

    public final String a(String str) {
        cr3.f(str, "name");
        return b.f(this.a, str);
    }

    public final String b(int i) {
        return this.a[i * 2];
    }

    public final a d() {
        a aVar = new a();
        av0.y(aVar.h(), this.a);
        return aVar;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof b23) && Arrays.equals(this.a, ((b23) obj).a)) {
            return true;
        }
        return false;
    }

    public final Map f() {
        TreeMap treeMap = new TreeMap(wq7.z(zp7.a));
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String b2 = b(i);
            Locale locale = Locale.US;
            cr3.e(locale, "US");
            String lowerCase = b2.toLowerCase(locale);
            cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(g(i));
            i = i2;
        }
        return treeMap;
    }

    public final String g(int i) {
        return this.a[(i * 2) + 1];
    }

    public final List h(String str) {
        cr3.f(str, "name");
        int size = size();
        ArrayList arrayList = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (wq7.x(str, b(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(g(i));
            }
            i = i2;
        }
        if (arrayList != null) {
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            cr3.e(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
            return unmodifiableList;
        }
        return vu0.j();
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = ca8.a(b(i), g(i));
        }
        return jt.a(pairArr);
    }

    public final int size() {
        return this.a.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String b2 = b(i);
            String g = g(i);
            sb.append(b2);
            sb.append(": ");
            if (si8.H(b2)) {
                g = "██";
            }
            sb.append(g);
            sb.append("\n");
            i = i2;
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public b23(String[] strArr) {
        this.a = strArr;
    }
}
