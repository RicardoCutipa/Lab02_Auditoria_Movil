package com.snaptube.dataadapter.youtube.music;

import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.Music;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.youtube.BaseModelExtractor;
import com.snaptube.dataadapter.youtube.ParsingException;
import java.util.ArrayList;
import java.util.List;
import o.av3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public class PageListExtractorImpl extends BaseModelExtractor implements PageListExtractor {
    public PageListExtractorImpl(yu3 yu3Var, av3 av3Var) {
        super(yu3Var, av3Var);
    }

    @Override // com.snaptube.dataadapter.youtube.music.PageListExtractor
    public ou3 getContents() throws ParsingException {
        ou3 findArray = JsonUtil.findArray(this.item, "continuationItems");
        if (!JsonUtil.isEmpty(findArray)) {
            return findArray;
        }
        throw new ParsingException("getContents is empty");
    }

    @Override // com.snaptube.dataadapter.youtube.music.PageListExtractor
    public Continuation getContinuation() throws ParsingException {
        ou3 contents = getContents();
        for (int size = contents.size() - 1; size >= 0; size--) {
            av3 find = JsonUtil.find(contents.r(size), "continuationItemRenderer");
            if (find != null) {
                Continuation continuation = (Continuation) this.context.a(find, Continuation.class);
                if (continuation != null) {
                    continuation.setHostType(1);
                    return continuation;
                }
                return continuation;
            }
        }
        return null;
    }

    @Override // com.snaptube.dataadapter.youtube.ModelExtractor
    public String[] getMatchedJsonNodes() {
        return new String[]{"appendContinuationItemsAction"};
    }

    @Override // com.snaptube.dataadapter.youtube.music.PageListExtractor
    public List<Video> getVideos() throws ParsingException {
        List<Music> parseList = parseList(getContents(), "musicResponsiveListItemRenderer", Music.class);
        ArrayList arrayList = new ArrayList();
        for (Music music : parseList) {
            if (music != null) {
                arrayList.add(music.getAsVideo());
            }
        }
        return arrayList;
    }
}
