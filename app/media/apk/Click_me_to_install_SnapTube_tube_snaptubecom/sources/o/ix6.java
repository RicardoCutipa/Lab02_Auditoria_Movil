package o;

import android.text.TextUtils;
import com.snaptube.premium.search.SearchConst$SearchFrom;
/* loaded from: classes4.dex */
public abstract class ix6 {
    public static final String a(SearchConst$SearchFrom searchConst$SearchFrom, String str) {
        if (!TextUtils.isEmpty(str) && cr3.a(str, "video_detail")) {
            String fromKey = SearchConst$SearchFrom.VIDEO_DETAIL.getFromKey();
            cr3.e(fromKey, "VIDEO_DETAIL.fromKey");
            return fromKey;
        } else if (searchConst$SearchFrom == null) {
            String fromKey2 = SearchConst$SearchFrom.YOUTUBE_MANUAL.getFromKey();
            cr3.e(fromKey2, "{\n    SearchFrom.YOUTUBE_MANUAL.fromKey\n  }");
            return fromKey2;
        } else {
            String fromKey3 = searchConst$SearchFrom.getFromKey();
            cr3.e(fromKey3, "{\n    fromKey\n  }");
            return fromKey3;
        }
    }
}
