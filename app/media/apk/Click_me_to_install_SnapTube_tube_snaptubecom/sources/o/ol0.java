package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.IOException;
import o.ma2;
/* loaded from: classes4.dex */
public class ol0 implements ma2 {
    public String a;

    public ol0(String str) {
        this.a = str;
    }

    public static boolean c(Throwable th) {
        while (th != null) {
            if (th instanceof IOException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Override // o.ma2
    public ExtractResult a(ma2.a aVar) {
        xa2 request = aVar.request();
        try {
            ExtractResult a = aVar.a(request);
            if (a == null || !VideoInfo.isVideoInfoValid(a.j())) {
                b(request);
            }
            return a;
        } catch (Throwable th) {
            if (!c(th)) {
                b(request);
            }
            throw th;
        }
    }

    public final void b(xa2 xa2Var) {
        if (d(xa2Var) && GlobalConfig.shouldCheckPluginUpdateWhenError()) {
            RxBus.d().i(new RxBus.d(1107, this.a, Boolean.FALSE));
        }
    }

    public final boolean d(xa2 xa2Var) {
        PageContext a = xa2Var.a();
        if (a == null) {
            return false;
        }
        String i = a.i("EXTRACT_POS");
        if (TextUtils.isEmpty(i)) {
            return false;
        }
        return i.startsWith(NativeAdPresenter.DOWNLOAD);
    }
}
