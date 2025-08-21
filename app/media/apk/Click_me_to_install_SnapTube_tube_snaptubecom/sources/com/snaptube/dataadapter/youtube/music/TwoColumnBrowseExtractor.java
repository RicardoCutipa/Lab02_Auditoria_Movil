package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.BaseModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.List;
import o.av3;
import o.nv3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public class TwoColumnBrowseExtractor extends BaseModelExtractor implements MusicPlaylistExtractor {
    private final nv3 musicPlaylistShelfRenderer;
    private final nv3 musicResponsiveHeaderRenderer;

    public TwoColumnBrowseExtractor(yu3 yu3Var, av3 av3Var) {
        super(yu3Var, av3Var);
        this.musicResponsiveHeaderRenderer = JsonUtil.findObject(av3Var, "tabs", "tabRenderer", "content", "sectionListRenderer", "contents", "musicResponsiveHeaderRenderer");
        this.musicPlaylistShelfRenderer = JsonUtil.findObject(av3Var, "secondaryContents", "sectionListRenderer", "contents", "musicPlaylistShelfRenderer");
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public String[] getMatchedJsonNodes() {
        return new String[]{"twoColumnBrowseResultsRenderer"};
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public PagedList<Music> getMusicList() throws ParsingException {
        Continuation continuation;
        ou3 findArray = JsonUtil.findArray(this.musicPlaylistShelfRenderer, "contents");
        if (!JsonUtil.isEmpty(findArray)) {
            List parseList = parseList(findArray, "musicResponsiveListItemRenderer", Music.class);
            int size = findArray.size() - 1;
            while (true) {
                if (size >= 0) {
                    av3 find = JsonUtil.find(findArray.r(size), "continuationItemRenderer");
                    if (find != null) {
                        continuation = (Continuation) this.context.a(find, Continuation.class);
                        if (continuation != null) {
                            continuation.setHostType(1);
                        }
                    } else {
                        size--;
                    }
                } else {
                    continuation = null;
                    break;
                }
            }
            return PagedList.create(parseList, continuation);
        }
        throw new ParsingException("TwoColumnBrowseExtractor: contents is empty");
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getPlaylistId() throws ParsingException {
        String string = YouTubeJsonUtil.getString(JsonUtil.find(this.musicPlaylistShelfRenderer, "playlistId"));
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        throw new ParsingException("TwoColumnBrowseExtractor: playlistId is empty");
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getSubTitle() throws ParsingException {
        return YouTubeJsonUtil.getString(JsonUtil.find(this.musicResponsiveHeaderRenderer, "subtitle"));
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public List<Thumbnail> getThumbnails() throws ParsingException {
        return YouTubeJsonUtil.parseThumbnail(JsonUtil.find(this.musicResponsiveHeaderRenderer, Format.Fields.THUMBNAIL, "musicThumbnailRenderer", Format.Fields.THUMBNAIL), this.context);
    }

    @Override // com.snaptube.dataadapter.youtube.music.MusicPlaylistExtractor
    public String getTitle() throws ParsingException {
        return YouTubeJsonUtil.getString(JsonUtil.find(this.musicResponsiveHeaderRenderer, "title"));
    }
}
