package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.BaseModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
import o.av3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public class MusicItemExtractor extends BaseModelExtractor implements MusicExtractor {
    public MusicItemExtractor(yu3 yu3Var, av3 av3Var) {
        super(yu3Var, av3Var);
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public String[] getMatchedJsonNodes() {
        return new String[]{"musicResponsiveListItemRenderer"};
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicExtractor
    public String getMusicVideoType() {
        return YouTubeJsonUtil.optString(JsonUtil.find(this.item, "overlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint", "watchEndpoint", "watchEndpointMusicSupportedConfigs", "watchEndpointMusicConfig", "musicVideoType"));
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicExtractor
    public String getSubtitle() {
        ou3 findArray = JsonUtil.findArray(this.item, "flexColumns");
        if (!JsonUtil.isEmpty(findArray) && findArray.size() > 1) {
            return YouTubeJsonUtil.optString(JsonUtil.find(findArray.r(1), "musicResponsiveListItemFlexColumnRenderer", "text"));
        }
        return "";
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicExtractor
    public List<Thumbnail> getThumbnails() {
        return YouTubeJsonUtil.parseThumbnail(JsonUtil.find(this.item, Format.Fields.THUMBNAIL, "musicThumbnailRenderer", Format.Fields.THUMBNAIL), this.context);
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicExtractor
    public String getTitle() {
        ou3 findArray = JsonUtil.findArray(this.item, "flexColumns");
        if (JsonUtil.isEmpty(findArray)) {
            return "";
        }
        return YouTubeJsonUtil.optString(JsonUtil.find(findArray.r(0), "musicResponsiveListItemFlexColumnRenderer", "text"));
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicExtractor
    public String getVideoId() throws ParsingException {
        String optString = YouTubeJsonUtil.optString(JsonUtil.find(this.item, "playlistItemData", IntentUtil.KEY_SNAPTUBE_VIDEO_ID));
        if (!TextUtils.isEmpty(optString)) {
            return optString;
        }
        throw new ParsingException("MusicItemExtractor: videoId not find");
    }
}
