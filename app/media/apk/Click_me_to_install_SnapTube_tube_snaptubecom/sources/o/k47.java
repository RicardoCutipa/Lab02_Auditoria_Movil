package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class k47 {
    public final List a;

    /* loaded from: classes4.dex */
    public static class b {
        public static final k47 a = new k47();
    }

    public static k47 c() {
        return b.a;
    }

    public VideoInfo a(PageContext pageContext, int i) {
        for (j47 j47Var : this.a) {
            if (j47Var.c() == i) {
                return j47Var.d(pageContext);
            }
        }
        throw new ExtractException("No extract for siteType: " + i);
    }

    public List b(int i) {
        ArrayList arrayList = new ArrayList();
        for (j47 j47Var : this.a) {
            if (j47Var.c() == i) {
                arrayList.add(j47Var);
            }
        }
        return arrayList;
    }

    public k47() {
        this.a = new ArrayList();
    }
}
