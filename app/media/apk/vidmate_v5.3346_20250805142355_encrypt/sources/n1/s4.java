package n1;

import java.util.List;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class s4 {
    public static final String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < str.length(); i6++) {
            char charAt = str.charAt(i6);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    public static final void b(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                b(sb, i6, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                b(sb, i6, str, entry);
            }
        } else {
            sb.append('\n');
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                r2 r2Var = o2.f2978b;
                sb.append(u1.a.G(new r2(((String) obj).getBytes(l3.f2928a))));
                sb.append('\"');
            } else if (obj instanceof o2) {
                sb.append(": \"");
                sb.append(u1.a.G((o2) obj));
                sb.append('\"');
            } else if (obj instanceof i3) {
                sb.append(" {");
                c((i3) obj, sb, i6 + 2);
                sb.append("\n");
                while (i7 < i6) {
                    sb.append(' ');
                    i7++;
                }
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i9 = i6 + 2;
                b(sb, i9, "key", entry2.getKey());
                b(sb, i9, "value", entry2.getValue());
                sb.append("\n");
                while (i7 < i6) {
                    sb.append(' ');
                    i7++;
                }
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj.toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x024a, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e5, code lost:
        if (((java.lang.Boolean) r4).booleanValue() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f3, code lost:
        if (((java.lang.Integer) r4).intValue() == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0204, code lost:
        if (((java.lang.Float) r4).floatValue() == 0.0f) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0216, code lost:
        if (((java.lang.Double) r4).doubleValue() == 0.0d) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(n1.n4 r13, java.lang.StringBuilder r14, int r15) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.s4.c(n1.n4, java.lang.StringBuilder, int):void");
    }
}
