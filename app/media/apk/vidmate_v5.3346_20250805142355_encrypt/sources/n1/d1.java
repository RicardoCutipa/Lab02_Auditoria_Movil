package n1;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import d.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class d1 implements h1 {

    /* renamed from: g  reason: collision with root package name */
    public static final d.b f2780g = new d.b();

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f2781h = {"key", "value"};

    /* renamed from: a  reason: collision with root package name */
    public final ContentResolver f2782a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f2783b;

    /* renamed from: c  reason: collision with root package name */
    public final g1 f2784c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2785d;
    public volatile Map<String, String> e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f2786f;

    public d1(ContentResolver contentResolver, Uri uri) {
        g1 g1Var = new g1(this);
        this.f2784c = g1Var;
        this.f2785d = new Object();
        this.f2786f = new ArrayList();
        this.f2782a = contentResolver;
        this.f2783b = uri;
        contentResolver.registerContentObserver(uri, false, g1Var);
    }

    public static d1 b(ContentResolver contentResolver, Uri uri) {
        d1 d1Var;
        synchronized (d1.class) {
            d.b bVar = f2780g;
            d1Var = (d1) bVar.get(uri);
            if (d1Var == null) {
                try {
                    d1 d1Var2 = new d1(contentResolver, uri);
                    try {
                        bVar.put(uri, d1Var2);
                    } catch (SecurityException unused) {
                    }
                    d1Var = d1Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return d1Var;
    }

    public static synchronized void c() {
        synchronized (d1.class) {
            Iterator it = ((e.C0016e) f2780g.values()).iterator();
            while (it.hasNext()) {
                d1 d1Var = (d1) it.next();
                d1Var.f2782a.unregisterContentObserver(d1Var.f2784c);
            }
            f2780g.clear();
        }
    }

    public final Map<String, String> a() {
        Map<String, String> map;
        Object g6;
        Map<String, String> map2 = this.e;
        if (map2 == null) {
            synchronized (this.f2785d) {
                map2 = this.e;
                if (map2 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        a2.b bVar = new a2.b(8, this);
                        try {
                            g6 = bVar.g();
                        } catch (SecurityException unused) {
                            long clearCallingIdentity = Binder.clearCallingIdentity();
                            try {
                                g6 = bVar.g();
                            } finally {
                                Binder.restoreCallingIdentity(clearCallingIdentity);
                            }
                        }
                        map = (Map) g6;
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                    } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        map = null;
                    }
                    this.e = map;
                    map2 = map;
                }
            }
        }
        if (map2 != null) {
            return map2;
        }
        return Collections.emptyMap();
    }

    @Override // n1.h1
    public final /* synthetic */ Object h(String str) {
        return a().get(str);
    }
}
