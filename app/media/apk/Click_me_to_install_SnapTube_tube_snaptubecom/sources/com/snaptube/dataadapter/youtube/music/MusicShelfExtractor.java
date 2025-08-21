package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.MusicPlaylist;
import com.snaptube.dataadapter.youtube.ModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import java.util.List;
import o.ou3;
/* loaded from: classes3.dex */
public interface MusicShelfExtractor extends ModelExtractor {
    ou3 getContents() throws ParsingException;

    List<Music> getMusics() throws ParsingException;

    List<MusicPlaylist> getPlaylists() throws ParsingException;

    String getTitle() throws ParsingException;
}
