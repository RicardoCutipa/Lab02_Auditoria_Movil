package com.snaptube.dataadapter.youtube.engine;

import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.dataadapter.youtube.SessionStore;
import com.snaptube.dataadapter.youtube.YouTubeResponse;
import java.io.IOException;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import o.di6;
import o.ee5;
import o.gk6;
import o.qp2;
/* loaded from: classes3.dex */
public class WebYoutubeDataEngine extends BaseDataAdapter {
    public WebYoutubeDataEngine(ee5 ee5Var, SessionStore sessionStore) {
        super(ee5Var, sessionStore);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ gk6 doRequest(di6 di6Var) throws IOException {
        return super.doRequest(di6Var);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        return executeCommandWithApiUrl(serviceEndpoint, map, type);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getAuthorDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return super.getAuthorDetail(navigationEndpoint);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getChannelsFeed() throws IOException {
        return super.getChannelsFeed();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentReplies(@Nonnull Continuation continuation) throws IOException {
        throw new IOException("Ignore non-fatal getCommentReplies skip web_pc");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentSection(@Nonnull Continuation continuation) throws IOException {
        throw new IOException("Ignore non-fatal getCommentSection skip web_pc");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentThreads(@Nonnull Continuation continuation) throws IOException {
        throw new IOException("Ignore non-fatal getCommentThreads skip web_pc");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public String getEngineName() {
        return "web_pc";
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getFeedMusic(@Nullable Continuation continuation) throws IOException {
        return getFeedMusicInternal(continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getHomeContents(@Nullable Continuation continuation) throws IOException {
        if (continuation != null) {
            return loadMoreWithBrowseApi("https://www.youtube.com/youtubei/v1/browse?force_restrict_mode=1", continuation);
        }
        return doRequest("https://www.youtube.com?force_restrict_mode=1");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getMixList(String str, Continuation continuation) throws IOException {
        return super.getMixList(str, continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getPlaylist(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return super.getPlaylist(navigationEndpoint);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.YouTubeRequester
    public /* bridge */ /* synthetic */ String getSapisid() {
        return super.getSapisid();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getSubscriptionVideos() throws IOException {
        return super.getSubscriptionVideos();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getSubscriptions() throws IOException {
        return super.getSubscriptions();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getTrending(@Nullable Continuation continuation) throws IOException {
        if (continuation != null) {
            return loadMoreWithBrowseApi("https://www.youtube.com/youtubei/v1/browse?force_restrict_mode=1", continuation);
        }
        return requestWithBrowseApi("https://www.youtube.com/youtubei/v1/browse?force_restrict_mode=1", null, "FEtrending", "4gIOGgxtb3N0X3BvcHVsYXI%3D");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getWatchHistory() throws IOException {
        return super.getWatchHistory();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getWatchHistoryWithActions() throws IOException {
        return super.getWatchHistoryWithActions();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getWatchInfo(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return super.getWatchInfo(navigationEndpoint);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getWatchLater() throws IOException {
        return super.getWatchLater();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse loadMore(@Nullable String str, @Nonnull Continuation continuation, @Nullable qp2 qp2Var) throws IOException {
        return super.loadMore(str, continuation, qp2Var);
    }
}
