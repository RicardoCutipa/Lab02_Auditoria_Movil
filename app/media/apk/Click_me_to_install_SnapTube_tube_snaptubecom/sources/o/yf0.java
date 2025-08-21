package o;

import com.snaptube.mixed_list.data.CacheControl;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import rx.c;
/* loaded from: classes3.dex */
public abstract class yf0 implements p34 {
    public final n34 a;

    /* loaded from: classes3.dex */
    public class a implements c.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            ListPageResponse remove = yf0.this.a.remove(this.a, this.b);
            if (remove != null) {
                nr7Var.onNext(remove);
            }
            nr7Var.onCompleted();
        }
    }

    public yf0(n34 n34Var) {
        this.a = n34Var;
    }

    @Override // o.p34
    public rx.c c(String str, int i, CacheControl cacheControl) {
        throw new RuntimeException("not implemented");
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i, boolean z, CacheControl cacheControl) {
        return rx.c.m(new a(str, str2));
    }
}
