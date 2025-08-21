package o;

import java.net.ProtocolException;
import okhttp3.Protocol;
/* loaded from: classes5.dex */
public final class no7 {
    public static final a d = new a(null);
    public final Protocol a;
    public final int b;
    public final String c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final no7 a(String str) {
            Protocol protocol;
            int i;
            String str2;
            cr3.f(str, "statusLine");
            if (wq7.M(str, "HTTP/1.", false, 2, null)) {
                i = 9;
                if (str.length() >= 9 && str.charAt(8) == ' ') {
                    int charAt = str.charAt(7) - '0';
                    if (charAt != 0) {
                        if (charAt == 1) {
                            protocol = Protocol.HTTP_1_1;
                        } else {
                            throw new ProtocolException(cr3.o("Unexpected status line: ", str));
                        }
                    } else {
                        protocol = Protocol.HTTP_1_0;
                    }
                } else {
                    throw new ProtocolException(cr3.o("Unexpected status line: ", str));
                }
            } else if (wq7.M(str, "ICY ", false, 2, null)) {
                protocol = Protocol.HTTP_1_0;
                i = 4;
            } else {
                throw new ProtocolException(cr3.o("Unexpected status line: ", str));
            }
            int i2 = i + 3;
            if (str.length() >= i2) {
                try {
                    String substring = str.substring(i, i2);
                    cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    int parseInt = Integer.parseInt(substring);
                    if (str.length() > i2) {
                        if (str.charAt(i2) == ' ') {
                            str2 = str.substring(i + 4);
                            cr3.e(str2, "this as java.lang.String).substring(startIndex)");
                        } else {
                            throw new ProtocolException(cr3.o("Unexpected status line: ", str));
                        }
                    } else {
                        str2 = "";
                    }
                    return new no7(protocol, parseInt, str2);
                } catch (NumberFormatException unused) {
                    throw new ProtocolException(cr3.o("Unexpected status line: ", str));
                }
            }
            throw new ProtocolException(cr3.o("Unexpected status line: ", str));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public no7(Protocol protocol, int i, String str) {
        cr3.f(protocol, "protocol");
        cr3.f(str, "message");
        this.a = protocol;
        this.b = i;
        this.c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a == Protocol.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
