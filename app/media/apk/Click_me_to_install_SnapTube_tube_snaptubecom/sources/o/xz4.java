package o;

import android.content.Context;
import com.bytedance.sdk.component.NP.EW.NP;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.j02;
/* loaded from: classes.dex */
public class xz4 {
    public Context a;
    public com.bykv.vk.openvk.EW.EW.EW.lc.lc b;
    public File d;
    public File e;
    public volatile boolean c = false;
    public final List f = new ArrayList();
    public volatile boolean g = false;

    public xz4(Context context, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        this.d = null;
        this.e = null;
        this.a = context;
        this.b = lcVar;
        this.d = b05.c(lcVar.NP(), lcVar.Wd());
        this.e = b05.d(lcVar.NP(), lcVar.Wd());
    }

    public com.bykv.vk.openvk.EW.EW.EW.lc.lc a() {
        return this.b;
    }

    public final void c(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i) {
        synchronized (j02.a.class) {
            try {
                for (j02.a aVar : this.f) {
                    if (aVar != null) {
                        aVar.EW(lcVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i, String str) {
        synchronized (j02.a.class) {
            try {
                for (j02.a aVar : this.f) {
                    if (aVar != null) {
                        aVar.EW(lcVar, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public void f(j02.a aVar) {
        if (this.g) {
            synchronized (j02.a.class) {
                this.f.add(aVar);
            }
            return;
        }
        this.f.add(aVar);
        if (n()) {
            this.b.oIF(1);
            c(this.b, 200);
            xi9.b(this.b);
            return;
        }
        this.g = true;
        this.b.oIF(0);
        q();
    }

    public void j(boolean z) {
        this.c = z;
    }

    public final void l(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar, int i) {
        synchronized (j02.a.class) {
            try {
                for (j02.a aVar : this.f) {
                    if (aVar != null) {
                        aVar.NP(lcVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n() {
        if (this.e.exists()) {
            return true;
        }
        if (!this.b.AJB()) {
            if (this.d.length() >= this.b.lc()) {
                return true;
            }
            if (this.b.EW() > 0 && this.d.length() >= this.b.EW()) {
                return true;
            }
        }
        return false;
    }

    public final void o() {
        try {
            this.e.delete();
            this.d.delete();
        } catch (Throwable unused) {
        }
    }

    public final void q() {
        YB.EW ew;
        if (bj9.g() != null) {
            ew = bj9.g().NP();
        } else {
            ew = new YB.EW("v_preload");
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ew.EW(this.b.Mw(), timeUnit).NP(this.b.PS(), timeUnit).lc(this.b.UtC(), timeUnit);
        YB EW = ew.EW();
        dms.EW ew2 = new dms.EW();
        long length = this.d.length();
        int lc = this.b.lc();
        boolean AJB = this.b.AJB();
        int EW2 = this.b.EW();
        if (EW2 > 0) {
            if (EW2 >= this.b.seu()) {
                AJB = true;
            } else {
                lc = EW2;
            }
        }
        ew2.EW("videoPreload").EW(6);
        if (AJB) {
            ew2.EW("RANGE", "bytes=" + length + "-").NP(this.b.dms()).EW().NP();
        } else {
            ew2.EW("RANGE", "bytes=" + length + "-" + lc).NP(this.b.dms()).EW().NP();
        }
        EW.EW(ew2.NP()).EW(new a(length));
    }

    public final void s() {
        try {
            if (this.d.renameTo(this.e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.d + " to " + this.e + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* loaded from: classes.dex */
    public class a implements com.bytedance.sdk.component.NP.EW.lc {
        public final /* synthetic */ long a;

        public a(long j) {
            this.a = j;
        }

        @Override // com.bytedance.sdk.component.NP.EW.lc
        public void EW(NP np, IOException iOException) {
            xz4 xz4Var = xz4.this;
            xz4Var.d(xz4Var.b, 601, iOException.getMessage());
            xi9.b(xz4.this.b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0159 A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:63:0x014c, B:65:0x0159, B:68:0x0160), top: B:83:0x014c }] */
        /* JADX WARN: Type inference failed for: r13v5 */
        @Override // com.bytedance.sdk.component.NP.EW.lc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void EW(com.bytedance.sdk.component.NP.EW.NP r19, com.bytedance.sdk.component.NP.EW.Jjt r20) {
            /*
                Method dump skipped, instructions count: 419
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.xz4.a.EW(com.bytedance.sdk.component.NP.EW.NP, com.bytedance.sdk.component.NP.EW.Jjt):void");
        }
    }
}
