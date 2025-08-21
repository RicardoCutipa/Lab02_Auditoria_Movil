package o;

import android.text.TextUtils;
import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
/* loaded from: classes4.dex */
public class dg8 extends il5 {
    public String e;

    @Override // o.il5, com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public String e() {
        return bk.f();
    }

    @Override // o.il5, o.bp5, com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public void h(AbstractHttpRequestBuilder.Params params) {
        super.h(params);
        if (!TextUtils.isEmpty(this.e)) {
            params.put("data", this.e);
        }
    }

    public void k(String str) {
        this.e = str;
    }
}
