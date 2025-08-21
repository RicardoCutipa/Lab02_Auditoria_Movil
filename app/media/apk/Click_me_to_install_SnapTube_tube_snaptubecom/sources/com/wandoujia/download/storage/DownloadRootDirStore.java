package com.wandoujia.download.storage;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.b;
import kotlin.text.StringsKt__StringsKt;
import o.ap7;
import o.cr3;
import o.di2;
import o.i14;
import o.no5;
import o.o18;
import o.tu2;
import o.vu0;
import o.wq7;
import o.wu0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DownloadRootDirStore {
    public static final DownloadRootDirStore a = new DownloadRootDirStore();
    public static final i14 b = b.b(new tu2() { // from class: com.wandoujia.download.storage.DownloadRootDirStore$relativePathList$2
        @Override // o.tu2
        @NotNull
        public final List<String> invoke() {
            List<String> g;
            g = DownloadRootDirStore.a.g();
            return g;
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.wandoujia.download.storage.DownloadRootDirStore$mediaRelativePathList$2
        @Override // o.tu2
        @NotNull
        public final List<String> invoke() {
            List<String> f;
            f = DownloadRootDirStore.a.f();
            return f;
        }
    });

    public static /* synthetic */ void t(DownloadRootDirStore downloadRootDirStore, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        downloadRootDirStore.s(str, z);
    }

    public static final void u() {
        a.z();
    }

    public final boolean d(File file) {
        if (!file.exists()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long id = Thread.currentThread().getId();
        long nextLong = new Random().nextLong();
        File file2 = new File(file, "." + currentTimeMillis + "_😁" + id + "😁_" + nextLong);
        try {
            di2.n(file2);
            return file2.delete();
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String e() {
        return j();
    }

    public final List f() {
        List<GlobalConfig.ContentDir> m = vu0.m(GlobalConfig.ContentDir.VIDEO, GlobalConfig.ContentDir.AUDIO, GlobalConfig.ContentDir.IMAGE);
        ArrayList arrayList = new ArrayList(wu0.t(m, 10));
        for (GlobalConfig.ContentDir contentDir : m) {
            arrayList.add(GlobalConfig.CONTENT_DIRS[contentDir.ordinal()]);
        }
        return arrayList;
    }

    public final List g() {
        List<GlobalConfig.ContentDir> m = vu0.m(GlobalConfig.ContentDir.VIDEO, GlobalConfig.ContentDir.AUDIO, GlobalConfig.ContentDir.IMAGE, GlobalConfig.ContentDir.APP);
        ArrayList arrayList = new ArrayList(wu0.t(m, 10));
        for (GlobalConfig.ContentDir contentDir : m) {
            arrayList.add(GlobalConfig.CONTENT_DIRS[contentDir.ordinal()]);
        }
        return arrayList;
    }

    public final boolean h() {
        return Config.c0().getBoolean("file_name_filter_emojis", false);
    }

    public final List i() {
        return (List) c.getValue();
    }

    public final String j() {
        String string = Config.c0().getString("root_dir_v2", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return Config.O();
    }

    public final List k() {
        return (List) b.getValue();
    }

    public final String l() {
        return Config.c0().getString("secondary_download_dir", null);
    }

    public final String m() {
        String j = j();
        if (!TextUtils.isEmpty(j) && (di2.v(j) || di2.e(j))) {
            return j;
        }
        String l = l();
        if (!TextUtils.isEmpty(l) && (di2.v(l) || di2.e(l))) {
            return l;
        }
        return j;
    }

    public final String n(String str) {
        List p = ap7.p();
        Object obj = null;
        if (p == null || p.isEmpty()) {
            return null;
        }
        cr3.e(p, "volumeList");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : p) {
            String str2 = (String) obj2;
            if (str2 != null && str2.length() > 1) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String str3 = (String) next;
            cr3.e(str3, "it");
            if (wq7.M(str, str3, false, 2, null)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    public final boolean o(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        cr3.c(str);
        String n = n(str);
        if (TextUtils.isEmpty(n) || str2 == null) {
            return false;
        }
        cr3.c(n);
        return wq7.M(str2, n, false, 2, null);
    }

    public final boolean p(String str) {
        cr3.f(str, "filePath");
        List<String> k = k();
        if ((k instanceof Collection) && k.isEmpty()) {
            return false;
        }
        for (String str2 : k) {
            if (StringsKt__StringsKt.P(str, str2, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean q(String str) {
        cr3.f(str, "filePath");
        List<String> i = i();
        if ((i instanceof Collection) && i.isEmpty()) {
            return false;
        }
        for (String str2 : i) {
            if (StringsKt__StringsKt.P(str, str2, true)) {
                return true;
            }
        }
        return false;
    }

    public final void r(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        t(this, str, false, 2, null);
    }

    public final void s(String str, boolean z) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        String j = j();
        String l = l();
        if (j != null && (!wq7.A(j))) {
            boolean o2 = o(j, str);
            if (!z) {
                if (o2) {
                    str = j;
                } else if (!TextUtils.isEmpty(l) && o(l, str)) {
                    cr3.c(l);
                    str = l;
                }
            }
            if (o2) {
                w(str);
            } else {
                w(str);
                x(j);
            }
        } else {
            w(str);
        }
        o18.i(new Runnable() { // from class: o.gs1
            @Override // java.lang.Runnable
            public final void run() {
                DownloadRootDirStore.u();
            }
        });
    }

    public final void v(boolean z) {
        Config.c0().edit().putBoolean("file_name_filter_emojis", z).apply();
    }

    public final void w(String str) {
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Download Root Dir null"));
        }
        Config.c0().edit().putString("root_dir_v2", str).apply();
    }

    public final void x(String str) {
        Config.c0().edit().putString("secondary_download_dir", str).apply();
    }

    public final boolean y() {
        String e;
        if (no5.c() && (e = e()) != null && e.length() != 0) {
            return h();
        }
        return false;
    }

    public final void z() {
        String e;
        boolean z;
        if (!no5.c() || (e = e()) == null) {
            return;
        }
        File file = new File(e);
        if (di2.d(file) && !d(file)) {
            z = true;
        } else {
            z = false;
        }
        v(z);
        boolean h = h();
        ProductionEnv.d("DownloadRootDirStore", "updateFileNameFilterEmojis:" + h);
    }
}
