package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.youtube.ModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import java.util.List;
/* loaded from: classes3.dex */
public interface MusicPlaylistExtractor extends ModelExtractor {
    PagedList<Music> getMusicList() throws ParsingException;

    String getPlaylistId() throws ParsingException;

    String getSubTitle() throws ParsingException;

    List<Thumbnail> getThumbnails() throws ParsingException;

    String getTitle() throws ParsingException;
}
