package com.snaptube.dataadapter;

import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import java.io.IOException;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public interface IYouTubeDataAdapter extends IBaseYouTubeDataAdapter {
    AdapterResult<PagedList<ContentCollection>> getMoreRecommendedVideos(@Nullable Continuation continuation) throws IOException;
}
