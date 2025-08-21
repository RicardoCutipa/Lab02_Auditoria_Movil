package o;

import android.content.Context;
import android.provider.Settings;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class db8 implements ch3 {
    public static final a b = new a(null);
    public static final UUID c = new UUID(-1301668207276963122L, -6645017420763422227L);
    public final Context a;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public db8(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.ch3
    public void a(String str) {
        cr3.f(str, "udid");
    }

    @Override // o.ch3
    public String b() {
        String str;
        try {
            str = og4.a.c(Settings.Secure.getString(this.a.getContentResolver(), "android_id"));
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str == null || str.length() == 0) {
            try {
                return og4.a.c(UUID.randomUUID().toString());
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }
        return str;
    }
}
