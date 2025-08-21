package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.IYouTubeDataAdapterCompat;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import java.io.IOException;
import javax.annotation.Nullable;
import o.b03;
import o.ee5;
/* loaded from: classes3.dex */
public class YouTubeDataAdapterCompat extends BaseYoutubeDataAdapter implements IYouTubeDataAdapterCompat {
    public YouTubeDataAdapterCompat(ee5 ee5Var, SessionStore sessionStore, b03 b03Var, YoutubeDataEngine youtubeDataEngine) {
        super(ee5Var, sessionStore, b03Var, youtubeDataEngine);
    }

    @Override // com.snaptube.dataadapter.IYouTubeDataAdapterCompat
    public AdapterResult<PagedList<Video>> getMoreRecommendedVideos(@Nullable Continuation continuation) throws IOException {
        return loadMore(Constants.RELATED_AJAX_URL, continuation, null, Video.class);
    }
}
