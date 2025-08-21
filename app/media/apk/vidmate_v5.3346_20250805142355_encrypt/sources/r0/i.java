package r0;

import g5.v;
import java.net.ProtocolException;
import t0.b;
/* compiled from: Uploader.java */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4234a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final int f4235b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4236c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f4237d;

    public i(j jVar, o0.j jVar2, int i6) {
        this.f4236c = jVar;
        this.f4237d = jVar2;
        this.f4235b = i6;
    }

    public static i a(String str) {
        String str2;
        v vVar = v.f1744b;
        int i6 = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        vVar = v.f1745c;
                    } else {
                        throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
                    }
                }
            } else {
                throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
            }
        } else if (str.startsWith("ICY ")) {
            i6 = 4;
        } else {
            throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
        }
        int i7 = i6 + 3;
        if (str.length() >= i7) {
            try {
                int parseInt = Integer.parseInt(str.substring(i6, i7));
                if (str.length() > i7) {
                    if (str.charAt(i7) == ' ') {
                        str2 = str.substring(i6 + 4);
                    } else {
                        throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
                    }
                } else {
                    str2 = "";
                }
                return new i(vVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
            }
        }
        throw new ProtocolException(k3.e.e("Unexpected status line: ", str));
    }

    @Override // t0.b.a
    public final Object b() {
        int i6 = this.f4235b;
        ((j) this.f4236c).f4241d.a((o0.j) this.f4237d, i6 + 1);
        return null;
    }

    public final String toString() {
        String str;
        switch (this.f4234a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                if (((v) this.f4236c) == v.f1744b) {
                    str = "HTTP/1.0";
                } else {
                    str = "HTTP/1.1";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(this.f4235b);
                if (((String) this.f4237d) != null) {
                    sb.append(' ');
                    sb.append((String) this.f4237d);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i(v vVar, int i6, String str) {
        this.f4236c = vVar;
        this.f4235b = i6;
        this.f4237d = str;
    }
}
