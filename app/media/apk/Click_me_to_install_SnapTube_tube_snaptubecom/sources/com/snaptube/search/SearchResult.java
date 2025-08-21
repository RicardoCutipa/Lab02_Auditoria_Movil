package com.snaptube.search;

import android.text.TextUtils;
import com.snaptube.premium.search.model.FilterData;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.premium.search.plugin.UnknownCard;
import com.wandoujia.em.common.proto.AlbumList2;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.HeroMix;
import com.wandoujia.em.common.proto.HorizontalList;
import com.wandoujia.em.common.proto.Mix;
import com.wandoujia.em.common.proto.PlayList;
import com.wandoujia.em.common.proto.PlaylistRichHeader;
import com.wandoujia.em.common.proto.ReelShelf;
import com.wandoujia.em.common.proto.RichHeader;
import com.wandoujia.em.common.proto.Shelf;
import com.wandoujia.em.common.proto.SingleHeroMix;
import com.wandoujia.em.common.proto.Video;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class SearchResult implements Serializable {
    public static final SearchResult EMPTY = new SearchResult();
    private String engineName;
    private List<Entity> entities;
    private int failContentsEntityCount;
    private String nextOffset;
    private HttpGetRequest redirectRequest;

    /* loaded from: classes4.dex */
    public static class Entity implements Serializable {
        public static final int TYPE_ALBUM_LIST = 6;
        public static final int TYPE_CHANNEL = 2;
        public static final int TYPE_FILTER_DATA = 12;
        public static final int TYPE_HERO_MIX = 7;
        public static final int TYPE_HORIZONTAL_LIST = 9;
        public static final int TYPE_MIX = 5;
        public static final int TYPE_PLAYLIST = 1;
        public static final int TYPE_PLAYLIST_HEADER = 10;
        public static final int TYPE_PLAYLIST_INFO = 13;
        public static final int TYPE_REEL_SHELF = 14;
        public static final int TYPE_RICH_HEADER = 8;
        public static final int TYPE_SHELF = 4;
        public static final int TYPE_SINGLE_HERO_MIX = 11;
        public static final int TYPE_UNKNOWN = 3;
        public static final int TYPE_VIDEO = 0;
        private final AlbumList2 albumList;
        private final Channel channel;
        private final FilterData filterData;
        private final HeroMix heroMix;
        private final HorizontalList horizontalList;
        private final Mix mix;
        private final PlayList playList;
        private final PlaylistInfo playlistInfo;
        private final PlaylistRichHeader playlistRichHeader;
        private final ReelShelf reelShelf;
        private final RichHeader richHeader;
        private final Shelf shelf;
        private final SingleHeroMix singleHeroMix;
        private final int type;
        private final UnknownCard unknownCard;
        private final Video video;

        /* loaded from: classes4.dex */
        public static class a {
            public int a;
            public Video b;
            public PlayList c;
            public Channel d;
            public Shelf e;
            public ReelShelf f;
            public Mix g;
            public AlbumList2 h;
            public HeroMix i;
            public RichHeader j;
            public HorizontalList k;
            public UnknownCard l;
            public PlaylistRichHeader m;
            public SingleHeroMix n;

            /* renamed from: o  reason: collision with root package name */
            public FilterData f486o;
            public PlaylistInfo p;

            public a a(AlbumList2 albumList2) {
                this.h = albumList2;
                this.a = 6;
                return this;
            }

            public Entity b() {
                return new Entity(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.f486o, this.p, this.l, this.f);
            }

            public a c(Channel channel) {
                this.d = channel;
                this.a = 2;
                return this;
            }

            public a d(FilterData filterData) {
                this.f486o = filterData;
                this.a = 12;
                return this;
            }

            public a e(HeroMix heroMix) {
                this.i = heroMix;
                this.a = 7;
                return this;
            }

            public a f(HorizontalList horizontalList) {
                this.k = horizontalList;
                this.a = 9;
                return this;
            }

            public a g(Mix mix) {
                this.g = mix;
                this.a = 5;
                return this;
            }

            public a h(PlayList playList) {
                this.c = playList;
                this.a = 1;
                return this;
            }

            public a i(PlaylistInfo playlistInfo) {
                this.p = playlistInfo;
                this.a = 13;
                return this;
            }

            public a j(PlaylistRichHeader playlistRichHeader) {
                this.m = playlistRichHeader;
                this.a = 10;
                return this;
            }

            public a k(ReelShelf reelShelf) {
                this.f = reelShelf;
                this.a = 14;
                return this;
            }

            public a l(RichHeader richHeader) {
                this.j = richHeader;
                this.a = 8;
                return this;
            }

            public a m(Shelf shelf) {
                this.e = shelf;
                this.a = 4;
                return this;
            }

            public a n(SingleHeroMix singleHeroMix) {
                this.n = singleHeroMix;
                this.a = 11;
                return this;
            }

            public a o(Video video) {
                this.b = video;
                this.a = 0;
                return this;
            }
        }

        public AlbumList2 getAlbumList() {
            return this.albumList;
        }

        public Channel getChannel() {
            return this.channel;
        }

        public FilterData getFilterData() {
            return this.filterData;
        }

        public HeroMix getHeroMix() {
            return this.heroMix;
        }

        public HorizontalList getHorizontalList() {
            return this.horizontalList;
        }

        public Mix getMix() {
            return this.mix;
        }

        public PlayList getPlayList() {
            return this.playList;
        }

        public PlaylistInfo getPlaylistInfo() {
            return this.playlistInfo;
        }

        public PlaylistRichHeader getPlaylistRichHeader() {
            return this.playlistRichHeader;
        }

        public ReelShelf getReelShelf() {
            return this.reelShelf;
        }

        public RichHeader getRichHeader() {
            return this.richHeader;
        }

        public Shelf getShelf() {
            return this.shelf;
        }

        public SingleHeroMix getSingleHeroMix() {
            return this.singleHeroMix;
        }

        public int getType() {
            return this.type;
        }

        public UnknownCard getUnknownCard() {
            return this.unknownCard;
        }

        public Video getVideo() {
            return this.video;
        }

        public boolean isAlumList() {
            if (this.type == 6) {
                return true;
            }
            return false;
        }

        public boolean isChannel() {
            if (this.type == 2) {
                return true;
            }
            return false;
        }

        public boolean isFilterData() {
            if (this.type == 12) {
                return true;
            }
            return false;
        }

        public boolean isHeroMix() {
            if (this.type == 7) {
                return true;
            }
            return false;
        }

        public boolean isHorizontalList() {
            if (this.type == 9) {
                return true;
            }
            return false;
        }

        public boolean isMix() {
            if (this.type == 5) {
                return true;
            }
            return false;
        }

        public boolean isPlaylist() {
            if (this.type == 1) {
                return true;
            }
            return false;
        }

        public boolean isPlaylistInfo() {
            if (this.type == 13) {
                return true;
            }
            return false;
        }

        public boolean isPlaylistRichHeader() {
            if (this.type == 10) {
                return true;
            }
            return false;
        }

        public boolean isReelShelf() {
            if (this.type == 14) {
                return true;
            }
            return false;
        }

        public boolean isRichHeader() {
            if (this.type == 8) {
                return true;
            }
            return false;
        }

        public boolean isShelf() {
            if (this.type == 4) {
                return true;
            }
            return false;
        }

        public boolean isSingleHeroMix() {
            if (this.type == 11) {
                return true;
            }
            return false;
        }

        public boolean isUnknownCard() {
            if (this.type == 3) {
                return true;
            }
            return false;
        }

        public boolean isVideo() {
            if (this.type == 0) {
                return true;
            }
            return false;
        }

        private Entity(int i, Video video, PlayList playList, Channel channel, Shelf shelf, Mix mix, AlbumList2 albumList2, HeroMix heroMix, RichHeader richHeader, HorizontalList horizontalList, PlaylistRichHeader playlistRichHeader, SingleHeroMix singleHeroMix, FilterData filterData, PlaylistInfo playlistInfo, UnknownCard unknownCard, ReelShelf reelShelf) {
            this.type = i;
            this.video = video;
            this.playList = playList;
            this.channel = channel;
            this.shelf = shelf;
            this.mix = mix;
            this.albumList = albumList2;
            this.heroMix = heroMix;
            this.richHeader = richHeader;
            this.horizontalList = horizontalList;
            this.playlistRichHeader = playlistRichHeader;
            this.singleHeroMix = singleHeroMix;
            this.filterData = filterData;
            this.playlistInfo = playlistInfo;
            this.unknownCard = unknownCard;
            this.reelShelf = reelShelf;
        }
    }

    /* loaded from: classes4.dex */
    public static class a {
        public List a;
        public String b;
        public HttpGetRequest c;
        public String d;
        public int e;

        public void f(Entity entity) {
            if (this.a == null) {
                this.a = new ArrayList();
            }
            this.a.add(entity);
        }

        public SearchResult g() {
            SearchResult searchResult = new SearchResult();
            searchResult.nextOffset = this.b;
            searchResult.entities = this.a;
            searchResult.redirectRequest = this.c;
            searchResult.engineName = this.d;
            searchResult.failContentsEntityCount = this.e;
            return searchResult;
        }

        public List h() {
            return this.a;
        }

        public boolean i() {
            return TextUtils.isEmpty(this.b);
        }

        public a j(String str) {
            this.d = str;
            return this;
        }

        public a k(List list) {
            this.a = list;
            return this;
        }

        public a l(int i) {
            this.e = i;
            return this;
        }

        public a m(String str) {
            this.b = str;
            return this;
        }

        public a n(HttpGetRequest httpGetRequest) {
            this.c = httpGetRequest;
            return this;
        }
    }

    public static Entity.a entityBuilder() {
        return new Entity.a();
    }

    public a buildUpon() {
        a aVar = new a();
        aVar.c = this.redirectRequest;
        aVar.a = this.entities;
        aVar.b = this.nextOffset;
        aVar.d = this.engineName;
        aVar.e = this.failContentsEntityCount;
        return aVar;
    }

    public String getEngineName() {
        return this.engineName;
    }

    public List<Entity> getEntities() {
        return this.entities;
    }

    public int getFailContentsEntityCount() {
        return this.failContentsEntityCount;
    }

    public String getNextOffset() {
        return this.nextOffset;
    }

    public HttpGetRequest getRedirectRequest() {
        return this.redirectRequest;
    }

    public boolean isResultEmpty() {
        List<Entity> list = this.entities;
        if (list != null && list.size() != 0) {
            return false;
        }
        return true;
    }
}
