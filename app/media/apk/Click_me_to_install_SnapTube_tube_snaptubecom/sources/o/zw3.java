package o;

import android.content.Context;
import com.dayuwuxian.clean.repository.JunkInfoRepository;
import com.snaptube.ads.base.CoroutineKt;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import snap.clean.boost.fast.security.master.data.CleanDatabase;
/* loaded from: classes2.dex */
public final class zw3 {
    public static final zw3 a = new zw3();

    public static final void c(JunkInfoRepository junkInfoRepository, List list) {
        cr3.f(junkInfoRepository, "$junkInfoRepository");
        cr3.f(list, "$pathList");
        junkInfoRepository.c(list);
    }

    public final void b(final List list) {
        cr3.f(list, "pathList");
        CleanDatabase.Companion companion = CleanDatabase.Companion;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        final JunkInfoRepository junkInfoRepository = new JunkInfoRepository(companion.b(appContext).junkInfoDao());
        CoroutineKt.d(new Runnable() { // from class: o.yw3
            @Override // java.lang.Runnable
            public final void run() {
                zw3.c(JunkInfoRepository.this, list);
            }
        }, null, null, 0L, 14, null);
    }
}
