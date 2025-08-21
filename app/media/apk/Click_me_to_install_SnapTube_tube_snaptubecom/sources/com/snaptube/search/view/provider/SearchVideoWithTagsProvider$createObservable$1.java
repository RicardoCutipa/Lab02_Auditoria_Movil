package com.snaptube.search.view.provider;

import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.protomodel.Card;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import o.cr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class SearchVideoWithTagsProvider$createObservable$1 extends FunctionReferenceImpl implements jv2 {
    public SearchVideoWithTagsProvider$createObservable$1(Object obj) {
        super(2, obj, SearchVideoWithTagsProvider.class, "combineMultiResult", "combineMultiResult(Lcom/wandoujia/em/common/protomodel/Card;Lcom/snaptube/search/SearchResult;)Lcom/snaptube/search/SearchResult;", 0);
    }

    @Override // o.jv2
    @NotNull
    public final SearchResult invoke(@NotNull Card card, @NotNull SearchResult searchResult) {
        SearchResult n;
        cr3.f(card, "p0");
        cr3.f(searchResult, "p1");
        n = ((SearchVideoWithTagsProvider) this.receiver).n(card, searchResult);
        return n;
    }
}
