package x2;

import e5.i;
import java.util.Map;
/* compiled from: ISampleStatistics.kt */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: ISampleStatistics.kt */
    /* loaded from: classes.dex */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static String a(c cVar, String str, w2.a aVar, String str2) {
            String str3;
            boolean z5;
            boolean z6;
            y4.f.f(str2, "date");
            String str4 = aVar.f4581a;
            boolean z7 = true;
            if (str4 == null) {
                Map<String, String[]> c6 = aVar.c();
                String str5 = "";
                if (c6 != null) {
                    StringBuilder sb = new StringBuilder("");
                    boolean z8 = false;
                    for (Map.Entry<String, String[]> entry : c6.entrySet()) {
                        sb.append(entry.getKey());
                        sb.append(":");
                        String[] value = entry.getValue();
                        if (value != null) {
                            int length = value.length;
                            int i6 = 0;
                            z6 = false;
                            while (i6 < length) {
                                sb.append(value[i6]);
                                sb.append("-");
                                i6++;
                                z6 = true;
                            }
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            y4.f.e(sb.deleteCharAt(i.B(sb)), "deleteCharAt(...)");
                        }
                        sb.append("#");
                        z8 = true;
                    }
                    if (z8) {
                        y4.f.e(sb.deleteCharAt(i.B(sb)), "deleteCharAt(...)");
                    }
                    str5 = sb;
                }
                if (str5.length() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str4 = aVar.a();
                } else {
                    str4 = aVar.a() + '#' + ((Object) str5);
                }
                aVar.f4581a = str4;
                if (str4 == null) {
                    y4.f.j("key");
                    throw null;
                }
            }
            int hashCode = str4.hashCode();
            if (str2.length() != 0) {
                z7 = false;
            }
            if (z7) {
                str3 = str + '#' + hashCode;
            } else {
                str3 = str + '#' + hashCode + '#' + str2;
            }
            StringBuilder c7 = c.b.c("ISampleStatistics: ");
            c7.append(cVar.name());
            c7.append(" generateKey: ");
            c7.append(str3);
            y4.f.f(c7.toString(), "msg");
            return str3;
        }
    }

    int a(w2.a aVar);

    void b(w2.a aVar);

    String name();
}
