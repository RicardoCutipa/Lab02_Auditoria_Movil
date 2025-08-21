package q5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
/* compiled from: Okio.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f4160a = Logger.getLogger(p.class.getName());

    public static a a(Socket socket) {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                o oVar = new o(socket);
                OutputStream outputStream = socket.getOutputStream();
                if (outputStream != null) {
                    return new a(oVar, new m(outputStream, oVar));
                }
                throw new IllegalArgumentException("out == null");
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static b b(Socket socket) {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                o oVar = new o(socket);
                InputStream inputStream = socket.getInputStream();
                if (inputStream != null) {
                    return new b(oVar, new n(inputStream, oVar));
                }
                throw new IllegalArgumentException("in == null");
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }
}
