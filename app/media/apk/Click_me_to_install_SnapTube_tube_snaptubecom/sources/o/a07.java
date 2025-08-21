package o;

import android.text.TextUtils;
import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
/* loaded from: classes4.dex */
public class a07 extends bp5 {
    public String c;

    @Override // com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public String e() {
        return bk.d();
    }

    @Override // o.bp5, com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public void h(AbstractHttpRequestBuilder.Params params) {
        super.h(params);
        if (!TextUtils.isEmpty(this.c)) {
            params.put("q", this.c);
        }
    }

    public void i(String str) {
        this.c = str;
    }
}
