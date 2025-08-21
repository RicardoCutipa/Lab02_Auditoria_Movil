package com.bykv.vk.openvk.preload.geckox.e;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class b {
    private String b;
    private String d;
    private final Map<String, a> a = new HashMap();
    private AtomicBoolean c = new AtomicBoolean(false);

    public b(Context context, String str, File file) {
        if (!TextUtils.isEmpty(str)) {
            this.b = str;
            if (file == null) {
                File filesDir = context.getFilesDir();
                this.d = new File(filesDir, "gecko_offline_res_x" + File.separator + str).getAbsolutePath();
                return;
            }
            this.d = new File(file, str).getAbsolutePath();
            return;
        }
        throw new RuntimeException("access key empty");
    }

    private a d(String str) {
        a aVar;
        int indexOf = str.indexOf("/");
        if (indexOf == -1) {
            new RuntimeException("channel：".concat(str));
        }
        String substring = str.substring(0, indexOf);
        synchronized (this.a) {
            try {
                aVar = this.a.get(substring);
                if (aVar == null) {
                    aVar = new a(this.d, substring);
                    this.a.put(substring, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final String a() {
        return this.d;
    }

    public final int b(String str) throws Exception {
        if (!this.c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).c(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final boolean c(String str) throws Exception {
        if (!this.c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).b(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final InputStream a(String str) throws Exception {
        if (!this.c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).a(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final Map<String, Long> b() {
        HashMap hashMap = new HashMap();
        synchronized (this.a) {
            try {
                Collection<a> values = this.a.values();
                if (values == null) {
                    return hashMap;
                }
                for (a aVar : values) {
                    hashMap.put(aVar.b(), aVar.a());
                }
                return hashMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() throws Exception {
        if (this.c.getAndSet(true)) {
            return;
        }
        synchronized (this.a) {
            try {
                for (a aVar : this.a.values()) {
                    aVar.c();
                }
                this.a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
