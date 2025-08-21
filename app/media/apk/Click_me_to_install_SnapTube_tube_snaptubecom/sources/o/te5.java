package o;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class te5 {
    public static final Logger a = Logger.getLogger("okio.Okio");

    public static final zc7 b(File file) {
        cr3.f(file, "<this>");
        return se5.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        boolean R;
        cr3.f(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        if (message == null) {
            R = false;
        } else {
            R = StringsKt__StringsKt.R(message, "getsockname failed", false, 2, null);
        }
        if (!R) {
            return false;
        }
        return true;
    }

    public static final zc7 d(File file) {
        zc7 h;
        cr3.f(file, "<this>");
        h = h(file, false, 1, null);
        return h;
    }

    public static final zc7 e(File file, boolean z) {
        cr3.f(file, "<this>");
        return se5.h(new FileOutputStream(file, z));
    }

    public static final zc7 f(OutputStream outputStream) {
        cr3.f(outputStream, "<this>");
        return new ak5(outputStream, new l38());
    }

    public static final zc7 g(Socket socket) {
        cr3.f(socket, "<this>");
        rh7 rh7Var = new rh7(socket);
        OutputStream outputStream = socket.getOutputStream();
        cr3.e(outputStream, "getOutputStream()");
        return rh7Var.x(new ak5(outputStream, rh7Var));
    }

    public static /* synthetic */ zc7 h(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return se5.g(file, z);
    }

    public static final bi7 i(File file) {
        cr3.f(file, "<this>");
        return new zm3(new FileInputStream(file), l38.e);
    }

    public static final bi7 j(InputStream inputStream) {
        cr3.f(inputStream, "<this>");
        return new zm3(inputStream, new l38());
    }

    public static final bi7 k(Socket socket) {
        cr3.f(socket, "<this>");
        rh7 rh7Var = new rh7(socket);
        InputStream inputStream = socket.getInputStream();
        cr3.e(inputStream, "getInputStream()");
        return rh7Var.y(new zm3(inputStream, rh7Var));
    }
}
