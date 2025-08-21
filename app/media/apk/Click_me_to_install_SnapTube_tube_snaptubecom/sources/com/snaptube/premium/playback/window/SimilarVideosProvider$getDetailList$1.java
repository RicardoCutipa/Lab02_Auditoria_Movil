package com.snaptube.premium.playback.window;

import com.wandoujia.em.common.protomodel.ListPageResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class SimilarVideosProvider$getDetailList$1 extends FunctionReferenceImpl implements vu2 {
    public SimilarVideosProvider$getDetailList$1(Object obj) {
        super(1, obj, SimilarVideosProvider.class, "onFetchedNextPage", "onFetchedNextPage(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)V", 0);
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ListPageResponse) obj);
        return dd8.a;
    }

    public final void invoke(@NotNull ListPageResponse listPageResponse) {
        cr3.f(listPageResponse, "p0");
        ((SimilarVideosProvider) this.receiver).j(listPageResponse);
    }
}
