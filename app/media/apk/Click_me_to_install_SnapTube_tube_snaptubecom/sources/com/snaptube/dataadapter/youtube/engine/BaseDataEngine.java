package com.snaptube.dataadapter.youtube.engine;

import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.dataadapter.youtube.SessionStore;
import com.snaptube.dataadapter.youtube.YouTubeRequester;
import com.snaptube.dataadapter.youtube.YouTubeResponse;
import java.io.IOException;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import o.di6;
import o.ee5;
import o.gk6;
import o.qp2;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class BaseDataEngine extends YouTubeRequester implements YoutubeDataEngine {
    public BaseDataEngine(ee5 ee5Var, SessionStore sessionStore) {
        super(ee5Var, sessionStore);
    }

    public gk6 doRequest(di6 di6Var) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("doRequest not supported in engine: " + engineName);
    }

    public gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("executeCommand not supported in engine: " + engineName);
    }

    public YouTubeResponse getAuthorDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getAuthorDetail not supported in engine: " + engineName);
    }

    public YouTubeResponse getChannelsFeed() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getChannelsFeed not supported in engine: " + engineName);
    }

    public YouTubeResponse getCommentReplies(@Nonnull Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getCommentReplies not supported in engine: " + engineName);
    }

    public YouTubeResponse getCommentSection(@Nonnull Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getCommentSection not supported in engine: " + engineName);
    }

    public YouTubeResponse getCommentThreads(@Nonnull Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getCommentThreads not supported in engine: " + engineName);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getFeedMusic(@Nullable Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getFeedMusic not supported in engine: " + engineName);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getHomeContents(@Nullable Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getHomeContents not supported in engine: " + engineName);
    }

    public YouTubeResponse getMixList(String str, Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getMixList not supported in engine: " + engineName);
    }

    public YouTubeResponse getPlaylist(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getPlaylist not supported in engine: " + engineName);
    }

    public YouTubeResponse getSubscriptionVideos() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getSubscriptionVideos not supported in engine: " + engineName);
    }

    public YouTubeResponse getSubscriptions() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getSubscriptions not supported in engine: " + engineName);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getTrending(@Nullable Continuation continuation) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getTrending not supported in engine: " + engineName);
    }

    public YouTubeResponse getWatchHistory() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getWatchHistory not supported in engine: " + engineName);
    }

    public YouTubeResponse getWatchHistoryWithActions() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getWatchHistoryWithActions not supported in engine: " + engineName);
    }

    public YouTubeResponse getWatchInfo(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getWatchInfo not supported in engine: " + engineName);
    }

    public YouTubeResponse getWatchLater() throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("getWatchLater not supported in engine: " + engineName);
    }

    public YouTubeResponse loadMore(String str, Continuation continuation, qp2 qp2Var) throws IOException {
        String engineName = getEngineName();
        throw new RuntimeException("loadMore not supported in engine: " + engineName);
    }
}
