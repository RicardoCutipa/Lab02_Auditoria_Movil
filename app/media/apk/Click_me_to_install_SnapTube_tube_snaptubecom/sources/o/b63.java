package o;

import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import io.intercom.android.sdk.models.carousel.ActionType;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.library.request.PubnativeRequest;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class b63 {
    public static final b63 a;
    public static final y13[] b;
    public static final Map c;

    static {
        b63 b63Var = new b63();
        a = b63Var;
        y13 y13Var = new y13(y13.j, "");
        ByteString byteString = y13.g;
        y13 y13Var2 = new y13(byteString, FirebasePerformance.HttpMethod.GET);
        y13 y13Var3 = new y13(byteString, FirebasePerformance.HttpMethod.POST);
        ByteString byteString2 = y13.h;
        y13 y13Var4 = new y13(byteString2, "/");
        y13 y13Var5 = new y13(byteString2, "/index.html");
        ByteString byteString3 = y13.i;
        y13 y13Var6 = new y13(byteString3, "http");
        y13 y13Var7 = new y13(byteString3, "https");
        ByteString byteString4 = y13.f;
        b = new y13[]{y13Var, y13Var2, y13Var3, y13Var4, y13Var5, y13Var6, y13Var7, new y13(byteString4, "200"), new y13(byteString4, "204"), new y13(byteString4, "206"), new y13(byteString4, "304"), new y13(byteString4, "400"), new y13(byteString4, "404"), new y13(byteString4, "500"), new y13("accept-charset", ""), new y13("accept-encoding", "gzip, deflate"), new y13(Headers.ACCEPT_LANGUAGE, ""), new y13("accept-ranges", ""), new y13("accept", ""), new y13("access-control-allow-origin", ""), new y13(PubnativeRequest.Parameters.AGE, ""), new y13("allow", ""), new y13("authorization", ""), new y13("cache-control", ""), new y13("content-disposition", ""), new y13("content-encoding", ""), new y13("content-language", ""), new y13("content-length", ""), new y13("content-location", ""), new y13("content-range", ""), new y13("content-type", ""), new y13(SiteExtractLog.INFO_COOKIE, ""), new y13(AttributeType.DATE, ""), new y13(DownloadModel.ETAG, ""), new y13("expect", ""), new y13("expires", ""), new y13("from", ""), new y13(SiteExtractLog.INFO_HOST, ""), new y13("if-match", ""), new y13("if-modified-since", ""), new y13("if-none-match", ""), new y13("if-range", ""), new y13("if-unmodified-since", ""), new y13("last-modified", ""), new y13(ActionType.LINK, ""), new y13(SnapAdConstants.VALUE_FEATURE_LOCATION, ""), new y13("max-forwards", ""), new y13("proxy-authenticate", ""), new y13("proxy-authorization", ""), new y13("range", ""), new y13("referer", ""), new y13("refresh", ""), new y13("retry-after", ""), new y13("server", ""), new y13("set-cookie", ""), new y13("strict-transport-security", ""), new y13("transfer-encoding", ""), new y13(Headers.USER_AGENT, ""), new y13("vary", ""), new y13("via", ""), new y13("www-authenticate", "")};
        c = b63Var.d();
    }

    public final ByteString a(ByteString byteString) {
        cr3.f(byteString, "name");
        int size = byteString.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            byte b2 = byteString.getByte(i);
            if (65 <= b2 && b2 <= 90) {
                throw new IOException(cr3.o("PROTOCOL_ERROR response malformed: mixed case name: ", byteString.utf8()));
            }
            i = i2;
        }
        return byteString;
    }

    public final Map b() {
        return c;
    }

    public final y13[] c() {
        return b;
    }

    public final Map d() {
        y13[] y13VarArr = b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(y13VarArr.length);
        int length = y13VarArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            y13[] y13VarArr2 = b;
            if (!linkedHashMap.containsKey(y13VarArr2[i].a)) {
                linkedHashMap.put(y13VarArr2[i].a, Integer.valueOf(i));
            }
            i = i2;
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        cr3.e(unmodifiableMap, "unmodifiableMap(result)");
        return unmodifiableMap;
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public final int a;
        public int b;
        public final List c;
        public final ud0 d;
        public y13[] e;
        public int f;
        public int g;
        public int h;

        public a(bi7 bi7Var, int i, int i2) {
            cr3.f(bi7Var, "source");
            this.a = i;
            this.b = i2;
            this.c = new ArrayList();
            this.d = se5.d(bi7Var);
            y13[] y13VarArr = new y13[8];
            this.e = y13VarArr;
            this.f = y13VarArr.length - 1;
        }

        public final void a() {
            int i = this.b;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        public final void b() {
            ut.l(this.e, null, 0, 0, 6, null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        public final int c(int i) {
            return this.f + 1 + i;
        }

        public final int d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    y13 y13Var = this.e[length];
                    cr3.c(y13Var);
                    int i4 = y13Var.c;
                    i -= i4;
                    this.h -= i4;
                    this.g--;
                    i3++;
                }
                y13[] y13VarArr = this.e;
                System.arraycopy(y13VarArr, i2 + 1, y13VarArr, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public final List e() {
            List J0 = CollectionsKt___CollectionsKt.J0(this.c);
            this.c.clear();
            return J0;
        }

        public final ByteString f(int i) {
            if (h(i)) {
                return b63.a.c()[i].a;
            }
            int c = c(i - b63.a.c().length);
            if (c >= 0) {
                y13[] y13VarArr = this.e;
                if (c < y13VarArr.length) {
                    y13 y13Var = y13VarArr[c];
                    cr3.c(y13Var);
                    return y13Var.a;
                }
            }
            throw new IOException(cr3.o("Header index too large ", Integer.valueOf(i + 1)));
        }

        public final void g(int i, y13 y13Var) {
            this.c.add(y13Var);
            int i2 = y13Var.c;
            if (i != -1) {
                y13 y13Var2 = this.e[c(i)];
                cr3.c(y13Var2);
                i2 -= y13Var2.c;
            }
            int i3 = this.b;
            if (i2 > i3) {
                b();
                return;
            }
            int d = d((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                y13[] y13VarArr = this.e;
                if (i4 > y13VarArr.length) {
                    y13[] y13VarArr2 = new y13[y13VarArr.length * 2];
                    System.arraycopy(y13VarArr, 0, y13VarArr2, y13VarArr.length, y13VarArr.length);
                    this.f = this.e.length - 1;
                    this.e = y13VarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = y13Var;
                this.g++;
            } else {
                this.e[i + c(i) + d] = y13Var;
            }
            this.h += i2;
        }

        public final boolean h(int i) {
            if (i >= 0 && i <= b63.a.c().length - 1) {
                return true;
            }
            return false;
        }

        public final int i() {
            return si8.d(this.d.readByte(), 255);
        }

        public final ByteString j() {
            boolean z;
            int i = i();
            if ((i & 128) == 128) {
                z = true;
            } else {
                z = false;
            }
            long m = m(i, 127);
            if (z) {
                qd0 qd0Var = new qd0();
                u73.a.b(this.d, m, qd0Var);
                return qd0Var.readByteString();
            }
            return this.d.readByteString(m);
        }

        public final void k() {
            while (!this.d.exhausted()) {
                int d = si8.d(this.d.readByte(), 255);
                if (d != 128) {
                    if ((d & 128) == 128) {
                        l(m(d, 127) - 1);
                    } else if (d == 64) {
                        o();
                    } else if ((d & 64) == 64) {
                        n(m(d, 63) - 1);
                    } else if ((d & 32) == 32) {
                        int m = m(d, 31);
                        this.b = m;
                        if (m >= 0 && m <= this.a) {
                            a();
                        } else {
                            throw new IOException(cr3.o("Invalid dynamic table size update ", Integer.valueOf(this.b)));
                        }
                    } else if (d != 16 && d != 0) {
                        p(m(d, 15) - 1);
                    } else {
                        q();
                    }
                } else {
                    throw new IOException("index == 0");
                }
            }
        }

        public final void l(int i) {
            if (h(i)) {
                this.c.add(b63.a.c()[i]);
                return;
            }
            int c = c(i - b63.a.c().length);
            if (c >= 0) {
                y13[] y13VarArr = this.e;
                if (c < y13VarArr.length) {
                    List list = this.c;
                    y13 y13Var = y13VarArr[c];
                    cr3.c(y13Var);
                    list.add(y13Var);
                    return;
                }
            }
            throw new IOException(cr3.o("Header index too large ", Integer.valueOf(i + 1)));
        }

        public final int m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) != 0) {
                    i2 += (i5 & 127) << i4;
                    i4 += 7;
                } else {
                    return i2 + (i5 << i4);
                }
            }
        }

        public final void n(int i) {
            g(-1, new y13(f(i), j()));
        }

        public final void o() {
            g(-1, new y13(b63.a.a(j()), j()));
        }

        public final void p(int i) {
            this.c.add(new y13(f(i), j()));
        }

        public final void q() {
            this.c.add(new y13(b63.a.a(j()), j()));
        }

        public /* synthetic */ a(bi7 bi7Var, int i, int i2, int i3, nf1 nf1Var) {
            this(bi7Var, i, (i3 & 4) != 0 ? i : i2);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public int a;
        public final boolean b;
        public final qd0 c;
        public int d;
        public boolean e;
        public int f;
        public y13[] g;
        public int h;
        public int i;
        public int j;

        public b(int i, boolean z, qd0 qd0Var) {
            cr3.f(qd0Var, "out");
            this.a = i;
            this.b = z;
            this.c = qd0Var;
            this.d = Integer.MAX_VALUE;
            this.f = i;
            y13[] y13VarArr = new y13[8];
            this.g = y13VarArr;
            this.h = y13VarArr.length - 1;
        }

        public final void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        public final void b() {
            ut.l(this.g, null, 0, 0, 6, null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public final int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    y13 y13Var = this.g[length];
                    cr3.c(y13Var);
                    i -= y13Var.c;
                    int i4 = this.j;
                    y13 y13Var2 = this.g[length];
                    cr3.c(y13Var2);
                    this.j = i4 - y13Var2.c;
                    this.i--;
                    i3++;
                }
                y13[] y13VarArr = this.g;
                System.arraycopy(y13VarArr, i2 + 1, y13VarArr, i2 + 1 + i3, this.i);
                y13[] y13VarArr2 = this.g;
                int i5 = this.h;
                Arrays.fill(y13VarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        public final void d(y13 y13Var) {
            int i = y13Var.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            c((this.j + i) - i2);
            int i3 = this.i + 1;
            y13[] y13VarArr = this.g;
            if (i3 > y13VarArr.length) {
                y13[] y13VarArr2 = new y13[y13VarArr.length * 2];
                System.arraycopy(y13VarArr, 0, y13VarArr2, y13VarArr.length, y13VarArr.length);
                this.h = this.g.length - 1;
                this.g = y13VarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = y13Var;
            this.i++;
            this.j += i;
        }

        public final void e(int i) {
            this.a = i;
            int min = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.d = Math.min(this.d, min);
            }
            this.e = true;
            this.f = min;
            a();
        }

        public final void f(ByteString byteString) {
            cr3.f(byteString, "data");
            if (this.b) {
                u73 u73Var = u73.a;
                if (u73Var.d(byteString) < byteString.size()) {
                    qd0 qd0Var = new qd0();
                    u73Var.c(byteString, qd0Var);
                    ByteString readByteString = qd0Var.readByteString();
                    h(readByteString.size(), 127, 128);
                    this.c.p0(readByteString);
                    return;
                }
            }
            h(byteString.size(), 127, 0);
            this.c.p0(byteString);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void g(java.util.List r14) {
            /*
                Method dump skipped, instructions count: 265
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.b63.b.g(java.util.List):void");
        }

        public final void h(int i, int i2, int i3) {
            if (i < i2) {
                this.c.writeByte(i | i3);
                return;
            }
            this.c.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.c.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.c.writeByte(i4);
        }

        public /* synthetic */ b(int i, boolean z, qd0 qd0Var, int i2, nf1 nf1Var) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, qd0Var);
        }
    }
}
