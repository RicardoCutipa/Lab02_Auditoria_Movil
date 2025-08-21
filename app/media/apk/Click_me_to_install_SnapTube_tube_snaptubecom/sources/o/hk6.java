package o;

import com.snaptube.dataadapter.plugin.YouTubePlugin;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import o.fp4;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class hk6 implements Closeable {
    @NotNull
    public static final b Companion = new b(null);
    @Nullable
    private Reader reader;

    /* loaded from: classes5.dex */
    public static final class a extends Reader {
        public final ud0 a;
        public final Charset b;
        public boolean c;
        public Reader d;

        public a(ud0 ud0Var, Charset charset) {
            cr3.f(ud0Var, "source");
            cr3.f(charset, "charset");
            this.a = ud0Var;
            this.b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            dd8 dd8Var;
            this.c = true;
            Reader reader = this.d;
            if (reader == null) {
                dd8Var = null;
            } else {
                reader.close();
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                this.a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            cr3.f(cArr, "cbuf");
            if (!this.c) {
                Reader reader = this.d;
                if (reader == null) {
                    reader = new InputStreamReader(this.a.inputStream(), si8.J(this.a, this.b));
                    this.d = reader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {

        /* loaded from: classes5.dex */
        public static final class a extends hk6 {
            public final /* synthetic */ fp4 a;
            public final /* synthetic */ long b;
            public final /* synthetic */ ud0 c;

            public a(fp4 fp4Var, long j, ud0 ud0Var) {
                this.a = fp4Var;
                this.b = j;
                this.c = ud0Var;
            }

            @Override // o.hk6
            public long contentLength() {
                return this.b;
            }

            @Override // o.hk6
            public fp4 contentType() {
                return this.a;
            }

            @Override // o.hk6
            public ud0 source() {
                return this.c;
            }
        }

        public b() {
        }

        public static /* synthetic */ hk6 i(b bVar, byte[] bArr, fp4 fp4Var, int i, Object obj) {
            if ((i & 1) != 0) {
                fp4Var = null;
            }
            return bVar.h(bArr, fp4Var);
        }

        public final hk6 a(String str, fp4 fp4Var) {
            cr3.f(str, "<this>");
            Charset charset = gl0.b;
            if (fp4Var != null) {
                Charset e = fp4.e(fp4Var, null, 1, null);
                if (e == null) {
                    fp4.a aVar = fp4.e;
                    fp4Var = aVar.b(fp4Var + "; charset=utf-8");
                } else {
                    charset = e;
                }
            }
            qd0 writeString = new qd0().writeString(str, charset);
            return b(writeString, fp4Var, writeString.x());
        }

        public final hk6 b(ud0 ud0Var, fp4 fp4Var, long j) {
            cr3.f(ud0Var, "<this>");
            return new a(fp4Var, j, ud0Var);
        }

        public final hk6 c(fp4 fp4Var, long j, ud0 ud0Var) {
            cr3.f(ud0Var, "content");
            return b(ud0Var, fp4Var, j);
        }

        public final hk6 d(fp4 fp4Var, String str) {
            cr3.f(str, "content");
            return a(str, fp4Var);
        }

        public final hk6 e(fp4 fp4Var, ByteString byteString) {
            cr3.f(byteString, "content");
            return g(byteString, fp4Var);
        }

        public final hk6 f(fp4 fp4Var, byte[] bArr) {
            cr3.f(bArr, "content");
            return h(bArr, fp4Var);
        }

        public final hk6 g(ByteString byteString, fp4 fp4Var) {
            cr3.f(byteString, "<this>");
            return b(new qd0().p0(byteString), fp4Var, byteString.size());
        }

        public final hk6 h(byte[] bArr, fp4 fp4Var) {
            cr3.f(bArr, "<this>");
            return b(new qd0().write(bArr), fp4Var, bArr.length);
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final hk6 create(@NotNull String str, @Nullable fp4 fp4Var) {
        return Companion.a(str, fp4Var);
    }

    public final Charset a() {
        Charset d;
        fp4 contentType = contentType();
        if (contentType == null) {
            d = null;
        } else {
            d = contentType.d(gl0.b);
        }
        if (d == null) {
            return gl0.b;
        }
        return d;
    }

    @NotNull
    public final InputStream byteStream() {
        return source().inputStream();
    }

    @NotNull
    public final ByteString byteString() throws IOException {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            ud0 source = source();
            try {
                ByteString readByteString = source.readByteString();
                bu0.a(source, null);
                int size = readByteString.size();
                if (contentLength != -1 && contentLength != size) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + size + ") disagree");
                }
                return readByteString;
            } finally {
            }
        } else {
            throw new IOException(cr3.o("Cannot buffer entire body for content length: ", Long.valueOf(contentLength)));
        }
    }

    @NotNull
    public final byte[] bytes() throws IOException {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            ud0 source = source();
            try {
                byte[] readByteArray = source.readByteArray();
                bu0.a(source, null);
                int length = readByteArray.length;
                if (contentLength != -1 && contentLength != length) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + length + ") disagree");
                }
                return readByteArray;
            } finally {
            }
        } else {
            throw new IOException(cr3.o("Cannot buffer entire body for content length: ", Long.valueOf(contentLength)));
        }
    }

    @NotNull
    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader == null) {
            a aVar = new a(source(), a());
            this.reader = aVar;
            return aVar;
        }
        return reader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        si8.m(source());
    }

    public abstract long contentLength();

    public abstract fp4 contentType();

    public abstract ud0 source();

    @NotNull
    public final String string() throws IOException {
        ud0 source = source();
        try {
            String readString = source.readString(si8.J(source, a()));
            bu0.a(source, null);
            return readString;
        } finally {
        }
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final hk6 create(@NotNull ud0 ud0Var, @Nullable fp4 fp4Var, long j) {
        return Companion.b(ud0Var, fp4Var, j);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
    @JvmStatic
    @NotNull
    public static final hk6 create(@Nullable fp4 fp4Var, long j, @NotNull ud0 ud0Var) {
        return Companion.c(fp4Var, j, ud0Var);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @NotNull
    public static final hk6 create(@Nullable fp4 fp4Var, @NotNull String str) {
        return Companion.d(fp4Var, str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @NotNull
    public static final hk6 create(@Nullable fp4 fp4Var, @NotNull ByteString byteString) {
        return Companion.e(fp4Var, byteString);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @NotNull
    public static final hk6 create(@Nullable fp4 fp4Var, @NotNull byte[] bArr) {
        return Companion.f(fp4Var, bArr);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final hk6 create(@NotNull ByteString byteString, @Nullable fp4 fp4Var) {
        return Companion.g(byteString, fp4Var);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final hk6 create(@NotNull byte[] bArr, @Nullable fp4 fp4Var) {
        return Companion.h(bArr, fp4Var);
    }
}
