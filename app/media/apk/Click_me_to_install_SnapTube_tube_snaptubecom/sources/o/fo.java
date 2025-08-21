package o;

import com.snaptube.premium.app_guide_tnb.AppGuideInfo;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class fo {
    public static final fo a = new fo();

    public final List a(AppGuideInfo appGuideInfo) {
        cr3.f(appGuideInfo, "info");
        ArrayList arrayList = new ArrayList();
        if (appGuideInfo.getWebUrl().length() > 0) {
            arrayList.add(new e25());
        }
        if (appGuideInfo.getGpReferrer().length() > 0) {
            arrayList.add(new d25());
        }
        return arrayList;
    }
}
