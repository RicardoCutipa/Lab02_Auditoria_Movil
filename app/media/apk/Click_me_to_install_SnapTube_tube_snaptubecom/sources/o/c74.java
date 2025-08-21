package o;

import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoType;
import com.wandoujia.mvc.BaseController;
/* loaded from: classes4.dex */
public class c74 implements BaseController {
    public h74 a;

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: a */
    public void bind(m40 m40Var, e74 e74Var) {
        NetVideoInfo netVideoInfo;
        String str;
        VideoType videoType = null;
        if (e74Var.n() != null) {
            netVideoInfo = e74Var.n().getNetVideoInfo();
            str = ho8.a(e74Var.n()).getFilePath();
        } else {
            netVideoInfo = null;
            str = null;
        }
        if (netVideoInfo != null) {
            videoType = VideoType.getVideoType(netVideoInfo.getType());
        }
        if (videoType == VideoType.MOVIE || (videoType == VideoType.BT_MOVIE && ws4.g(str))) {
            if (this.a == null) {
                this.a = new h74();
            }
            this.a.bind(m40Var, g74.a(e74Var.n()));
        }
    }
}
