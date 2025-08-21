package o;

import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.em.common.proto.bookmark.DetailResult;
import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
import java.util.List;
/* loaded from: classes4.dex */
public class cg8 extends x30 {
    public bg8 d = new bg8();

    @Override // o.x30
    public List i(int i, int i2) {
        ((dg8) this.d.c()).g(AbstractHttpRequestBuilder.Method.POST);
        ((dg8) this.d.c()).j(i).i(i2);
        this.d.d();
        DetailResult detailResult = (DetailResult) PhoenixApplication.A().a(this.d);
        if (detailResult != null) {
            return detailResult.getDetailList();
        }
        return null;
    }

    @Override // o.x30
    public String m() {
        return cg8.class.getName() + "-" + Config.C() + "-" + rz3.a();
    }

    public void r(String str) {
        ((dg8) this.d.c()).k(str);
    }
}
