package com.mbridge.msdk.foundation.same.b;

import android.util.Log;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ag;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public final class e {
    private static e a;
    private b b;
    private ArrayList<a> c = new ArrayList<>();

    /* loaded from: classes3.dex */
    public static final class a {
        public File a;
        public c b;

        public a(c cVar, File file) {
            this.b = cVar;
            this.a = file;
        }
    }

    private e(b bVar) {
        this.b = bVar;
    }

    public static String a(c cVar) {
        File b = b(cVar);
        if (b != null) {
            return b.getAbsolutePath();
        }
        return null;
    }

    public static File b(c cVar) {
        try {
            if (a() == null || a().c == null || a().c.size() <= 0) {
                return null;
            }
            Iterator<a> it2 = a().c.iterator();
            while (it2.hasNext()) {
                a next = it2.next();
                if (next.b.equals(cVar)) {
                    return next.a;
                }
            }
            return null;
        } catch (Throwable th) {
            ad.a("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static synchronized e a() {
        e eVar;
        synchronized (e.class) {
            try {
                if (a == null && com.mbridge.msdk.foundation.controller.c.m().c() != null) {
                    ag.a(com.mbridge.msdk.foundation.controller.c.m().c());
                }
                if (a == null) {
                    Log.e("MBridgeDirManager", "mDirectoryManager == null");
                }
                eVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final boolean b() {
        return a(this.b.b());
    }

    public static synchronized void a(b bVar) {
        synchronized (e.class) {
            if (a == null) {
                a = new e(bVar);
            }
        }
    }

    private boolean a(com.mbridge.msdk.foundation.same.b.a aVar) {
        File b;
        String str;
        com.mbridge.msdk.foundation.same.b.a c = aVar.c();
        if (c == null) {
            str = aVar.b();
        } else {
            if (b(c.d()) == null) {
                return false;
            }
            str = b.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(str);
        if (!file.exists() ? file.mkdirs() : true) {
            this.c.add(new a(aVar.d(), file));
            List<com.mbridge.msdk.foundation.same.b.a> a2 = aVar.a();
            if (a2 != null) {
                for (com.mbridge.msdk.foundation.same.b.a aVar2 : a2) {
                    if (!a(aVar2)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
