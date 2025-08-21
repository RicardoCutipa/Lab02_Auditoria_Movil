package o;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.io.TextStreamsKt;
/* loaded from: classes5.dex */
public class si2 extends ri2 {
    public static final String a(File file, Charset charset) {
        cr3.f(file, "<this>");
        cr3.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String f = TextStreamsKt.f(inputStreamReader);
            bu0.a(inputStreamReader, null);
            return f;
        } finally {
        }
    }

    public static /* synthetic */ String b(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = gl0.b;
        }
        return a(file, charset);
    }

    public static final void c(File file, byte[] bArr) {
        cr3.f(file, "<this>");
        cr3.f(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            dd8 dd8Var = dd8.a;
            bu0.a(fileOutputStream, null);
        } finally {
        }
    }

    public static void d(File file, String str, Charset charset) {
        cr3.f(file, "<this>");
        cr3.f(str, "text");
        cr3.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        cr3.e(bytes, "getBytes(...)");
        c(file, bytes);
    }
}
