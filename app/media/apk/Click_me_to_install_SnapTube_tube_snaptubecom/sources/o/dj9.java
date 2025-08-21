package o;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public final class dj9 {
    public static Map c;
    public static Pattern d = Pattern.compile("^YT([A-Za-z0-9\\-_]{2})-([A-Za-z0-9\\-_]+)$");
    public ej9 a;
    public Context b;

    /* loaded from: classes4.dex */
    public class a implements ej9 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.ej9
        public NetworkInfo a() {
            return xv7.d(this.a);
        }

        @Override // o.ej9
        public WifiInfo b() {
            return xv7.f(this.a);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        hashMap.put("\"GIN-3g\"", 10);
        c.put("GIN-3g", 10);
        c.put("\"GIN-2g\"", 2);
        c.put("GIN-2g", 2);
        c.put("\"GIN-2g-poor\"", 2);
        c.put("GIN-2g-poor", 2);
    }

    public dj9(Context context) {
        this.b = context;
        this.a = new a(context);
    }

    public static int b(int i) {
        switch (i) {
            case 1:
            case 2:
                return 4;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                return 5;
            case 13:
                return 6;
            default:
                return 7;
        }
    }

    public final boolean a(NetworkInfo networkInfo) {
        WifiInfo b;
        if (networkInfo.getType() == 1 && (b = this.a.b()) != null) {
            return c.containsKey(b.getSSID());
        }
        return false;
    }

    public final int c() {
        NetworkInfo a2 = this.a.a();
        if (a2 == null) {
            return 0;
        }
        WifiInfo b = this.a.b();
        if (b != null && c.containsKey(b.getSSID())) {
            return ((Integer) c.get(b.getSSID())).intValue();
        }
        return a2.getSubtype();
    }

    public final int d() {
        NetworkInfo a2 = this.a.a();
        if (a2 != null && a2.isConnected()) {
            int type = a2.getType();
            if (type != 0) {
                if (type != 1) {
                    if (type != 6) {
                        return 1;
                    }
                    return 6;
                } else if (a(a2)) {
                    return b(c());
                } else {
                    return 3;
                }
            }
            return b(a2.getSubtype());
        }
        return 2;
    }
}
