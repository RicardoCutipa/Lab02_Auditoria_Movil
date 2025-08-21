package com.snaptube.search.view.provider;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class SearchVideoWithTagsProvider$requestRelatedTags$2 extends FunctionReferenceImpl implements vu2 {
    public SearchVideoWithTagsProvider$requestRelatedTags$2(Object obj) {
        super(1, obj, SearchVideoWithTagsProvider.class, "mapToTagsContainerCard", "mapToTagsContainerCard(Lcom/wandoujia/em/common/protomodel/ListPageResponse;)Lcom/wandoujia/em/common/protomodel/Card;", 0);
    }

    @Override // o.vu2
    @NotNull
    public final Card invoke(@NotNull ListPageResponse listPageResponse) {
        Card s;
        cr3.f(listPageResponse, "p0");
        s = ((SearchVideoWithTagsProvider) this.receiver).s(listPageResponse);
        return s;
    }
}
