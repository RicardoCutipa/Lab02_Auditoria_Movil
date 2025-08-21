package com.snaptube.dataadapter.plugin;

import com.snaptube.dataadapter.YoutubeResponseParser;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.youtube.YouTubeResponse;
import com.snaptube.dataadapter.youtube.YouTubeResponseException;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class YoutubeResponseChecker {
    private static final String GET_HOME_CONTENTS = "getHomeContents";
    private static final String GET_TRENDING = "getTrending";
    private YoutubeResponseParser responseParser;

    private void checkHomeContentsResponse(YoutubeDataEngine youtubeDataEngine, Object[] objArr, YouTubeResponse youTubeResponse) throws IOException {
        YoutubeResponseParser youtubeResponseParser = this.responseParser;
        if (youtubeResponseParser != null) {
            PagedList<ContentCollection> parseHomeContents = youtubeResponseParser.parseHomeContents(youTubeResponse, hasMoreParams(objArr));
            if (!isEmpty(parseHomeContents)) {
                youTubeResponse.setCacheData(parseHomeContents);
                return;
            }
            throw new YouTubeResponseException(youtubeDataEngine.getEngineName() + " parseHomeContents is empty");
        }
    }

    private boolean hasMoreParams(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            for (Object obj : objArr) {
                if (obj != null) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isEmpty(PagedList<ContentCollection> pagedList) {
        int i;
        if (pagedList.isNotEmpty()) {
            i = 0;
            for (ContentCollection contentCollection : pagedList.getItems()) {
                List<Object> contents = contentCollection.getContents();
                if (contents != null && contents.size() > 0) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        if (i != 0) {
            return false;
        }
        return true;
    }

    public void check(YoutubeDataEngine youtubeDataEngine, Method method, Object[] objArr, YouTubeResponse youTubeResponse) throws Throwable {
        if (GET_HOME_CONTENTS.equals(method.getName()) || GET_TRENDING.equals(method.getName())) {
            checkHomeContentsResponse(youtubeDataEngine, objArr, youTubeResponse);
        }
    }

    public void setResponseParser(YoutubeResponseParser youtubeResponseParser) {
        this.responseParser = youtubeResponseParser;
    }
}
