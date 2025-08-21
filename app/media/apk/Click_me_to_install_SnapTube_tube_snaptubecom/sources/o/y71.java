package o;

import java.nio.charset.Charset;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class y71 {
    public static final y71 a = new y71();

    public static final String a(String str, String str2, Charset charset) {
        cr3.f(str, "username");
        cr3.f(str2, "password");
        cr3.f(charset, "charset");
        return cr3.o("Basic ", ByteString.Companion.c(str + ':' + str2, charset).base64());
    }
}
