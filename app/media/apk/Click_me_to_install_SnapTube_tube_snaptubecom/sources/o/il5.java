package o;

import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
/* loaded from: classes4.dex */
public abstract class il5 extends bp5 {
    public int c = 0;
    public int d = 20;

    @Override // com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public String e() {
        return null;
    }

    @Override // o.bp5, com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
    public void h(AbstractHttpRequestBuilder.Params params) {
        super.h(params);
        params.put("start", String.valueOf(this.c));
        params.put("max", String.valueOf(this.d));
    }

    public il5 i(int i) {
        this.d = i;
        return this;
    }

    public il5 j(int i) {
        this.c = i;
        return this;
    }
}
