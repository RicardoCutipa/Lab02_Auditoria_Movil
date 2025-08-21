package m5;

import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;
import m5.o;
import m5.r;
/* compiled from: Hpack.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final m5.b[] f2526a;

    /* renamed from: b  reason: collision with root package name */
    public static final Map<q5.g, Integer> f2527b;

    /* compiled from: Hpack.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        public final q5.r f2529b;

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f2528a = new ArrayList();
        public m5.b[] e = new m5.b[8];

        /* renamed from: f  reason: collision with root package name */
        public int f2532f = 7;

        /* renamed from: g  reason: collision with root package name */
        public int f2533g = 0;

        /* renamed from: h  reason: collision with root package name */
        public int f2534h = 0;

        /* renamed from: c  reason: collision with root package name */
        public final int f2530c = CodedOutputStream.DEFAULT_BUFFER_SIZE;

        /* renamed from: d  reason: collision with root package name */
        public int f2531d = CodedOutputStream.DEFAULT_BUFFER_SIZE;

        public a(o.a aVar) {
            Logger logger = q5.p.f4160a;
            this.f2529b = new q5.r(aVar);
        }

        public final int a(int i6) {
            int i7;
            int i8 = 0;
            if (i6 > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i7 = this.f2532f;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    int i9 = this.e[length].f2525c;
                    i6 -= i9;
                    this.f2534h -= i9;
                    this.f2533g--;
                    i8++;
                }
                m5.b[] bVarArr = this.e;
                System.arraycopy(bVarArr, i7 + 1, bVarArr, i7 + 1 + i8, this.f2533g);
                this.f2532f += i8;
            }
            return i8;
        }

        public final q5.g b(int i6) {
            boolean z5;
            if (i6 >= 0 && i6 <= c.f2526a.length - 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                return c.f2526a[i6].f2523a;
            }
            int length = this.f2532f + 1 + (i6 - c.f2526a.length);
            if (length >= 0) {
                m5.b[] bVarArr = this.e;
                if (length < bVarArr.length) {
                    return bVarArr[length].f2523a;
                }
            }
            StringBuilder c6 = c.b.c("Header index too large ");
            c6.append(i6 + 1);
            throw new IOException(c6.toString());
        }

        public final void c(m5.b bVar) {
            this.f2528a.add(bVar);
            int i6 = bVar.f2525c;
            int i7 = this.f2531d;
            if (i6 > i7) {
                Arrays.fill(this.e, (Object) null);
                this.f2532f = this.e.length - 1;
                this.f2533g = 0;
                this.f2534h = 0;
                return;
            }
            a((this.f2534h + i6) - i7);
            int i8 = this.f2533g + 1;
            m5.b[] bVarArr = this.e;
            if (i8 > bVarArr.length) {
                m5.b[] bVarArr2 = new m5.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f2532f = this.e.length - 1;
                this.e = bVarArr2;
            }
            int i9 = this.f2532f;
            this.f2532f = i9 - 1;
            this.e[i9] = bVar;
            this.f2533g++;
            this.f2534h += i6;
        }

        public final q5.g d() {
            boolean z5;
            int readByte = this.f2529b.readByte() & 255;
            if ((readByte & 128) == 128) {
                z5 = true;
            } else {
                z5 = false;
            }
            int e = e(readByte, 127);
            if (z5) {
                r rVar = r.f2645d;
                q5.r rVar2 = this.f2529b;
                long j6 = e;
                rVar2.y(j6);
                byte[] H = rVar2.f4164a.H(j6);
                rVar.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                r.a aVar = rVar.f2646a;
                int i6 = 0;
                int i7 = 0;
                for (byte b6 : H) {
                    i6 = (i6 << 8) | (b6 & 255);
                    i7 += 8;
                    while (i7 >= 8) {
                        int i8 = i7 - 8;
                        aVar = aVar.f2647a[(i6 >>> i8) & 255];
                        if (aVar.f2647a == null) {
                            byteArrayOutputStream.write(aVar.f2648b);
                            i7 -= aVar.f2649c;
                            aVar = rVar.f2646a;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                while (i7 > 0) {
                    r.a aVar2 = aVar.f2647a[(i6 << (8 - i7)) & 255];
                    if (aVar2.f2647a != null || aVar2.f2649c > i7) {
                        break;
                    }
                    byteArrayOutputStream.write(aVar2.f2648b);
                    i7 -= aVar2.f2649c;
                    aVar = rVar.f2646a;
                }
                return q5.g.l(byteArrayOutputStream.toByteArray());
            }
            return this.f2529b.k(e);
        }

        public final int e(int i6, int i7) {
            int i8 = i6 & i7;
            if (i8 < i7) {
                return i8;
            }
            int i9 = 0;
            while (true) {
                int readByte = this.f2529b.readByte() & 255;
                if ((readByte & 128) != 0) {
                    i7 += (readByte & 127) << i9;
                    i9 += 7;
                } else {
                    return i7 + (readByte << i9);
                }
            }
        }
    }

    /* compiled from: Hpack.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final q5.d f2535a;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2537c;

        /* renamed from: b  reason: collision with root package name */
        public int f2536b = Integer.MAX_VALUE;
        public m5.b[] e = new m5.b[8];

        /* renamed from: f  reason: collision with root package name */
        public int f2539f = 7;

        /* renamed from: g  reason: collision with root package name */
        public int f2540g = 0;

        /* renamed from: h  reason: collision with root package name */
        public int f2541h = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f2538d = CodedOutputStream.DEFAULT_BUFFER_SIZE;

        public b(q5.d dVar) {
            this.f2535a = dVar;
        }

        public final void a(int i6) {
            int i7;
            if (i6 > 0) {
                int length = this.e.length - 1;
                int i8 = 0;
                while (true) {
                    i7 = this.f2539f;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    int i9 = this.e[length].f2525c;
                    i6 -= i9;
                    this.f2541h -= i9;
                    this.f2540g--;
                    i8++;
                    length--;
                }
                m5.b[] bVarArr = this.e;
                int i10 = i7 + 1;
                System.arraycopy(bVarArr, i10, bVarArr, i10 + i8, this.f2540g);
                m5.b[] bVarArr2 = this.e;
                int i11 = this.f2539f + 1;
                Arrays.fill(bVarArr2, i11, i11 + i8, (Object) null);
                this.f2539f += i8;
            }
        }

        public final void b(m5.b bVar) {
            int i6 = bVar.f2525c;
            int i7 = this.f2538d;
            if (i6 > i7) {
                Arrays.fill(this.e, (Object) null);
                this.f2539f = this.e.length - 1;
                this.f2540g = 0;
                this.f2541h = 0;
                return;
            }
            a((this.f2541h + i6) - i7);
            int i8 = this.f2540g + 1;
            m5.b[] bVarArr = this.e;
            if (i8 > bVarArr.length) {
                m5.b[] bVarArr2 = new m5.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f2539f = this.e.length - 1;
                this.e = bVarArr2;
            }
            int i9 = this.f2539f;
            this.f2539f = i9 - 1;
            this.e[i9] = bVar;
            this.f2540g++;
            this.f2541h += i6;
        }

        public final void c(q5.g gVar) {
            r.f2645d.getClass();
            int i6 = 0;
            long j6 = 0;
            for (int i7 = 0; i7 < gVar.o(); i7++) {
                j6 += r.f2644c[gVar.j(i7) & 255];
            }
            if (((int) ((j6 + 7) >> 3)) < gVar.o()) {
                q5.d dVar = new q5.d();
                r.f2645d.getClass();
                long j7 = 0;
                byte b6 = 0;
                while (i6 < gVar.o()) {
                    int j8 = gVar.j(i6) & 255;
                    int i8 = r.f2643b[j8];
                    byte b7 = r.f2644c[j8];
                    j7 = (j7 << b7) | i8;
                    int i9 = b6 + b7;
                    while (i9 >= 8) {
                        i9 = (i9 == 1 ? 1 : 0) - 8;
                        dVar.N((int) (j7 >> i9));
                    }
                    i6++;
                    b6 = i9;
                }
                if (b6 > 0) {
                    dVar.N((int) ((255 >>> b6) | (j7 << (8 - b6))));
                }
                try {
                    byte[] H = dVar.H(dVar.f4140b);
                    q5.g gVar2 = new q5.g(H);
                    e(H.length, 127, 128);
                    this.f2535a.M(gVar2);
                    return;
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
            e(gVar.o(), 127, 0);
            this.f2535a.M(gVar);
        }

        public final void d(ArrayList arrayList) {
            int i6;
            int i7;
            if (this.f2537c) {
                int i8 = this.f2536b;
                if (i8 < this.f2538d) {
                    e(i8, 31, 32);
                }
                this.f2537c = false;
                this.f2536b = Integer.MAX_VALUE;
                e(this.f2538d, 31, 32);
            }
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                m5.b bVar = (m5.b) arrayList.get(i9);
                q5.g q6 = bVar.f2523a.q();
                q5.g gVar = bVar.f2524b;
                Integer num = c.f2527b.get(q6);
                if (num != null) {
                    i6 = num.intValue() + 1;
                    if (i6 > 1 && i6 < 8) {
                        m5.b[] bVarArr = c.f2526a;
                        if (h5.c.j(bVarArr[i6 - 1].f2524b, gVar)) {
                            i7 = i6;
                        } else if (h5.c.j(bVarArr[i6].f2524b, gVar)) {
                            i7 = i6;
                            i6++;
                        }
                    }
                    i7 = i6;
                    i6 = -1;
                } else {
                    i6 = -1;
                    i7 = -1;
                }
                if (i6 == -1) {
                    int i10 = this.f2539f + 1;
                    int length = this.e.length;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        if (h5.c.j(this.e[i10].f2523a, q6)) {
                            if (h5.c.j(this.e[i10].f2524b, gVar)) {
                                i6 = c.f2526a.length + (i10 - this.f2539f);
                                break;
                            } else if (i7 == -1) {
                                i7 = (i10 - this.f2539f) + c.f2526a.length;
                            }
                        }
                        i10++;
                    }
                }
                if (i6 != -1) {
                    e(i6, 127, 128);
                } else if (i7 == -1) {
                    this.f2535a.N(64);
                    c(q6);
                    c(gVar);
                    b(bVar);
                } else {
                    q5.g gVar2 = m5.b.f2518d;
                    q6.getClass();
                    if (q6.m(gVar2, gVar2.f4142a.length) && !m5.b.f2522i.equals(q6)) {
                        e(i7, 15, 0);
                        c(gVar);
                    } else {
                        e(i7, 63, 64);
                        c(gVar);
                        b(bVar);
                    }
                }
            }
        }

        public final void e(int i6, int i7, int i8) {
            if (i6 < i7) {
                this.f2535a.N(i6 | i8);
                return;
            }
            this.f2535a.N(i8 | i7);
            int i9 = i6 - i7;
            while (i9 >= 128) {
                this.f2535a.N(128 | (i9 & 127));
                i9 >>>= 7;
            }
            this.f2535a.N(i9);
        }
    }

    static {
        m5.b bVar = new m5.b(m5.b.f2522i, "");
        int i6 = 0;
        q5.g gVar = m5.b.f2519f;
        q5.g gVar2 = m5.b.f2520g;
        q5.g gVar3 = m5.b.f2521h;
        q5.g gVar4 = m5.b.e;
        m5.b[] bVarArr = {bVar, new m5.b(gVar, "GET"), new m5.b(gVar, "POST"), new m5.b(gVar2, "/"), new m5.b(gVar2, "/index.html"), new m5.b(gVar3, "http"), new m5.b(gVar3, "https"), new m5.b(gVar4, "200"), new m5.b(gVar4, "204"), new m5.b(gVar4, "206"), new m5.b(gVar4, "304"), new m5.b(gVar4, "400"), new m5.b(gVar4, "404"), new m5.b(gVar4, "500"), new m5.b("accept-charset", ""), new m5.b("accept-encoding", "gzip, deflate"), new m5.b("accept-language", ""), new m5.b("accept-ranges", ""), new m5.b("accept", ""), new m5.b("access-control-allow-origin", ""), new m5.b("age", ""), new m5.b("allow", ""), new m5.b("authorization", ""), new m5.b("cache-control", ""), new m5.b("content-disposition", ""), new m5.b("content-encoding", ""), new m5.b("content-language", ""), new m5.b("content-length", ""), new m5.b("content-location", ""), new m5.b("content-range", ""), new m5.b("content-type", ""), new m5.b("cookie", ""), new m5.b("date", ""), new m5.b("etag", ""), new m5.b("expect", ""), new m5.b("expires", ""), new m5.b("from", ""), new m5.b("host", ""), new m5.b("if-match", ""), new m5.b("if-modified-since", ""), new m5.b("if-none-match", ""), new m5.b("if-range", ""), new m5.b("if-unmodified-since", ""), new m5.b("last-modified", ""), new m5.b("link", ""), new m5.b("location", ""), new m5.b("max-forwards", ""), new m5.b("proxy-authenticate", ""), new m5.b("proxy-authorization", ""), new m5.b("range", ""), new m5.b("referer", ""), new m5.b("refresh", ""), new m5.b("retry-after", ""), new m5.b("server", ""), new m5.b("set-cookie", ""), new m5.b("strict-transport-security", ""), new m5.b("transfer-encoding", ""), new m5.b("user-agent", ""), new m5.b("vary", ""), new m5.b("via", ""), new m5.b("www-authenticate", "")};
        f2526a = bVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        while (true) {
            m5.b[] bVarArr2 = f2526a;
            if (i6 < bVarArr2.length) {
                if (!linkedHashMap.containsKey(bVarArr2[i6].f2523a)) {
                    linkedHashMap.put(bVarArr2[i6].f2523a, Integer.valueOf(i6));
                }
                i6++;
            } else {
                f2527b = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    public static void a(q5.g gVar) {
        int o6 = gVar.o();
        for (int i6 = 0; i6 < o6; i6++) {
            byte j6 = gVar.j(i6);
            if (j6 >= 65 && j6 <= 90) {
                StringBuilder c6 = c.b.c("PROTOCOL_ERROR response malformed: mixed case name: ");
                c6.append(gVar.r());
                throw new IOException(c6.toString());
            }
        }
    }
}
