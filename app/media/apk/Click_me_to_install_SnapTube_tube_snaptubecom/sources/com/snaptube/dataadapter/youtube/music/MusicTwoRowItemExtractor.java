package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.BaseModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Collections;
import java.util.List;
import o.av3;
import o.yu3;
/* loaded from: classes3.dex */
public class MusicTwoRowItemExtractor extends BaseModelExtractor implements MusicPlaylistExtractor {
    public MusicTwoRowItemExtractor(yu3 yu3Var, av3 av3Var) {
        super(yu3Var, av3Var);
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public String[] getMatchedJsonNodes() {
        return new String[]{"musicTwoRowItemRenderer"};
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public PagedList<Music> getMusicList() throws ParsingException {
        return PagedList.empty();
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getPlaylistId() throws ParsingException {
        String string = YouTubeJsonUtil.getString(JsonUtil.find(this.item, "thumbnailOverlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint", "watchPlaylistEndpoint", "playlistId"));
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        throw new ParsingException("playlistId not find");
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getSubTitle() {
        return YouTubeJsonUtil.getString(JsonUtil.find(this.item, "subtitle"));
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public List<Thumbnail> getThumbnails() {
        av3 find = JsonUtil.find(this.item, "thumbnailRenderer", "musicThumbnailRenderer", Format.Fields.THUMBNAIL);
        if (find != null) {
            return YouTubeJsonUtil.parseThumbnail(find, this.context);
        }
        return Collections.emptyList();
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getTitle() {
        return YouTubeJsonUtil.getString(JsonUtil.find(this.item, "title"));
    }
}
