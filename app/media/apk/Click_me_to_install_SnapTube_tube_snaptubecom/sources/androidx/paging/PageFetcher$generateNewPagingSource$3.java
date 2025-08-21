package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.dd8;
import o.tu2;
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class PageFetcher$generateNewPagingSource$3 extends FunctionReferenceImpl implements tu2 {
    public PageFetcher$generateNewPagingSource$3(Object obj) {
        super(0, obj, PageFetcher.class, "invalidate", "invalidate()V", 0);
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m14invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m14invoke() {
        ((PageFetcher) this.receiver).k();
    }
}
