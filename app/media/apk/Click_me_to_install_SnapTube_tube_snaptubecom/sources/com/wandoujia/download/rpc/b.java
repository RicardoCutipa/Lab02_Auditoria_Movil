package com.wandoujia.download.rpc;

import android.content.ContentValues;
import android.content.Context;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.rpc.InnerDownloadFilter;
import java.util.List;
/* loaded from: classes4.dex */
public class b {
    public static final String b = "b";
    public static b c;
    public final Context a;

    public b(Context context) {
        this.a = context;
    }

    public static synchronized b e(Context context) {
        b bVar;
        synchronized (b.class) {
            try {
                if (c == null) {
                    c = new b(context);
                }
                bVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public h a(InnerDownloadRequest innerDownloadRequest) {
        long n = c.n(this.a, innerDownloadRequest);
        if (n >= 0) {
            h h = c.h(this.a, Long.valueOf(n));
            if (h != null) {
                String str = b;
                ProductionEnv.d(str, "insert into download database success, and the download id is " + h.a);
                return h;
            }
            return h;
        }
        return null;
    }

    public h b(long j) {
        return c.h(this.a, Long.valueOf(j));
    }

    public h c(String str) {
        return c.g(this.a, str);
    }

    public List d(InnerDownloadFilter innerDownloadFilter, int i, int i2, InnerDownloadFilter.FilterArea filterArea, boolean z) {
        return c.i(this.a, innerDownloadFilter, i, i2, filterArea, z);
    }

    public boolean f(long j) {
        if (c.c(this.a, j) == 1) {
            return true;
        }
        return false;
    }

    public boolean g(long j, ContentValues contentValues) {
        if (c.r(this.a, j, contentValues) == 1) {
            return true;
        }
        return false;
    }
}
