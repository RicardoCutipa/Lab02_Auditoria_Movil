package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.YoutubeResponseParser;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.Preconditions;
import java.util.List;
import o.av3;
import o.b03;
import o.nv3;
import o.ou3;
/* loaded from: classes3.dex */
class YoutubeResponseParserImpl implements YoutubeResponseParser {
    private final b03 mGson;

    public YoutubeResponseParserImpl(b03 b03Var) {
        this.mGson = b03Var;
    }

    private Continuation getContinuation(nv3 nv3Var) {
        av3 v = nv3Var.v("continuations");
        if (v == null) {
            return null;
        }
        if (v.l()) {
            v = JsonUtil.find(v, "reloadContinuationData");
        }
        return (Continuation) this.mGson.n(v, Continuation.class);
    }

    private PagedList<ContentCollection> parseContentCollectionList(av3 av3Var) {
        nv3 g = av3Var.g();
        Continuation continuation = getContinuation(g);
        ou3 w = g.w("contents");
        List nonNulls = YouTubeJsonUtil.nonNulls(YouTubeJsonUtil.parseList(this.mGson, w, (String) null, ContentCollection.class));
        if (continuation == null) {
            continuation = YouTubeJsonUtil.parseContinuationFromArray(w, this.mGson);
        }
        return new PagedList<>(nonNulls, continuation);
    }

    private PagedList<ContentCollection> parseHomeContentsMore(YouTubeResponse youTubeResponse) {
        av3 find = JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedActions", "appendContinuationItemsAction", "continuationItems");
        Preconditions.checkNonNullJson(find, "cannot find continuationItems!");
        ou3 f = find.f();
        Continuation parseContinuationFromArray = YouTubeJsonUtil.parseContinuationFromArray(f, this.mGson);
        if (parseContinuationFromArray != null) {
            f.t(f.size() - 1);
        }
        return PagedList.create(YouTubeJsonUtil.parseList(this.mGson, f, (String) null, ContentCollection.class), parseContinuationFromArray);
    }

    public av3 findSectionListRenderer(YouTubeResponse youTubeResponse) {
        av3 find = JsonUtil.find(youTubeResponse.getResponseNode(), "sectionListRenderer");
        if (find == null) {
            return JsonUtil.find(youTubeResponse.getResponseNode(), "richGridRenderer");
        }
        return find;
    }

    @Override // com.snaptube.dataadapter.YoutubeResponseParser
    public PagedList<ContentCollection> parseHomeContents(YouTubeResponse youTubeResponse, boolean z) {
        Object cacheData = youTubeResponse.getCacheData();
        if (cacheData != null) {
            return (PagedList) cacheData;
        }
        if (z) {
            return parseHomeContentsMore(youTubeResponse);
        }
        return parseContentCollectionList(findSectionListRenderer(youTubeResponse));
    }
}
