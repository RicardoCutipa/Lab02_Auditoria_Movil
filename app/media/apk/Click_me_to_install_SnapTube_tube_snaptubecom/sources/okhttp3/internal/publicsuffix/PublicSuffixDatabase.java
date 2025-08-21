package okhttp3.internal.publicsuffix;

import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import o.a13;
import o.bu0;
import o.cr3;
import o.cr5;
import o.dd8;
import o.nf1;
import o.se5;
import o.si8;
import o.ud0;
import o.uu0;
import o.vu0;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "", "domain", c.a, "(Ljava/lang/String;)Ljava/lang/String;", "", f.c, "(Ljava/lang/String;)Ljava/util/List;", "domainLabels", "b", "(Ljava/util/List;)Ljava/util/List;", "Lo/dd8;", "e", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "a", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listRead", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "readCompleteLatch", "", "[B", "publicSuffixListBytes", "publicSuffixExceptionListBytes", "okhttp"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes5.dex */
public final class PublicSuffixDatabase {
    public static final a e = new a(null);
    public static final byte[] f = {42};
    public static final List g = uu0.d("*");
    public static final PublicSuffixDatabase h = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final String b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int d;
            boolean z;
            int d2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != 10) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == 10) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        d = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        d = si8.d(bArr2[i8][i9], 255);
                        z = z3;
                    }
                    d2 = d - si8.d(bArr[i5 + i10], 255);
                    if (d2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    } else if (bArr2[i8].length == i9) {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    } else {
                        z2 = z;
                    }
                }
                if (d2 >= 0) {
                    if (d2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                cr3.e(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i4;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.h;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final List b(List list) {
        List list2;
        String str;
        String str2;
        String str3;
        List B0;
        if (!this.a.get() && this.a.compareAndSet(false, true)) {
            e();
        } else {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c != null) {
            int size = list.size();
            byte[][] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                Charset charset = StandardCharsets.UTF_8;
                cr3.e(charset, "UTF_8");
                byte[] bytes = ((String) list.get(i)).getBytes(charset);
                cr3.e(bytes, "this as java.lang.String).getBytes(charset)");
                bArr[i] = bytes;
            }
            int i2 = 0;
            while (true) {
                list2 = null;
                if (i2 < size) {
                    int i3 = i2 + 1;
                    a aVar = e;
                    byte[] bArr2 = this.c;
                    if (bArr2 == null) {
                        cr3.w("publicSuffixListBytes");
                        bArr2 = null;
                    }
                    String b = aVar.b(bArr2, bArr, i2);
                    if (b != null) {
                        str = b;
                        break;
                    }
                    i2 = i3;
                } else {
                    str = null;
                    break;
                }
            }
            if (size > 1) {
                byte[][] bArr3 = (byte[][]) bArr.clone();
                int length = bArr3.length - 1;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = i4 + 1;
                    bArr3[i4] = f;
                    a aVar2 = e;
                    byte[] bArr4 = this.c;
                    if (bArr4 == null) {
                        cr3.w("publicSuffixListBytes");
                        bArr4 = null;
                    }
                    String b2 = aVar2.b(bArr4, bArr3, i4);
                    if (b2 != null) {
                        str2 = b2;
                        break;
                    }
                    i4 = i5;
                }
            }
            str2 = null;
            if (str2 != null) {
                int i6 = size - 1;
                int i7 = 0;
                while (i7 < i6) {
                    int i8 = i7 + 1;
                    a aVar3 = e;
                    byte[] bArr5 = this.d;
                    if (bArr5 == null) {
                        cr3.w("publicSuffixExceptionListBytes");
                        bArr5 = null;
                    }
                    str3 = aVar3.b(bArr5, bArr, i7);
                    if (str3 != null) {
                        break;
                    }
                    i7 = i8;
                }
            }
            str3 = null;
            if (str3 != null) {
                return StringsKt__StringsKt.B0(cr3.o("!", str3), new char[]{'.'}, false, 0, 6, null);
            }
            if (str == null && str2 == null) {
                return g;
            }
            if (str == null) {
                B0 = null;
            } else {
                B0 = StringsKt__StringsKt.B0(str, new char[]{'.'}, false, 0, 6, null);
            }
            if (B0 == null) {
                B0 = vu0.j();
            }
            if (str2 != null) {
                list2 = StringsKt__StringsKt.B0(str2, new char[]{'.'}, false, 0, 6, null);
            }
            if (list2 == null) {
                list2 = vu0.j();
            }
            if (B0.size() <= list2.size()) {
                return list2;
            }
            return B0;
        }
        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
    }

    public final String c(String str) {
        int size;
        int size2;
        cr3.f(str, "domain");
        String unicode = IDN.toUnicode(str);
        cr3.e(unicode, "unicodeDomain");
        List f2 = f(unicode);
        List b = b(f2);
        if (f2.size() == b.size() && ((String) b.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) b.get(0)).charAt(0) == '!') {
            size = f2.size();
            size2 = b.size();
        } else {
            size = f2.size();
            size2 = b.size() + 1;
        }
        return SequencesKt___SequencesKt.v(SequencesKt___SequencesKt.l(CollectionsKt___CollectionsKt.N(f(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final void d() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(com.mbridge.msdk.thrid.okhttp.internal.publicsuffix.PublicSuffixDatabase.PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream == null) {
            return;
        }
        ud0 d = se5.d(new a13(se5.l(resourceAsStream)));
        try {
            byte[] readByteArray = d.readByteArray(d.readInt());
            byte[] readByteArray2 = d.readByteArray(d.readInt());
            dd8 dd8Var = dd8.a;
            bu0.a(d, null);
            synchronized (this) {
                cr3.c(readByteArray);
                this.c = readByteArray;
                cr3.c(readByteArray2);
                this.d = readByteArray2;
            }
            this.b.countDown();
        } finally {
        }
    }

    public final void e() {
        boolean z = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    cr5.a.g().k("Failed to read public suffix list", 5, e2);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final List f(String str) {
        List B0 = StringsKt__StringsKt.B0(str, new char[]{'.'}, false, 0, 6, null);
        if (cr3.a(CollectionsKt___CollectionsKt.k0(B0), "")) {
            return CollectionsKt___CollectionsKt.R(B0, 1);
        }
        return B0;
    }
}
