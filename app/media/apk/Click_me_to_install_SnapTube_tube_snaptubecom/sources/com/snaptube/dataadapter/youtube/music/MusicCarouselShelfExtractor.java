package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.MusicPlaylist;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.youtube.BaseModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import java.util.List;
import o.av3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public class MusicCarouselShelfExtractor extends BaseModelExtractor implements MusicShelfExtractor {
    private static final String IGNORE_PAGE_TYPE = "MUSIC_PAGE_TYPE_USER_CHANNEL";

    public MusicCarouselShelfExtractor(yu3 yu3Var, av3 av3Var) {
        super(yu3Var, av3Var);
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicShelfExtractor
    public ou3 getContents() throws ParsingException {
        ou3 findArray = JsonUtil.findArray(this.item, "contents");
        if (!JsonUtil.isEmpty(findArray)) {
            return findArray;
        }
        throw new ParsingException("contents is empty");
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public String[] getMatchedJsonNodes() {
        return new String[]{"musicCarouselShelfRenderer"};
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicShelfExtractor
    public List<Music> getMusics() throws ParsingException {
        return parseList(getContents(), "musicResponsiveListItemRenderer", Music.class);
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicShelfExtractor
    public List<MusicPlaylist> getPlaylists() throws ParsingException {
        return parseList(getContents(), "musicTwoRowItemRenderer", MusicPlaylist.class);
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicShelfExtractor
    public String getTitle() throws ParsingException {
        if (IGNORE_PAGE_TYPE.equals(YouTubeJsonUtil.getString(JsonUtil.find(this.item, "header", "musicCarouselShelfBasicHeaderRenderer", "title", "runs", "navigationEndpoint", "browseEndpoint", "browseEndpointContextSupportedConfigs", "browseEndpointContextMusicConfig", "pageType")))) {
            return "";
        }
        return YouTubeJsonUtil.getString(JsonUtil.find(this.item, "header", "musicCarouselShelfBasicHeaderRenderer", "title"));
    }
}
