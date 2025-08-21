package com.google.ads.interactivemedia.v3.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
/* loaded from: classes2.dex */
public class yu {
    public final ju[] a;
    public final long[] b;
    public final String c;
    public final String d;

    public yu(String str, String str2, long j, long[] jArr, ju[] juVarArr) {
        this.c = str;
        this.d = str2;
        this.b = jArr;
        this.a = juVarArr;
    }

    public static wz a(abu abuVar) throws xd {
        boolean z;
        try {
            try {
                abuVar.f();
                z = false;
                try {
                    return aac.C.read(abuVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return xb.a;
                    }
                    throw new xh(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (aby e3) {
            throw new xh(e3);
        } catch (IOException e4) {
            throw new xa(e4);
        } catch (NumberFormatException e5) {
            throw new xh(e5);
        }
    }

    public static void a(wz wzVar, abx abxVar) throws IOException {
        aac.C.write(abxVar, wzVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new yv(appendable);
    }

    public String a() {
        String str = this.c;
        String str2 = this.d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }
}
