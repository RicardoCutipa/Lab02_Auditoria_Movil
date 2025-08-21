package o;

import android.text.TextUtils;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.wandoujia.base.utils.ThreadPool;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class vc {

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ PubnativeAdModel a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        public a(PubnativeAdModel pubnativeAdModel, int i, long j) {
            this.a = pubnativeAdModel;
            this.b = i;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            vc.c(AdLogV2Action.PLAY_START.name, this.a, this.b, 0L, this.c);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ PubnativeAdModel a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        public b(PubnativeAdModel pubnativeAdModel, int i, long j) {
            this.a = pubnativeAdModel;
            this.b = i;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = AdLogV2Action.PLAY_END.name;
            PubnativeAdModel pubnativeAdModel = this.a;
            int i = this.b;
            long j = this.c;
            vc.c(str, pubnativeAdModel, i, j, j);
        }
    }

    public static void b(PubnativeAdModel pubnativeAdModel, int i, long j) {
        ThreadPool.a(new b(pubnativeAdModel, i, j));
    }

    public static void c(String str, PubnativeAdModel pubnativeAdModel, int i, long j, long j2) {
        if (pubnativeAdModel == null) {
            return;
        }
        AdLogV2Action adLogV2Action = AdLogV2Action.PLAY_START;
        if (!TextUtils.equals(str, adLogV2Action.name)) {
            adLogV2Action = AdLogV2Action.PLAY_END;
            if (!TextUtils.equals(str, adLogV2Action.name)) {
                adLogV2Action = null;
            }
        }
        if (adLogV2Action != null) {
            com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(adLogV2Action).R(new AdLogDataFromAdModel(pubnativeAdModel)).r(Integer.valueOf(i)).I(Long.valueOf(j)).q(Long.valueOf(j2)).a());
        }
    }

    public static void d(PubnativeAdModel pubnativeAdModel, int i, long j) {
        ThreadPool.a(new a(pubnativeAdModel, i, j));
    }
}
