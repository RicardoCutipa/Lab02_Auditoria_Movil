package c;

import c3.a;
import com.tencent.shadow.core.common.StatItem;
import java.util.Map;
import z3.d;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements d, z3.c {
    public /* synthetic */ b(int i6) {
    }

    public static int a(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            default:
                return 0;
        }
    }

    public static String b(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder c(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static void d(a.C0010a c0010a, String str, String str2, String str3, String str4) {
        c0010a.add(str);
        c0010a.add(str2);
        c0010a.add(str3);
        c0010a.add(str4);
    }

    public static /* synthetic */ String e(int i6) {
        if (i6 == 1) {
            return "UNKNOWN_MATCH_TYPE";
        }
        if (i6 == 2) {
            return "REGEXP";
        }
        if (i6 == 3) {
            return "BEGINS_WITH";
        }
        if (i6 == 4) {
            return "ENDS_WITH";
        }
        if (i6 == 5) {
            return "PARTIAL";
        }
        if (i6 == 6) {
            return "EXACT";
        }
        if (i6 == 7) {
            return "IN_LIST";
        }
        throw null;
    }

    public static /* synthetic */ String f(int i6) {
        return i6 == 1 ? "OK" : i6 == 2 ? "BAD_CONFIG" : i6 == 3 ? "AUTH_ERROR" : "null";
    }

    public static /* synthetic */ String g(int i6) {
        return i6 == 1 ? "EXPONENTIAL" : i6 == 2 ? "LINEAR" : "null";
    }

    @Override // z3.c
    public void accept(Object obj) {
        ((Throwable) obj).printStackTrace();
    }

    @Override // z3.d
    public Object apply(Object obj) {
        return StatItem.a((Map.Entry) obj);
    }
}
