package com.snaptube.dataadapter.youtube.engine;

import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.dataadapter.youtube.Constants;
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
public class MobileYoutubeDataEngine extends BaseDataAdapter implements YoutubeDataEngine {
    public MobileYoutubeDataEngine(ee5 ee5Var, SessionStore sessionStore) {
        super(ee5Var, sessionStore);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ gk6 doRequest(di6 di6Var) throws IOException {
        return super.doRequest(di6Var);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        return super.executeCommand(serviceEndpoint, map, ClientSettings.Type.MOBILE);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getAuthorDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return super.getAuthorDetail(navigationEndpoint);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getChannelsFeed() throws IOException {
        return super.getChannelsFeed();
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public ClientSettings.Type getClientType() {
        return ClientSettings.Type.MOBILE;
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getCommentReplies(@Nonnull Continuation continuation) throws IOException {
        return super.getCommentReplies(continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getCommentSection(@Nonnull Continuation continuation) throws IOException {
        return super.getCommentSection(continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter, com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public /* bridge */ /* synthetic */ YouTubeResponse getCommentThreads(@Nonnull Continuation continuation) throws IOException {
        return super.getCommentThreads(continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public String getEngineName() {
        return "pbj_mobile";
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getFeedMusic(@Nullable Continuation continuation) throws IOException {
        return getFeedMusicInternal(continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getHomeContents(@Nullable Continuation continuation) throws IOException {
        if (continuation != null) {
            return loadMore("https://m.youtube.com?force_restrict_mode=1", continuation, null);
        }
        return doRequest("https://m.youtube.com?force_restrict_mode=1");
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
    public /* bridge */ /* synthetic */ YouTubeResponse getTrending(@Nullable Continuation continuation) throws IOException {
        return super.getTrending(continuation);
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

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter
    public String onInterceptUrl(String str, @Nullable Continuation continuation) {
        String buildCompleteUrl;
        if (continuation != null && !TextUtils.isEmpty(continuation.getReferer())) {
            buildCompleteUrl = continuation.getReferer();
        } else {
            buildCompleteUrl = buildCompleteUrl(str, continuation);
        }
        return checkUrl(buildCompleteUrl).k().r(Constants.MOBILE_HOST).J("pbj", "1").f().toString();
    }
}
