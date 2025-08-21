package g5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import javax.annotation.Nullable;
/* compiled from: Headers.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f1659a;

    /* compiled from: Headers.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f1660a = new ArrayList(20);

        public final void a(String str, String str2) {
            this.f1660a.add(str);
            this.f1660a.add(str2.trim());
        }

        public final void b(String str) {
            int i6 = 0;
            while (i6 < this.f1660a.size()) {
                if (str.equalsIgnoreCase((String) this.f1660a.get(i6))) {
                    this.f1660a.remove(i6);
                    this.f1660a.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            }
        }

        public final void c(String str, String str2) {
            p.a(str);
            p.b(str2, str);
            b(str);
            a(str, str2);
        }
    }

    public p(a aVar) {
        ArrayList arrayList = aVar.f1660a;
        this.f1659a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static void a(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                int length = str.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char charAt = str.charAt(i6);
                    if (charAt <= ' ' || charAt >= 127) {
                        throw new IllegalArgumentException(h5.c.k("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str));
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty");
        }
        throw new NullPointerException("name == null");
    }

    public static void b(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(h5.c.k("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i6), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException(c.b.b("value for name ", str2, " == null"));
    }

    @Nullable
    public final String c(String str) {
        String[] strArr = this.f1659a;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    public final String d(int i6) {
        return this.f1659a[i6 * 2];
    }

    public final a e() {
        a aVar = new a();
        Collections.addAll(aVar.f1660a, this.f1659a);
        return aVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof p) && Arrays.equals(((p) obj).f1659a, this.f1659a)) {
            return true;
        }
        return false;
    }

    public final String f(int i6) {
        return this.f1659a[(i6 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1659a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.f1659a.length / 2;
        for (int i6 = 0; i6 < length; i6++) {
            sb.append(d(i6));
            sb.append(": ");
            sb.append(f(i6));
            sb.append("\n");
        }
        return sb.toString();
    }

    public p(String[] strArr) {
        this.f1659a = strArr;
    }
}
