package g5;
/* compiled from: TlsVersion.java */
/* loaded from: classes.dex */
public enum f0 {
    f1612b("TLSv1.3"),
    f1613c("TLSv1.2"),
    f1614d("TLSv1.1"),
    e("TLSv1"),
    f1615f("SSLv3");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f1617a;

    f0(String str) {
        this.f1617a = str;
    }

    public static f0 f(String str) {
        str.getClass();
        str.hashCode();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -503070503:
                if (str.equals("TLSv1.1")) {
                    c6 = 0;
                    break;
                }
                break;
            case -503070502:
                if (str.equals("TLSv1.2")) {
                    c6 = 1;
                    break;
                }
                break;
            case -503070501:
                if (str.equals("TLSv1.3")) {
                    c6 = 2;
                    break;
                }
                break;
            case 79201641:
                if (str.equals("SSLv3")) {
                    c6 = 3;
                    break;
                }
                break;
            case 79923350:
                if (str.equals("TLSv1")) {
                    c6 = 4;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                return f1614d;
            case 1:
                return f1613c;
            case 2:
                return f1612b;
            case 3:
                return f1615f;
            case 4:
                return e;
            default:
                throw new IllegalArgumentException(k3.e.e("Unexpected TLS version: ", str));
        }
    }
}
