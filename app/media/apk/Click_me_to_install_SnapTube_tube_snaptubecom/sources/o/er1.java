package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.SwitchStorageActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.wr1;
/* loaded from: classes3.dex */
public class er1 {

    /* loaded from: classes3.dex */
    public static class a {
        public static er1 a = new er1();
    }

    public static cz4 c(final String str) {
        final cz4 cz4Var = new cz4();
        ThreadPool.a(new Runnable() { // from class: o.xq1
            @Override // java.lang.Runnable
            public final void run() {
                er1.p(str, cz4Var);
            }
        });
        return cz4Var;
    }

    public static void d(String str, List list, Runnable runnable) {
        d74.a();
        Iterator it2 = list.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            LocalVideoAlbumInfo localVideoAlbumInfo = (LocalVideoAlbumInfo) it2.next();
            NetVideoInfo netVideoInfo = localVideoAlbumInfo.getNetVideoInfo();
            if (netVideoInfo != null && TextUtils.equals(i(netVideoInfo.getSource()), i(str)) && !TextUtils.isEmpty(netVideoInfo.getFormat()) && !localVideoAlbumInfo.isLock() && di2.v(localVideoAlbumInfo.getFilePath())) {
                d74.c(i(str), netVideoInfo.getFormat());
                z = true;
            }
        }
        if (z) {
            runnable.run();
        }
    }

    public static String i(String str) {
        if (gb9.p(str)) {
            String s = gb9.s(str);
            if (!com.snaptube.dataadapter.utils.TextUtils.isEmpty(s)) {
                return s;
            }
            return str;
        }
        return str;
    }

    public static er1 k() {
        return a.a;
    }

    public static boolean m(String str, Format format) {
        return d74.b(i(str), format.getTag());
    }

    public static /* synthetic */ void o(cz4 cz4Var) {
        cz4Var.m(Boolean.TRUE);
    }

    public static /* synthetic */ void p(String str, final cz4 cz4Var) {
        d(str, l74.i().j(GlobalConfig.getAppContext()), new Runnable() { // from class: o.ar1
            @Override // java.lang.Runnable
            public final void run() {
                er1.o(cz4.this);
            }
        });
    }

    public final void e(List list) {
        if (list != null && !list.isEmpty()) {
            ao7.a(((wr1) list.get(0)).b());
        }
    }

    public int f(Context context, List list, long j) {
        try {
            return g(context, list, j);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", th);
            return 0;
        }
    }

    public int g(Context context, List list, long j) {
        if (!n(j)) {
            SwitchStorageActivity.k.a(list);
            NavigationManager.N(context, j);
            return 0;
        }
        q(list);
        int r = r(list, 0);
        if (r <= 0) {
            return 0;
        }
        e(list);
        return r;
    }

    public boolean h(VideoInfo videoInfo, Format format, zr1 zr1Var, Map map) {
        if (videoInfo == null || format == null || q99.k(videoInfo, format, zr1Var, map) == null) {
            return false;
        }
        return true;
    }

    public wr1.a j(VideoInfo videoInfo) {
        return new wr1.a().i(videoInfo);
    }

    public final String l(List list) {
        wr1 wr1Var;
        Map c;
        if (ru0.c(list) || (wr1Var = (wr1) list.get(0)) == null || (c = wr1Var.c()) == null) {
            return "";
        }
        Object obj = c.get(wr1.b.k);
        if (!(obj instanceof Map)) {
            return "";
        }
        Object obj2 = ((Map) obj).get("position_source");
        if (!(obj2 instanceof String)) {
            return "";
        }
        return (String) obj2;
    }

    public final boolean n(long j) {
        long j2 = 0;
        if (j <= 0) {
            return true;
        }
        if (GlobalConfig.isDirectoryExist(Config.K())) {
            j2 = di2.y(Config.K()) - 10485760;
        }
        if (j2 > j) {
            return true;
        }
        return false;
    }

    public final void q(List list) {
        if (TextUtils.equals(l(list), "action_send")) {
            EventCounterManager.a("outside_download").b();
        } else {
            EventCounterManager.a("inside_download").b();
        }
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                wr1 wr1Var = (wr1) it2.next();
                Format b = wr1Var.b();
                Map c = wr1Var.c();
                if (b != null && c != null && !TextUtils.isEmpty(b.getDownloadUrl())) {
                    c.put(wr1.b.i, Boolean.TRUE);
                }
            }
        }
    }

    public final int r(List list, int i) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            wr1 wr1Var = (wr1) it2.next();
            if (h(wr1Var.d(), wr1Var.b(), wr1Var.a(), wr1Var.c())) {
                i++;
            }
        }
        return i;
    }

    public er1() {
    }
}
