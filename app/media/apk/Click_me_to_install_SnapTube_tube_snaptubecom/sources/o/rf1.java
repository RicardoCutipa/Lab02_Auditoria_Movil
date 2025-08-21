package o;

import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Locale;
/* loaded from: classes4.dex */
public class rf1 implements df3 {
    @Override // o.df3
    public final boolean a(PushEntityV1.Download download) {
        DownloadRequest.a b = b(download);
        if (b != null) {
            dr1.A().T(b.u());
            return true;
        }
        return false;
    }

    public DownloadRequest.a b(PushEntityV1.Download download) {
        DownloadRequest.a aVar = new DownloadRequest.a();
        if (TextUtils.isEmpty(download.getTitle()) && TextUtils.isEmpty(download.getDetail())) {
            aVar.B("");
        } else if (!TextUtils.isEmpty(download.getTitle()) && !TextUtils.isEmpty(download.getDetail())) {
            aVar.B(download.getTitle() + "_" + download.getDetail());
        } else if (!TextUtils.isEmpty(download.getTitle())) {
            aVar.B(download.getTitle());
        } else {
            aVar.B(download.getDetail());
        }
        DownloadInfo.ContentType contentType = DownloadInfo.ContentType.UNKNOWN;
        try {
            contentType = DownloadInfo.ContentType.valueOf(download.getType().toUpperCase(Locale.getDefault()));
        } catch (Exception unused) {
            ProductionEnv.w("DefaultDownloadHandler", "Unknown download type, " + download.getType());
        }
        aVar.w(contentType);
        aVar.z(download.getId());
        aVar.D(download.getUrl()).y(download.getIcon()).A(MetricTracker.Place.PUSH);
        if (download.getSize() > 0) {
            aVar.C(download.getSize());
        } else {
            aVar.C(-1L);
        }
        return aVar;
    }
}
