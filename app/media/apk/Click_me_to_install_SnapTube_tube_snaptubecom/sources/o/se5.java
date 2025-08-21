package o;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
/* loaded from: classes5.dex */
public abstract class se5 {
    public static final zc7 a(File file) {
        return te5.b(file);
    }

    public static final zc7 b() {
        return ue5.a();
    }

    public static final td0 c(zc7 zc7Var) {
        return ue5.b(zc7Var);
    }

    public static final ud0 d(bi7 bi7Var) {
        return ue5.c(bi7Var);
    }

    public static final boolean e(AssertionError assertionError) {
        return te5.c(assertionError);
    }

    public static final zc7 f(File file) {
        return te5.d(file);
    }

    public static final zc7 g(File file, boolean z) {
        return te5.e(file, z);
    }

    public static final zc7 h(OutputStream outputStream) {
        return te5.f(outputStream);
    }

    public static final zc7 i(Socket socket) {
        return te5.g(socket);
    }

    public static final bi7 k(File file) {
        return te5.i(file);
    }

    public static final bi7 l(InputStream inputStream) {
        return te5.j(inputStream);
    }

    public static final bi7 m(Socket socket) {
        return te5.k(socket);
    }
}
