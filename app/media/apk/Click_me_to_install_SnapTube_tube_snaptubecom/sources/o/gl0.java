package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
/* loaded from: classes5.dex */
public final class gl0 {
    public static final gl0 a = new gl0();
    public static final Charset b;
    public static final Charset c;
    public static final Charset d;
    public static final Charset e;
    public static final Charset f;
    public static final Charset g;
    public static volatile Charset h;
    public static volatile Charset i;

    static {
        Charset forName = Charset.forName("UTF-8");
        cr3.e(forName, "forName(...)");
        b = forName;
        Charset forName2 = Charset.forName(C.UTF16_NAME);
        cr3.e(forName2, "forName(...)");
        c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        cr3.e(forName3, "forName(...)");
        d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        cr3.e(forName4, "forName(...)");
        e = forName4;
        Charset forName5 = Charset.forName(C.ASCII_NAME);
        cr3.e(forName5, "forName(...)");
        f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        cr3.e(forName6, "forName(...)");
        g = forName6;
    }

    public final Charset a() {
        Charset charset = i;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32BE");
            cr3.e(forName, "forName(...)");
            i = forName;
            return forName;
        }
        return charset;
    }

    public final Charset b() {
        Charset charset = h;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32LE");
            cr3.e(forName, "forName(...)");
            h = forName;
            return forName;
        }
        return charset;
    }
}
