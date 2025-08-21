package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import java.io.IOException;
import javax.annotation.Nullable;
import o.b03;
import o.ee5;
/* loaded from: classes3.dex */
public class YouTubeDataAdapter extends BaseYoutubeDataAdapter implements IYouTubeDataAdapter {
    public YouTubeDataAdapter(ee5 ee5Var, SessionStore sessionStore, b03 b03Var, YoutubeDataEngine youtubeDataEngine) {
        super(ee5Var, sessionStore, b03Var, youtubeDataEngine);
    }

    @Override // com.snaptube.dataadapter.IYouTubeDataAdapter
    public AdapterResult<PagedList<ContentCollection>> getMoreRecommendedVideos(@Nullable Continuation continuation) throws IOException {
        return loadMore(Constants.RELATED_AJAX_URL, continuation, null, ContentCollection.class);
    }
}
