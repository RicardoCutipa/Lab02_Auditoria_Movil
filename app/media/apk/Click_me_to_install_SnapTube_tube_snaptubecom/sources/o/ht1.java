package o;

import android.content.Context;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.NavigableSet;
/* loaded from: classes4.dex */
public abstract class ht1 {
    public static a.InterfaceC0227a a;
    public static a.InterfaceC0227a b;
    public static id1 c;
    public static File d;
    public static Cache e;
    public static DownloadManager f;
    public static et1 g;
    public static hf1 h;

    public static a.InterfaceC0227a a(a.InterfaceC0227a interfaceC0227a, Cache cache) {
        return new com.google.android.exoplayer2.upstream.cache.a(cache, interfaceC0227a, new FileDataSource.a(), null, 2, null);
    }

    public static jh6 b(Context context, boolean z) {
        int i;
        if (l()) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        return new DefaultRenderersFactory(context.getApplicationContext()).j(i);
    }

    public static com.google.android.exoplayer2.source.g c(Context context, String str) {
        Download e2 = j(context).e(str);
        if (e2 == null) {
            return null;
        }
        NavigableSet cachedSpans = g(context).getCachedSpans(e2.request.uri.toString());
        if (cachedSpans.isEmpty() || !((rf0) cachedSpans.first()).d) {
            return null;
        }
        return DownloadHelper.createMediaSource(e2.request, e(context));
    }

    public static synchronized void d(Context context) {
        synchronized (ht1.class) {
            if (f == null) {
                DownloadManager downloadManager = new DownloadManager(context, f(context), g(context), k(context));
                f = downloadManager;
                downloadManager.setRequirements(new Requirements(2));
                g = new et1(context, k(context), f);
            }
        }
    }

    public static synchronized a.InterfaceC0227a e(Context context) {
        a.InterfaceC0227a interfaceC0227a;
        synchronized (ht1.class) {
            try {
                if (a == null) {
                    Context applicationContext = context.getApplicationContext();
                    a = a(new com.google.android.exoplayer2.upstream.c(applicationContext, k(applicationContext)), g(applicationContext));
                }
                interfaceC0227a = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0227a;
    }

    public static synchronized id1 f(Context context) {
        id1 id1Var;
        synchronized (ht1.class) {
            try {
                if (c == null) {
                    c = new a72(context);
                }
                id1Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return id1Var;
    }

    public static synchronized Cache g(Context context) {
        Cache cache;
        synchronized (ht1.class) {
            try {
                if (e == null) {
                    File file = new File(h(context), "downloads");
                    h = new hf1(314572800L);
                    e = new com.google.android.exoplayer2.upstream.cache.e(file, h, f(context));
                }
                cache = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cache;
    }

    public static synchronized File h(Context context) {
        File file;
        synchronized (ht1.class) {
            try {
                if (d == null) {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    d = externalFilesDir;
                    if (externalFilesDir == null) {
                        d = context.getFilesDir();
                    }
                }
                file = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static synchronized DownloadManager i(Context context) {
        DownloadManager downloadManager;
        synchronized (ht1.class) {
            d(context);
            downloadManager = f;
        }
        return downloadManager;
    }

    public static synchronized et1 j(Context context) {
        et1 et1Var;
        synchronized (ht1.class) {
            d(context);
            et1Var = g;
        }
        return et1Var;
    }

    public static synchronized a.InterfaceC0227a k(Context context) {
        a.InterfaceC0227a interfaceC0227a;
        synchronized (ht1.class) {
            try {
                if (b == null) {
                    CookieManager cookieManager = new CookieManager();
                    cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
                    CookieHandler.setDefault(cookieManager);
                    b = new com.google.android.exoplayer2.upstream.e("exo-player");
                }
                interfaceC0227a = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0227a;
    }

    public static boolean l() {
        return true;
    }
}
