package o;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import o.za6;
/* loaded from: classes2.dex */
public class ab6 implements qh2 {
    public static final Charset d = Charset.forName("UTF-8");
    public final File a;
    public final int b;
    public za6 c;

    /* loaded from: classes2.dex */
    public class a implements za6.d {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ int[] b;

        public a(byte[] bArr, int[] iArr) {
            this.a = bArr;
            this.b = iArr;
        }

        @Override // o.za6.d
        public void a(InputStream inputStream, int i) {
            try {
                inputStream.read(this.a, this.b[0], i);
                int[] iArr = this.b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b {
        public final byte[] a;
        public final int b;

        public b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    public ab6(File file, int i) {
        this.a = file;
        this.b = i;
    }

    @Override // o.qh2
    public void a() {
        CommonUtils.e(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // o.qh2
    public String b() {
        byte[] c = c();
        if (c != null) {
            return new String(c, d);
        }
        return null;
    }

    @Override // o.qh2
    public byte[] c() {
        b g = g();
        if (g == null) {
            return null;
        }
        int i = g.b;
        byte[] bArr = new byte[i];
        System.arraycopy(g.a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // o.qh2
    public void d() {
        a();
        this.a.delete();
    }

    @Override // o.qh2
    public void e(long j, String str) {
        h();
        f(j, str);
    }

    public final void f(long j, String str) {
        int i;
        if (this.c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > this.b / 4) {
                str = "..." + str.substring(str.length() - i);
            }
            this.c.f(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.c.r() && this.c.e0() > this.b) {
                this.c.U();
            }
        } catch (IOException e) {
            jb4.f().e("There was a problem writing to the Crashlytics log.", e);
        }
    }

    public final b g() {
        if (!this.a.exists()) {
            return null;
        }
        h();
        za6 za6Var = this.c;
        if (za6Var == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[za6Var.e0()];
        try {
            this.c.m(new a(bArr, iArr));
        } catch (IOException e) {
            jb4.f().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new b(bArr, iArr[0]);
    }

    public final void h() {
        if (this.c == null) {
            try {
                this.c = new za6(this.a);
            } catch (IOException e) {
                jb4 f = jb4.f();
                f.e("Could not open log file: " + this.a, e);
            }
        }
    }
}
