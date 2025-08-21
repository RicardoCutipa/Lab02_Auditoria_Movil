package o;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public final class cb8 {
    public static final cb8 a = new cb8();
    public static String b = "";
    public static boolean c = true;

    public static /* synthetic */ String d(cb8 cb8Var, Context context, cc3 cc3Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            cc3Var = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return cb8Var.c(context, cc3Var, z);
    }

    public final String a(Context context, cc3 cc3Var) {
        List<ch3> b2 = b(context);
        String str = null;
        for (ch3 ch3Var : b2) {
            try {
                str = ch3Var.b();
            } catch (Exception e) {
                e.printStackTrace();
                if (cc3Var != null) {
                    cc3Var.a(e);
                }
            }
            if (str != null && (!wq7.A(str))) {
                break;
            }
        }
        if (str != null && str.length() != 0) {
            for (ch3 ch3Var2 : b2) {
                try {
                    ch3Var2.a(str);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (cc3Var != null) {
                        cc3Var.a(e2);
                    }
                }
            }
            return str;
        }
        throw new IllegalStateException("UDID fetch failed");
    }

    public final List b(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j87(context));
        arrayList.add(new y92(context));
        if (c) {
            arrayList.add(new k41(context, 0L, 2, null));
        }
        arrayList.add(new db8(context));
        return arrayList;
    }

    public final String c(Context context, cc3 cc3Var, boolean z) {
        cr3.f(context, "context");
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        c = z;
        Context applicationContext = context.getApplicationContext();
        cr3.e(applicationContext, "context.applicationContext");
        String a2 = a(applicationContext, cc3Var);
        b = a2;
        return a2;
    }
}
