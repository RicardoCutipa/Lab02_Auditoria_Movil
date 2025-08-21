package com.wandoujia.em.common.proto;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class OverallSearchResult implements Externalizable, dr4, vu6 {
    static final OverallSearchResult DEFAULT_INSTANCE = new OverallSearchResult();
    private static final HashMap<String, Integer> __fieldMap;
    private MultiMatchMusicResult multiMatchMusicResult;
    private MusicSearchResult musicSearchResult;
    private SearchType type;
    private SearchVideoResult videoSearchResult;

    /* loaded from: classes4.dex */
    public enum SearchType {
        SIGNAL_MATCH_MUSIC(0),
        VIDEO(1),
        MULTI_MATCH_MUSIC(2);
        
        public final int number;

        SearchType(int i) {
            this.number = i;
        }

        public int getNumber() {
            return this.number;
        }

        public static SearchType valueOf(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return MULTI_MATCH_MUSIC;
                }
                return VIDEO;
            }
            return SIGNAL_MATCH_MUSIC;
        }
    }

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("musicSearchResult", 1);
        hashMap.put("videoSearchResult", 2);
        hashMap.put("type", 3);
        hashMap.put("multiMatchMusicResult", 4);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static OverallSearchResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OverallSearchResult.class != obj.getClass()) {
            return false;
        }
        OverallSearchResult overallSearchResult = (OverallSearchResult) obj;
        if (a(this.musicSearchResult, overallSearchResult.musicSearchResult) && a(this.videoSearchResult, overallSearchResult.videoSearchResult) && a(this.type, overallSearchResult.type) && a(this.multiMatchMusicResult, overallSearchResult.multiMatchMusicResult)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "multiMatchMusicResult";
                }
                return "type";
            }
            return "videoSearchResult";
        }
        return "musicSearchResult";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public MultiMatchMusicResult getMultiMatchMusicResult() {
        return this.multiMatchMusicResult;
    }

    public MusicSearchResult getMusicSearchResult() {
        return this.musicSearchResult;
    }

    public SearchType getType() {
        return this.type;
    }

    public SearchVideoResult getVideoSearchResult() {
        return this.videoSearchResult;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.musicSearchResult, this.videoSearchResult, this.type, this.multiMatchMusicResult});
    }

    @Override // o.vu6
    public boolean isInitialized(OverallSearchResult overallSearchResult) {
        return true;
    }

    public String messageFullName() {
        return OverallSearchResult.class.getName();
    }

    public String messageName() {
        return OverallSearchResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setMultiMatchMusicResult(MultiMatchMusicResult multiMatchMusicResult) {
        this.multiMatchMusicResult = multiMatchMusicResult;
    }

    public void setMusicSearchResult(MusicSearchResult musicSearchResult) {
        this.musicSearchResult = musicSearchResult;
    }

    public void setType(SearchType searchType) {
        this.type = searchType;
    }

    public void setVideoSearchResult(SearchVideoResult searchVideoResult) {
        this.videoSearchResult = searchVideoResult;
    }

    public String toString() {
        return "OverallSearchResult{musicSearchResult=" + this.musicSearchResult + ", videoSearchResult=" + this.videoSearchResult + ", type=" + this.type + ", multiMatchMusicResult=" + this.multiMatchMusicResult + '}';
    }

    public Class<OverallSearchResult> typeClass() {
        return OverallSearchResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, OverallSearchResult overallSearchResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                overallSearchResult.musicSearchResult = (MusicSearchResult) pm3Var.c(overallSearchResult.musicSearchResult, MusicSearchResult.getSchema());
            } else if (b == 2) {
                overallSearchResult.videoSearchResult = (SearchVideoResult) pm3Var.c(overallSearchResult.videoSearchResult, SearchVideoResult.getSchema());
            } else if (b == 3) {
                overallSearchResult.type = SearchType.valueOf(pm3Var.readEnum());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                overallSearchResult.multiMatchMusicResult = (MultiMatchMusicResult) pm3Var.c(overallSearchResult.multiMatchMusicResult, MultiMatchMusicResult.getSchema());
            }
        }
    }

    @Override // o.vu6
    public OverallSearchResult newMessage() {
        return new OverallSearchResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, OverallSearchResult overallSearchResult) throws IOException {
        MusicSearchResult musicSearchResult = overallSearchResult.musicSearchResult;
        if (musicSearchResult != null) {
            xj5Var.d(1, musicSearchResult, MusicSearchResult.getSchema(), false);
        }
        SearchVideoResult searchVideoResult = overallSearchResult.videoSearchResult;
        if (searchVideoResult != null) {
            xj5Var.d(2, searchVideoResult, SearchVideoResult.getSchema(), false);
        }
        SearchType searchType = overallSearchResult.type;
        if (searchType != null) {
            xj5Var.c(3, searchType.number, false);
        }
        MultiMatchMusicResult multiMatchMusicResult = overallSearchResult.multiMatchMusicResult;
        if (multiMatchMusicResult != null) {
            xj5Var.d(4, multiMatchMusicResult, MultiMatchMusicResult.getSchema(), false);
        }
    }
}
