package com.snaptube.dataadapter;

import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Video;
import java.io.IOException;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public interface IYouTubeDataAdapterCompat extends IBaseYouTubeDataAdapter {
    AdapterResult<PagedList<Video>> getMoreRecommendedVideos(@Nullable Continuation continuation) throws IOException;
}
