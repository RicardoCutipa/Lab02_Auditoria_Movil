package o;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class q01 {
    public static a a = new a("https://youtubei.googleapis.com", 3, "AIzaSyCjc_pVEDi4qsv5MtC2dMXzpIaDoRFLsxw", (byte[]) hi9.c.get(0));
    public static a b;
    public static final a c;
    public static final List d;
    public static volatile String e;

    /* loaded from: classes4.dex */
    public static class a {
        public final String a;
        public final String b;
        public final byte[] c;
        public final int d;

        public a(String str, int i, String str2, byte[] bArr) {
            this.a = str;
            this.d = i;
            this.b = str2;
            this.c = bArr;
        }
    }

    static {
        a aVar = new a("https://youtubei.googleapis.com", 3, "AIzaSyA8eiZmM1FaDVjRy-df2KTyQ_vz_yYM39w", (byte[]) ug9.a.get(0));
        b = aVar;
        c = aVar;
        ArrayList arrayList = new ArrayList();
        d = arrayList;
        arrayList.add("20.12.36");
        arrayList.add("20.11.43");
        arrayList.add("20.10.40");
        arrayList.add("20.09.41");
        arrayList.add("20.08.38");
        arrayList.add("20.07.42");
        arrayList.add("19.50.42");
        arrayList.add("19.49.40");
        arrayList.add("19.47.53");
        arrayList.add("19.46.42");
        arrayList.add("19.45.38");
        arrayList.add("19.44.39");
        e = null;
    }

    public static void a() {
        synchronized (q01.class) {
            e = null;
        }
    }

    public static String b(Context context) {
        if (e == null) {
            synchronized (q01.class) {
                try {
                    if (e == null) {
                        e = ck.b(context);
                        if (e == null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            List list = d;
                            e = (String) list.get((int) (currentTimeMillis % list.size()));
                            ck.j(context, e);
                        }
                    }
                } finally {
                }
            }
        }
        return e;
    }
}
