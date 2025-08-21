package o;

import com.snaptube.dataadapter.plugin.YouTubePlugin;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import o.fp4;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class fi6 {
    @NotNull
    public static final a Companion = new a(null);

    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: o.fi6$a$a */
        /* loaded from: classes5.dex */
        public static final class C0520a extends fi6 {
            public final /* synthetic */ fp4 a;
            public final /* synthetic */ File b;

            public C0520a(fp4 fp4Var, File file) {
                this.a = fp4Var;
                this.b = file;
            }

            @Override // o.fi6
            public long contentLength() {
                return this.b.length();
            }

            @Override // o.fi6
            public fp4 contentType() {
                return this.a;
            }

            @Override // o.fi6
            public void writeTo(td0 td0Var) {
                cr3.f(td0Var, "sink");
                bi7 k = se5.k(this.b);
                try {
                    td0Var.O(k);
                    bu0.a(k, null);
                } finally {
                }
            }
        }

        /* loaded from: classes5.dex */
        public static final class b extends fi6 {
            public final /* synthetic */ fp4 a;
            public final /* synthetic */ ByteString b;

            public b(fp4 fp4Var, ByteString byteString) {
                this.a = fp4Var;
                this.b = byteString;
            }

            @Override // o.fi6
            public long contentLength() {
                return this.b.size();
            }

            @Override // o.fi6
            public fp4 contentType() {
                return this.a;
            }

            @Override // o.fi6
            public void writeTo(td0 td0Var) {
                cr3.f(td0Var, "sink");
                td0Var.p0(this.b);
            }
        }

        /* loaded from: classes5.dex */
        public static final class c extends fi6 {
            public final /* synthetic */ fp4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ byte[] c;
            public final /* synthetic */ int d;

            public c(fp4 fp4Var, int i, byte[] bArr, int i2) {
                this.a = fp4Var;
                this.b = i;
                this.c = bArr;
                this.d = i2;
            }

            @Override // o.fi6
            public long contentLength() {
                return this.b;
            }

            @Override // o.fi6
            public fp4 contentType() {
                return this.a;
            }

            @Override // o.fi6
            public void writeTo(td0 td0Var) {
                cr3.f(td0Var, "sink");
                td0Var.write(this.c, this.d, this.b);
            }
        }

        public a() {
        }

        public static /* synthetic */ fi6 n(a aVar, String str, fp4 fp4Var, int i, Object obj) {
            if ((i & 1) != 0) {
                fp4Var = null;
            }
            return aVar.b(str, fp4Var);
        }

        public static /* synthetic */ fi6 o(a aVar, fp4 fp4Var, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return aVar.h(fp4Var, bArr, i, i2);
        }

        public static /* synthetic */ fi6 p(a aVar, byte[] bArr, fp4 fp4Var, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                fp4Var = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return aVar.m(bArr, fp4Var, i, i2);
        }

        public final fi6 a(File file, fp4 fp4Var) {
            cr3.f(file, "<this>");
            return new C0520a(fp4Var, file);
        }

        public final fi6 b(String str, fp4 fp4Var) {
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
            byte[] bytes = str.getBytes(charset);
            cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
            return m(bytes, fp4Var, 0, bytes.length);
        }

        public final fi6 c(fp4 fp4Var, File file) {
            cr3.f(file, "file");
            return a(file, fp4Var);
        }

        public final fi6 d(fp4 fp4Var, String str) {
            cr3.f(str, "content");
            return b(str, fp4Var);
        }

        public final fi6 e(fp4 fp4Var, ByteString byteString) {
            cr3.f(byteString, "content");
            return i(byteString, fp4Var);
        }

        public final fi6 f(fp4 fp4Var, byte[] bArr) {
            cr3.f(bArr, "content");
            return o(this, fp4Var, bArr, 0, 0, 12, null);
        }

        public final fi6 g(fp4 fp4Var, byte[] bArr, int i) {
            cr3.f(bArr, "content");
            return o(this, fp4Var, bArr, i, 0, 8, null);
        }

        public final fi6 h(fp4 fp4Var, byte[] bArr, int i, int i2) {
            cr3.f(bArr, "content");
            return m(bArr, fp4Var, i, i2);
        }

        public final fi6 i(ByteString byteString, fp4 fp4Var) {
            cr3.f(byteString, "<this>");
            return new b(fp4Var, byteString);
        }

        public final fi6 j(byte[] bArr) {
            cr3.f(bArr, "<this>");
            return p(this, bArr, null, 0, 0, 7, null);
        }

        public final fi6 k(byte[] bArr, fp4 fp4Var) {
            cr3.f(bArr, "<this>");
            return p(this, bArr, fp4Var, 0, 0, 6, null);
        }

        public final fi6 l(byte[] bArr, fp4 fp4Var, int i) {
            cr3.f(bArr, "<this>");
            return p(this, bArr, fp4Var, i, 0, 4, null);
        }

        public final fi6 m(byte[] bArr, fp4 fp4Var, int i, int i2) {
            cr3.f(bArr, "<this>");
            si8.l(bArr.length, i, i2);
            return new c(fp4Var, i2, bArr, i);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final fi6 create(@NotNull File file, @Nullable fp4 fp4Var) {
        return Companion.a(file, fp4Var);
    }

    public long contentLength() {
        return -1L;
    }

    public abstract fp4 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(td0 td0Var);

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final fi6 create(@NotNull String str, @Nullable fp4 fp4Var) {
        return Companion.b(str, fp4Var);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
    @JvmStatic
    @NotNull
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull File file) {
        return Companion.c(fp4Var, file);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull String str) {
        return Companion.d(fp4Var, str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @NotNull
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull ByteString byteString) {
        return Companion.e(fp4Var, byteString);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull byte[] bArr) {
        return Companion.f(fp4Var, bArr);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull byte[] bArr, int i) {
        return Companion.g(fp4Var, bArr, i);
    }

    @JvmStatic
    @NotNull
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final fi6 create(@Nullable fp4 fp4Var, @NotNull byte[] bArr, int i, int i2) {
        return Companion.h(fp4Var, bArr, i, i2);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    public static final fi6 create(@NotNull ByteString byteString, @Nullable fp4 fp4Var) {
        return Companion.i(byteString, fp4Var);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    @JvmOverloads
    public static final fi6 create(@NotNull byte[] bArr) {
        return Companion.j(bArr);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    @JvmOverloads
    public static final fi6 create(@NotNull byte[] bArr, @Nullable fp4 fp4Var) {
        return Companion.k(bArr, fp4Var);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    @JvmOverloads
    public static final fi6 create(@NotNull byte[] bArr, @Nullable fp4 fp4Var, int i) {
        return Companion.l(bArr, fp4Var, i);
    }

    @JvmStatic
    @JvmName(name = YouTubePlugin.METHOD_CRATE)
    @NotNull
    @JvmOverloads
    public static final fi6 create(@NotNull byte[] bArr, @Nullable fp4 fp4Var, int i, int i2) {
        return Companion.m(bArr, fp4Var, i, i2);
    }
}
