package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.Author;
import com.snaptube.dataadapter.model.AuthorAbout;
import com.snaptube.dataadapter.model.AuthorDetail;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.CaptionTrack;
import com.snaptube.dataadapter.model.Comment;
import com.snaptube.dataadapter.model.CommentSection;
import com.snaptube.dataadapter.model.CommentThread;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.IconType;
import com.snaptube.dataadapter.model.Menu;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Playlist;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.dataadapter.model.Tab;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Tracking;
import com.snaptube.dataadapter.model.UserPlaylist;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.model.VideoWatchInfo;
import com.snaptube.dataadapter.model.WatchHistory;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.snaptube.dataadapter.youtube.Endpoints;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.mixed_list.data.youtube.PrimaryLinksWrapper;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import com.wandoujia.em.common.protomodel.Tab;
import com.wandoujia.em.common.protomodel.TabResponse;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class d79 implements p34 {
    public static final String d = "d79";
    public static Pattern e = null;
    public static boolean f = false;
    public IYouTubeDataAdapter a;
    public String b;
    public boolean c = true;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            List<Card> list;
            if (listPageResponse == null || (list = listPageResponse.card) == null || list.isEmpty()) {
                d79.this.B0();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class a0 implements Callable {
        public final /* synthetic */ String a;

        public a0(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMorePlaylists(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class b implements pu2 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                return d79.this.m0((PagedList) adapterResult.getData(), this.a);
            }
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class b0 implements pu2 {
        public final /* synthetic */ String a;

        public b0(String str) {
            this.a = str;
        }

        public final String a(NavigationEndpoint navigationEndpoint, String str) {
            String str2;
            switch (s0.b[navigationEndpoint.getType().ordinal()]) {
                case 1:
                case 2:
                    str2 = "/list/youtube/channel/featured";
                    break;
                case 3:
                case 4:
                    str2 = "/list/youtube/channel/videos";
                    break;
                case 5:
                case 6:
                    str2 = "/list/youtube/channel/playlists";
                    break;
                case 7:
                case 8:
                    str2 = "/list/youtube/channel/channels";
                    break;
                case 9:
                case 10:
                    str2 = "/list/youtube/channel/about";
                    break;
                default:
                    str2 = "/list/youtube/channel";
                    break;
            }
            Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath(str2).appendQueryParameter("url", d03.h(navigationEndpoint));
            Intent intent = new Intent();
            intent.setData(appendQueryParameter.build());
            return intent.getDataString();
        }

        @Override // o.pu2
        /* renamed from: b */
        public TabResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.h1(((AuthorDetail) adapterResult.getData()).getTabs())) {
                ArrayList arrayList = new ArrayList();
                for (Tab tab : ((AuthorDetail) adapterResult.getData()).getTabs()) {
                    if (!d79.P1(tab)) {
                        arrayList.add(new Tab.Builder().name(tab.getTitle()).selected(Boolean.valueOf(tab.isSelected())).action(a(tab.getEndpoint(), this.a)).build());
                        ProductionEnv.debugLog(d79.d, d79.I0("Tab title=%s", tab.getTitle()));
                    }
                }
                return new TabResponse.Builder().tab(arrayList).build();
            }
            return new TabResponse.Builder().build();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Callable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getHomeContents(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class c0 implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public c0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (Author author : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.A0(author)) {
                        arrayList.add(d79.this.M1(author, this.b));
                    }
                }
                return new ListPageResponse.Builder().card(arrayList).nextOffset(d79.t0(((PagedList) adapterResult.getData()).getContinuation())).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("listMoreChannels is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public d(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1(((Playlist) adapterResult.getData()).getVideos())) {
                ArrayList arrayList = new ArrayList();
                Playlist playlist = (Playlist) adapterResult.getData();
                ArrayList arrayList2 = new ArrayList();
                for (Video video : playlist.getVideos().getItems()) {
                    if (!d79.X0(video)) {
                        arrayList2.add(d79.r0(video, false, this.b, this.a, playlist.getTitle()));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(d79.J1(playlist, this.b, this.a));
                }
                arrayList.addAll(arrayList2);
                String t0 = d79.t0(((Playlist) adapterResult.getData()).getVideos().getContinuation());
                ProductionEnv.debugLog(d79.d, d79.I0("Playlist title=%s, url=%s, size=%d, nextOffset=%s", playlist.getTitle(), this.a, Integer.valueOf(arrayList2.size()), t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).clear(Boolean.FALSE).build();
            }
            ProductionEnv.toastExceptionForDebugging(new IllegalArgumentException(d79.I0("Playlist is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class d0 implements Callable {
        public final /* synthetic */ String a;

        public d0(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getAuthorDetail(NavigationEndpoint.builder().url(this.a).type(PageType.CHANNEL).build());
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Callable {
        public final /* synthetic */ String a;

        public e(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            NavigationEndpoint build = NavigationEndpoint.builder().url(this.a).type(PageType.PLAYLIST).build();
            if (YtbUtil.isMusicUrl(this.a)) {
                return d79.this.a.getMusicPlaylist(build);
            }
            return d79.this.a.getPlaylist(build);
        }
    }

    /* loaded from: classes3.dex */
    public class e0 implements pu2 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;

        public e0(boolean z, String str) {
            this.a = z;
            this.b = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            List<Card> list;
            if (!d79.U(adapterResult) && !d79.h1(((AuthorDetail) adapterResult.getData()).getTabs())) {
                ArrayList arrayList = new ArrayList();
                if (this.a && ((AuthorDetail) adapterResult.getData()).getAuthor() != null) {
                    arrayList.add(d79.O1(1191, ((AuthorDetail) adapterResult.getData()).getAuthor(), ""));
                }
                String str = null;
                for (com.snaptube.dataadapter.model.Tab tab : ((AuthorDetail) adapterResult.getData()).getTabs()) {
                    if (!d79.P1(tab) && !d79.h1(tab.getContents())) {
                        for (ContentCollection contentCollection : tab.getContents()) {
                            if (contentCollection.getContinuation() != null) {
                                str = d79.t0(contentCollection.getContinuation());
                                ProductionEnv.debugLog(d79.d, d79.I0("Tab=%s, nextOffset=%s", tab.getTitle(), str));
                            }
                            if (!d79.C0(contentCollection)) {
                                switch (s0.a[contentCollection.getType().ordinal()]) {
                                    case 1:
                                        if (b(tab.getEndpoint())) {
                                            Card W1 = d79.this.W1(contentCollection, this.b);
                                            if (W1 != null) {
                                                list = W1.subcard;
                                            } else {
                                                list = null;
                                            }
                                            d79.W(arrayList, list);
                                            break;
                                        } else {
                                            d79.W(arrayList, z89.d("phoenix.intent.action.video.list_expand", 4, d79.X1(contentCollection, this.b)));
                                            break;
                                        }
                                    case 2:
                                        d79.W(arrayList, z89.d("phoenix.intent.action.channel.list_expand", 4, d79.this.z0(contentCollection, this.b)));
                                        break;
                                    case 3:
                                    case 4:
                                    case 7:
                                        d79.W(arrayList, z89.d("phoenix.intent.action.playlist.list_expand", 4, d79.this.I1(contentCollection, this.b)));
                                        break;
                                    case 5:
                                        d79.V(arrayList, ra9.a(contentCollection, this.b));
                                        break;
                                    case 6:
                                        d79.V(arrayList, d79.this.F0(contentCollection, this.b));
                                        break;
                                    case 8:
                                        d79.V(arrayList, d79.this.y0((AuthorDetail) adapterResult.getData(), this.b));
                                        d79.V(arrayList, d79.this.x0(contentCollection, this.b));
                                        break;
                                    default:
                                        ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("Unsupported Content Type=%s", contentCollection.getType())));
                                        break;
                                }
                            }
                        }
                    }
                }
                return new ListPageResponse.Builder().card(arrayList).nextOffset(str).clear(Boolean.FALSE).build();
            }
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }

        public final boolean b(NavigationEndpoint navigationEndpoint) {
            if (navigationEndpoint.getType() != PageType.CHANNEL_VIDEOS && navigationEndpoint.getType() != PageType.USER_VIDEOS) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public class f implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public f(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1(((VideoWatchInfo) adapterResult.getData()).getRecommends())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(d79.b2(adapterResult, this.b));
                arrayList.add(ei0.v(1023, null, ei0.s(20005, GlobalConfig.getAppContext().getString(R$string.up_next))));
                return d79.this.v0(((VideoWatchInfo) adapterResult.getData()).getRecommends(), arrayList, zo8.a.c(this.b));
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("Watch info is empty, id=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class f0 implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public f0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            if ("youtube_channel_home".equals(this.a)) {
                return d79.this.a.getMusicChannel(d79.G1(this.b));
            }
            return d79.this.a.getAuthorDetail(d79.G1(this.b));
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public g(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            NavigationEndpoint watch;
            if (TextUtils.isEmpty(this.a)) {
                watch = Endpoints.watch(this.b);
            } else {
                watch = Endpoints.watch(this.b, this.a);
            }
            return d79.this.a.getWatchInfo(watch);
        }
    }

    /* loaded from: classes3.dex */
    public class g0 implements pu2 {
        public g0() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (d79.U(adapterResult) || d79.h1((List) adapterResult.getData())) {
                return d79.this.k0();
            }
            List list = (List) adapterResult.getData();
            List contents = ((ContentCollection) list.get(0)).getContents(Author.class);
            if (d79.h1(contents)) {
                return d79.this.k0();
            }
            ArrayList arrayList = new ArrayList();
            d79.V(arrayList, d79.this.N1(contents, "youtube_channels_top"));
            if (list.size() > 1) {
                for (int i = 1; i < list.size(); i++) {
                    d79.W(arrayList, z89.d("phoenix.intent.action.channel.list_expand", 4, d79.E0((ContentCollection) list.get(i), "youtube_channels_feed")));
                }
            }
            return new ListPageResponse.Builder().card(arrayList).clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class h implements pu2 {
        public h() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(Map map) {
            return new ListPageResponse.Builder().recommendExtra(map).build();
        }
    }

    /* loaded from: classes3.dex */
    public class h0 implements Callable {
        public h0() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getChannelsFeed();
        }
    }

    /* loaded from: classes3.dex */
    public class i implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public i(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Map call() {
            NavigationEndpoint watch;
            if (TextUtils.isEmpty(this.a)) {
                watch = Endpoints.watch(this.b);
            } else {
                watch = Endpoints.watch(this.b, this.a);
            }
            return d79.this.a.getRecommendDetail(watch);
        }
    }

    /* loaded from: classes3.dex */
    public class i0 implements pu2 {
        public final /* synthetic */ String a;

        public i0(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1(((Playlist) adapterResult.getData()).getVideos())) {
                ArrayList arrayList = new ArrayList();
                String url = Endpoints.playlist("WL").getUrl();
                Playlist playlist = (Playlist) adapterResult.getData();
                for (Video video : ((Playlist) adapterResult.getData()).getVideos().getItems()) {
                    if (!d79.X0(video)) {
                        arrayList.add(d79.r0(video, true, this.a, url, playlist.getTitle()));
                    }
                }
                if (!arrayList.isEmpty()) {
                    arrayList.add(0, d79.J1(playlist, this.a, url));
                }
                String t0 = d79.t0(((Playlist) adapterResult.getData()).getVideos().getContinuation());
                ProductionEnv.debugLog(d79.d, d79.I0("trending nextOffset=%s", t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).build();
            }
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class j implements pu2 {
        public j() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                return new ListPageResponse.Builder().nextOffset(d79.t0(((PagedList) adapterResult.getData()).getContinuation())).card(d79.this.d0((PagedList) adapterResult.getData())).build();
            }
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class j0 implements Callable {
        public j0() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getWatchLater();
        }
    }

    /* loaded from: classes3.dex */
    public class k implements Callable {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getCommentReplies(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class k0 implements pu2 {
        public k0() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(ListPageResponse listPageResponse) {
            ArrayList arrayList = new ArrayList();
            for (Card card : listPageResponse.card) {
                if (card.cardId.intValue() != 1185 && card.cardId.intValue() != 1186) {
                    arrayList.add(card.newBuilder().cardId(15).build());
                }
            }
            return listPageResponse.newBuilder().card(arrayList).build();
        }
    }

    /* loaded from: classes3.dex */
    public class l implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public l(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(PagedList pagedList) {
            if (!d79.E1(pagedList)) {
                return d79.this.m0(pagedList, this.b);
            }
            ProductionEnv.debugLog(d79.d, d79.I0("Subscription Video list is empty, url=%s, AdapterResult=%s", this.a, d03.h(pagedList)));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class l0 implements pu2 {
        public final /* synthetic */ String a;

        public l0(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (d79.U(adapterResult)) {
                return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<Button> buttons = ((WatchHistory) adapterResult.getData()).getButtons();
            if (!ru0.c(buttons)) {
                arrayList.add(ei0.v(1185, null, ei0.s(20056, d79.T1(buttons))));
            }
            for (Video video : ((WatchHistory) adapterResult.getData()).getVideoList().getItems()) {
                if (!d79.X0(video)) {
                    arrayList2.add(d79.U1(video, this.a));
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2.add(ei0.v(1186, null, new CardAnnotation[0]));
            } else {
                arrayList.add(d79.this.l0(arrayList2, this.a));
            }
            arrayList.addAll(arrayList2);
            String t0 = d79.t0(((WatchHistory) adapterResult.getData()).getVideoList().getContinuation());
            ProductionEnv.debugLog(d79.d, d79.I0("trending nextOffset=%s", t0));
            return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).build();
        }
    }

    /* loaded from: classes3.dex */
    public class m implements Callable {
        public m() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public PagedList call() {
            return d79.this.a.getSubscriptionVideosV2();
        }
    }

    /* loaded from: classes3.dex */
    public class m0 implements Callable {
        public m0() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getWatchHistoryWithActions();
        }
    }

    /* loaded from: classes3.dex */
    public class n implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public n(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            String t0;
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (Video video : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.X0(video)) {
                        arrayList.add(d79.Z(video, this.b, true));
                    }
                }
                if (!arrayList.isEmpty()) {
                    t0 = d79.t0(((PagedList) adapterResult.getData()).getContinuation());
                } else {
                    t0 = null;
                }
                ProductionEnv.debugLog(d79.d, d79.I0("NextPage of Subscription Video list, url=%s, size=%d, nextOffset=%s", this.a, Integer.valueOf(arrayList.size()), t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("Subscription Video list is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class n0 implements Callable {
        public final /* synthetic */ String a;

        public n0(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMoreChannels(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class o implements Callable {
        public final /* synthetic */ String a;

        public o(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMoreVideos(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class o0 implements pu2 {
        public o0() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (d79.U(adapterResult)) {
                return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
            }
            CommentSection commentSection = (CommentSection) adapterResult.getData();
            ArrayList arrayList = new ArrayList();
            Card e0 = d79.this.e0(commentSection);
            if (e0 != null) {
                arrayList.add(e0);
            }
            arrayList.addAll(d79.this.i0(commentSection.getThreads()));
            return new ListPageResponse.Builder().nextOffset(d79.t0(commentSection.getThreads().getContinuation())).card(arrayList).build();
        }
    }

    /* loaded from: classes3.dex */
    public class p implements pu2 {
        public p() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (Author author : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.A0(author)) {
                        arrayList.add(d79.O1(1189, author, "youtube_subscription_author_page"));
                    }
                }
                return new ListPageResponse.Builder().card(arrayList).nextOffset(d79.t0(((PagedList) adapterResult.getData()).getContinuation())).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("subscription is empty, AdapterResult=%s", d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class p0 implements Callable {
        public final /* synthetic */ Continuation a;

        public p0(Continuation continuation) {
            this.a = continuation;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getCommentSection(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class q implements Callable {
        public q() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getSubscriptions();
        }
    }

    /* loaded from: classes3.dex */
    public class q0 implements pu2 {
        public q0() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (d79.U(adapterResult)) {
                return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
            }
            return new ListPageResponse.Builder().nextOffset(d79.t0(((PagedList) adapterResult.getData()).getContinuation())).card(d79.this.i0((PagedList) adapterResult.getData())).build();
        }
    }

    /* loaded from: classes3.dex */
    public class r implements pu2 {
        public r() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (Author author : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.A0(author)) {
                        arrayList.add(d79.O1(1189, author, "youtube_subscription_author_page"));
                    }
                }
                return new ListPageResponse.Builder().card(arrayList).nextOffset(d79.t0(((PagedList) adapterResult.getData()).getContinuation())).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("subscription is empty, AdapterResult=%s", d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class r0 implements Callable {
        public final /* synthetic */ Continuation a;

        public r0(Continuation continuation) {
            this.a = continuation;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getCommentThreads(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class s implements Callable {
        public final /* synthetic */ String a;

        public s(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMoreAuthors(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class s0 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PageType.values().length];
            b = iArr;
            try {
                iArr[PageType.CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[PageType.USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[PageType.CHANNEL_VIDEOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[PageType.USER_VIDEOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[PageType.CHANNEL_PLAYLISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[PageType.USER_PLAYLISTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[PageType.CHANNEL_CHANNELS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[PageType.USER_CHANNELS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[PageType.CHANNEL_ABOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[PageType.USER_ABOUT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[PageType.PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[PageType.TRENDING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[PageType.HISTORY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[PageType.WATCH_VIDEOS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[PageType.WATCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr2 = new int[ContentCollection.ContentType.values().length];
            a = iArr2;
            try {
                iArr2[ContentCollection.ContentType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[ContentCollection.ContentType.CHANNEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[ContentCollection.ContentType.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[ContentCollection.ContentType.PLAYLIST_MIX.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[ContentCollection.ContentType.SHORTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[ContentCollection.ContentType.PLAYER.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[ContentCollection.ContentType.PLAYLIST_RADIO.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[ContentCollection.ContentType.ABOUT_METADATA.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public class t implements pu2 {
        public t() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (Author author : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.A0(author)) {
                        arrayList.add(d79.O1(1188, author, "download_sub"));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.size() > 0) {
                    arrayList2.add(ei0.x().w(1187).B(arrayList).k());
                }
                return new ListPageResponse.Builder().card(arrayList2).clear(Boolean.FALSE).build();
            }
            ProductionEnv.debugLog(d79.d, d79.I0("subscription is empty, AdapterResult=%s", d03.h(adapterResult)));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class t0 implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public t0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.K1((Playlist) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                Playlist playlist = (Playlist) adapterResult.getData();
                ArrayList arrayList2 = new ArrayList();
                for (Video video : playlist.getVideos().getItems()) {
                    if (!d79.X0(video)) {
                        arrayList2.add(d79.V0(video, false, this.b, video.getNavigationEndpoint().getUrl(), playlist.getTitle()));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.add(d79.J1(playlist, this.b, this.a));
                }
                arrayList.addAll(arrayList2);
                return new ListPageResponse.Builder().card(arrayList).nextOffset(d79.t0(((Playlist) adapterResult.getData()).getVideos().getContinuation())).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("Mixlist is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class u implements Callable {
        public u() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getSubscriptions();
        }
    }

    /* loaded from: classes3.dex */
    public class u0 implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public u0(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMixList(this.a, d79.F1(this.b));
        }
    }

    /* loaded from: classes3.dex */
    public class v implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ r99 c;

        public v(String str, String str2, r99 r99Var) {
            this.a = str;
            this.b = str2;
            this.c = r99Var;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            List<Card> list;
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                Card V1 = d79.this.V1(adapterResult, this.b, this.c);
                if (V1 != null && (list = V1.subcard) != null && list.size() > 0) {
                    arrayList.addAll(V1.subcard);
                }
                String t0 = d79.t0(((PagedList) adapterResult.getData()).getContinuation());
                ProductionEnv.debugLog(d79.d, d79.I0("NextPage of Playlist, url=%s, size=%d, nextOffset=%s", this.a, Integer.valueOf(arrayList.size()), t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).clear(Boolean.FALSE).build();
            }
            ProductionEnv.toastExceptionForDebugging(new IllegalArgumentException(d79.I0("Playlist is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class v0 implements pu2 {
        public final /* synthetic */ String a;

        public v0(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                for (ContentCollection contentCollection : ((PagedList) adapterResult.getData()).getItems()) {
                    if (!d79.C0(contentCollection) && contentCollection.getType() == ContentCollection.ContentType.VIDEO) {
                        for (Video video : contentCollection.getContents(Video.class)) {
                            if (!d79.X0(video)) {
                                arrayList.add(d79.Z(video, this.a, true));
                            }
                        }
                    }
                }
                String t0 = d79.t0(((PagedList) adapterResult.getData()).getContinuation());
                ProductionEnv.debugLog(d79.d, d79.I0("trending nextOffset=%s", t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).build();
            }
            return new ListPageResponse.Builder().build();
        }
    }

    /* loaded from: classes3.dex */
    public class w implements Callable {
        public final /* synthetic */ String a;

        public w(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMoreVideos(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class w0 implements Callable {
        public final /* synthetic */ String a;

        public w0(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getTrending(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class x implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public x(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                return d79.this.v0((PagedList) adapterResult.getData(), new ArrayList(), this.b);
            }
            ProductionEnv.toastExceptionForDebugging(new IllegalArgumentException(d79.I0("Playlist is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    /* loaded from: classes3.dex */
    public class x0 implements w3 {
        public x0() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            d79.this.B0();
        }
    }

    /* loaded from: classes3.dex */
    public class y implements Callable {
        public final /* synthetic */ String a;

        public y(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AdapterResult call() {
            return d79.this.a.getMoreRecommendedVideos(d79.F1(this.a));
        }
    }

    /* loaded from: classes3.dex */
    public class z implements pu2 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public z(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(AdapterResult adapterResult) {
            if (!d79.U(adapterResult) && !d79.E1((PagedList) adapterResult.getData())) {
                ArrayList arrayList = new ArrayList();
                d79.W(arrayList, z89.d("phoenix.intent.action.playlist.list_expand", 4, d79.this.H1(adapterResult, this.b)));
                String t0 = d79.t0(((PagedList) adapterResult.getData()).getContinuation());
                ProductionEnv.debugLog(d79.d, d79.I0("NextPage of Channel's Playlists, url=%s, size=%d, nextOffset=%s", this.a, Integer.valueOf(arrayList.size()), t0));
                return new ListPageResponse.Builder().card(arrayList).nextOffset(t0).clear(Boolean.FALSE).build();
            }
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(d79.I0("Channel's Playlists is empty, url=%s, AdapterResult=%s", this.a, d03.h(adapterResult))));
            return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
        }
    }

    public d79(IYouTubeDataAdapter iYouTubeDataAdapter, String str) {
        this.a = iYouTubeDataAdapter;
        this.b = str;
        L1();
    }

    public static boolean A0(Author author) {
        if (author != null && !D0(author.getNavigationEndpoint())) {
            return false;
        }
        return true;
    }

    public static int B1(ContentCollection.ContentType contentType) {
        if (contentType == ContentCollection.ContentType.PLAYLIST_RADIO) {
            return 1205;
        }
        if (contentType == ContentCollection.ContentType.PLAYLIST_MIX) {
            return 1206;
        }
        return 1203;
    }

    public static boolean C0(ContentCollection contentCollection) {
        if (contentCollection != null && contentCollection.getContents(Object.class) != null && !contentCollection.getContents(Object.class).isEmpty() && contentCollection.getType() != null) {
            return false;
        }
        return true;
    }

    public static boolean C1(Playlist playlist) {
        return MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(M0(playlist.getTotalVideosText()));
    }

    public static boolean D0(NavigationEndpoint navigationEndpoint) {
        if (navigationEndpoint != null && !TextUtils.isEmpty(navigationEndpoint.getUrl()) && navigationEndpoint.getType() != PageType.UNKNOWN) {
            return false;
        }
        return true;
    }

    public static ei0 D1(Video video, String str, String str2, String str3) {
        String str4;
        String str5;
        NavigationEndpoint navigationEndpoint;
        String url = video.getNavigationEndpoint().getUrl();
        String title = video.getTitle();
        String durationText = video.getDurationText();
        String viewsTextShort = video.getViewsTextShort();
        String viewsTextLong = video.getViewsTextLong();
        String H0 = H0(video.getThumbnails());
        String H02 = H0(video.getRichThumbnails());
        Author author = video.getAuthor();
        if (author != null) {
            str4 = author.getName();
            navigationEndpoint = author.getNavigationEndpoint();
            str5 = H0(author.getAvatar());
        } else {
            str4 = null;
            str5 = null;
            navigationEndpoint = null;
        }
        Intent Z1 = Z1(video, str2, str3, str);
        Intent a2 = a2(navigationEndpoint, str, str4);
        if (TextUtils.isEmpty(viewsTextShort)) {
            viewsTextShort = viewsTextLong;
        }
        ProductionEnv.debugLog(d, I0("Video title=%s, url=%s", title, url));
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(durationText)) {
            arrayList.add(durationText);
        }
        if (!TextUtils.isEmpty(viewsTextShort)) {
            arrayList.add(viewsTextShort);
        }
        return ei0.x().w(1174).a(W0(Z1)).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, title).g(20002, H0).g(20058, video.getVideoId()).g(20057, H02).g(20023, str5).g(20036, viewsTextShort).g(20004, durationText).e(20044, 1).g(20050, hb9.k(url)).g(20046, P0(video)).f(20102, e08.B(viewsTextShort, 0L)).g(20131, str4).g(20037, a79.a(" · \u200f", arrayList)).d(20009, str4, W0(a2));
    }

    public static Card E0(ContentCollection contentCollection, String str) {
        List<Author> contents = contentCollection.getContents(Author.class);
        ArrayList arrayList = new ArrayList();
        for (Author author : contents) {
            String W0 = W0(a2(author.getNavigationEndpoint(), str, author.getName()));
            arrayList.add(ei0.x().w(1179).a(W0).g(20026, H0(author.getAvatar())).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName()).g(20008, author.getTotalSubscribersText()).g(30008, W0).g(20002, H0(author.getAvatar())).k());
        }
        return ei0.x().w(2022).B(arrayList).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, contentCollection.getTitle()).k();
    }

    public static boolean E1(PagedList pagedList) {
        if (pagedList != null && pagedList.getItems() != null && !pagedList.getItems().isEmpty()) {
            return false;
        }
        return true;
    }

    public static Continuation F1(String str) {
        return (Continuation) d03.b(str, Continuation.class);
    }

    public static String G0(List list) {
        if (S1(list)) {
            return ((Thumbnail) list.get(0)).getUrl();
        }
        return null;
    }

    public static NavigationEndpoint G1(String str) {
        return (NavigationEndpoint) d03.b(str, NavigationEndpoint.class);
    }

    public static String H0(List list) {
        if (!S1(list)) {
            return null;
        }
        Iterator it2 = list.iterator();
        Thumbnail thumbnail = null;
        while (it2.hasNext()) {
            Thumbnail thumbnail2 = (Thumbnail) it2.next();
            if (!R1(thumbnail2)) {
                if (thumbnail == null) {
                    thumbnail = thumbnail2;
                }
                if (thumbnail2.getWidth() > thumbnail.getWidth()) {
                    thumbnail = thumbnail2;
                }
            }
        }
        if (thumbnail == null) {
            return null;
        }
        return thumbnail.getUrl();
    }

    public static String I0(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Object J0(String str, Type type) {
        return d03.c(str, type);
    }

    public static Card J1(Playlist playlist, String str, String str2) {
        String str3;
        String str4;
        String name;
        String O0 = O0(playlist);
        if (mw5.b(str2, str)) {
            str3 = j0(str2, playlist.getTitle(), playlist.getTotalVideos(), str);
        } else {
            str3 = null;
        }
        if (mw5.c(str2)) {
            str4 = W0(mw5.a(str2, playlist.getTitle(), str, playlist.getTotalVideos()));
        } else {
            str4 = null;
        }
        Author author = playlist.getAuthor();
        if (author == null) {
            name = "Youtube";
        } else {
            name = author.getName();
        }
        String totalViewsText = playlist.getTotalViewsText();
        if (TextUtils.isEmpty(totalViewsText)) {
            totalViewsText = playlist.getUpdateTime();
        }
        return ei0.v(1175, null, ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, playlist.getTitle()), ei0.s(20002, O0), ei0.o(10, R$drawable.ic_playlist_video), ei0.s(20024, name), ei0.s(20037, totalViewsText), ei0.s(20039, playlist.getTotalVideosText()), ei0.o(20047, playlist.getTotalVideos()), ei0.m(30008, str4), ei0.m(30006, str3), ei0.m(30009, N0(playlist, str2, str)));
    }

    public static boolean K0() {
        return f;
    }

    public static boolean K1(Playlist playlist) {
        if (playlist != null && !D0(playlist.getDetailEndpoint())) {
            return false;
        }
        return true;
    }

    public static String L0(List list) {
        String str = "";
        if (S1(list)) {
            Iterator it2 = list.iterator();
            long j2 = -1;
            while (it2.hasNext()) {
                Thumbnail thumbnail = (Thumbnail) it2.next();
                long width = thumbnail.getWidth() * thumbnail.getHeight();
                if (width >= j2) {
                    str = thumbnail.getUrl();
                    j2 = width;
                }
            }
        }
        return str;
    }

    public static String M0(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (e == null) {
            e = Pattern.compile("[0-9]+");
        }
        Matcher matcher = e.matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return str;
    }

    public static String N0(Playlist playlist, String str, String str2) {
        if (playlist.getVideos() != null && playlist.getVideos().getItems() != null) {
            for (Video video : playlist.getVideos().getItems()) {
                if (!X0(video)) {
                    return W0(Z1(video, str, playlist.getTitle(), str2));
                }
            }
        }
        return null;
    }

    public static String O0(Playlist playlist) {
        if (E1(playlist.getVideos())) {
            return null;
        }
        return H0(playlist.getVideos().getItems().get(0).getThumbnails());
    }

    public static Card O1(int i2, Author author, String str) {
        String str2;
        String L0 = L0(author.getAvatar());
        String H0 = H0(author.getBanner());
        String str3 = null;
        if (author.getNavigationEndpoint() != null) {
            str2 = author.getNavigationEndpoint().getUrl();
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str)) {
            str3 = W0(a2(author.getNavigationEndpoint(), str, author.getName()));
        }
        return ei0.v(i2, str3, ei0.s(20026, L0), ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName()), ei0.s(20024, author.getName()), ei0.s(20059, str2), ei0.s(20060, H0), ei0.s(20008, author.getTotalSubscribersText()), ei0.o(20040, author.isSubscribed() ? 1 : 0), ei0.s(20055, T1(author.getSubscribeButton())));
    }

    public static String P0(Video video) {
        LinkedList linkedList = new LinkedList();
        if (video.getOverlayButtons() != null) {
            for (Button button : video.getOverlayButtons()) {
                ServiceEndpoint defaultServiceEndpoint = button.getDefaultServiceEndpoint();
                ServiceEndpoint toggledServiceEndpoint = button.getToggledServiceEndpoint();
                if (defaultServiceEndpoint != null) {
                    linkedList.add(defaultServiceEndpoint);
                }
                if (toggledServiceEndpoint != null) {
                    linkedList.add(toggledServiceEndpoint);
                }
            }
        }
        if (video.getMenus() != null) {
            for (Menu menu : video.getMenus()) {
                ServiceEndpoint serviceEndpoint = menu.getServiceEndpoint();
                if (serviceEndpoint != null) {
                    linkedList.add(serviceEndpoint);
                }
            }
        }
        if (video.getTopLevelButtons() != null) {
            for (Button button2 : video.getTopLevelButtons()) {
                ServiceEndpoint defaultServiceEndpoint2 = button2.getDefaultServiceEndpoint();
                if (defaultServiceEndpoint2 != null) {
                    linkedList.add(defaultServiceEndpoint2);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            return d03.h(linkedList);
        }
        return null;
    }

    public static boolean P1(com.snaptube.dataadapter.model.Tab tab) {
        if (tab != null && !TextUtils.isEmpty(tab.getTitle()) && !D0(tab.getEndpoint())) {
            return false;
        }
        return true;
    }

    public static Thumbnail Q0(Video video) {
        ReelWatchEndpoint reelWatchEndpoint;
        NavigationEndpoint navigationEndpoint = video.getNavigationEndpoint();
        if (navigationEndpoint == null || (reelWatchEndpoint = navigationEndpoint.getReelWatchEndpoint()) == null || ru0.c(reelWatchEndpoint.getThumbnails())) {
            return null;
        }
        return reelWatchEndpoint.getThumbnails().get(0);
    }

    public static boolean R1(Thumbnail thumbnail) {
        if (thumbnail != null && !TextUtils.isEmpty(thumbnail.getUrl())) {
            return false;
        }
        return true;
    }

    public static Card S(List list, String str, int i2, NavigationEndpoint navigationEndpoint, String str2) {
        return T(list, str, i2, navigationEndpoint, str2, null);
    }

    public static Card S0(Playlist playlist, String str) {
        return U0(playlist, str, 1203, ContentCollection.ContentType.PLAYLIST);
    }

    public static boolean S1(List list) {
        if (list == null || list.isEmpty() || list.get(0) == null || TextUtils.isEmpty(((Thumbnail) list.get(0)).getUrl())) {
            return false;
        }
        return true;
    }

    public static Card T(List list, String str, int i2, NavigationEndpoint navigationEndpoint, String str2, r99 r99Var) {
        String str3;
        String str4 = null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (r99Var == null) {
            str3 = null;
        } else {
            str3 = r99Var.a;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Video video = (Video) it2.next();
            if (!X0(video)) {
                arrayList.add(r0(video, false, str, str3, null));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (navigationEndpoint != null) {
            str4 = navigationEndpoint.getUrl();
        }
        String W0 = W0(a2(navigationEndpoint, str, str2));
        ProductionEnv.debugLog(d, I0("Video Collection title=%s, size=%d, url=%s", str2, Integer.valueOf(arrayList.size()), str4));
        return ei0.x().w(Integer.valueOf(i2)).a(W0).B(arrayList).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, str2).b(20012, R$string.view_all, W0).k();
    }

    public static Card T0(Playlist playlist, String str, ContentCollection.ContentType contentType) {
        return U0(playlist, str, B1(contentType), contentType);
    }

    public static String T1(Object obj) {
        if (obj != null) {
            return d03.h(obj);
        }
        return "";
    }

    public static boolean U(AdapterResult adapterResult) {
        if (adapterResult != null && adapterResult.getData() != null) {
            return false;
        }
        return true;
    }

    public static Card U0(Playlist playlist, String str, int i2, ContentCollection.ContentType contentType) {
        String videoCountShortText;
        int i3;
        String str2;
        String updateTime;
        String url;
        Intent intent;
        playlist.getShareUrl();
        String title = playlist.getTitle();
        int totalVideos = playlist.getTotalVideos();
        if (totalVideos != 0) {
            videoCountShortText = String.valueOf(totalVideos);
        } else {
            videoCountShortText = playlist.getVideoCountShortText();
        }
        if (TextUtils.isEmpty(videoCountShortText)) {
            videoCountShortText = playlist.getTotalVideosText();
        }
        ContentCollection.ContentType contentType2 = ContentCollection.ContentType.PLAYLIST_RADIO;
        if (contentType == contentType2) {
            videoCountShortText = playlist.getTotalVideosText();
        }
        ContentCollection.ContentType contentType3 = ContentCollection.ContentType.PLAYLIST_MIX;
        if (contentType == contentType3) {
            i3 = com.snaptube.premium.base.ui.R$drawable.ic_youtube_mix;
        } else {
            i3 = R$drawable.ic_playlist_video;
        }
        String H0 = H0(playlist.getThumbnails());
        Author author = playlist.getAuthor();
        if (author != null) {
            str2 = author.getName();
        } else {
            str2 = null;
        }
        if (contentType == contentType2) {
            updateTime = playlist.getDescription();
        } else {
            updateTime = playlist.getUpdateTime();
        }
        if (contentType != contentType3 && contentType != contentType2) {
            intent = a2(playlist.getDetailEndpoint(), str, title);
            url = playlist.getDetailEndpoint().getUrl();
        } else {
            NavigationEndpoint playAllEndpoint = playlist.getPlayAllEndpoint();
            Intent w02 = w0(playAllEndpoint.getUrl(), title, playAllEndpoint.getVideoId(), str, null);
            w02.putExtra("playlistUrl", playAllEndpoint.getUrl());
            w02.putExtra(IntentUtil.COVER_URL, H0);
            url = playAllEndpoint.getUrl();
            intent = w02;
        }
        ProductionEnv.debugLog(d, I0("Playlist title=%s, url=%s", title, url));
        ei0 g2 = ei0.x().w(Integer.valueOf(i2)).a(W0(intent)).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, title).g(20002, H0).g(20036, videoCountShortText).g(20037, updateTime).e(10, i3).g(20024, str2);
        if (ah5.b()) {
            g2.c(30006, j0(url, title, totalVideos, str));
        }
        if (contentType == ContentCollection.ContentType.PLAYLIST) {
            g2.g(20038, playlist.getTotalVideosText());
        }
        return g2.k();
    }

    public static Card U1(Video video, String str) {
        return D1(video, str, null, null).w(1204).k();
    }

    public static void V(List list, Card card) {
        if (list != null && card != null) {
            list.add(card);
        }
    }

    public static Card V0(Video video, boolean z2, String str, String str2, String str3) {
        int i2;
        ei0 D1 = D1(video, str, str2, str3);
        if (z2) {
            i2 = 1204;
        } else {
            i2 = 1174;
        }
        return D1.w(Integer.valueOf(i2)).e(20045, 1).k();
    }

    public static void W(List list, List list2) {
        if (list != null && !ru0.c(list2)) {
            list.addAll(list2);
        }
    }

    public static String W0(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toUri(1);
    }

    public static boolean X0(Video video) {
        if (Y1(video)) {
            return true;
        }
        return video.isLive();
    }

    public static Card X1(ContentCollection contentCollection, String str) {
        return S(contentCollection.getContents(Video.class), str, 2020, contentCollection.getNavigationEndpoint(), contentCollection.getTitle());
    }

    public static Card Y(Video video, String str) {
        return a0(video, str, false, false);
    }

    public static boolean Y1(Video video) {
        if (video != null && !TextUtils.isEmpty(video.getVideoId()) && !TextUtils.isEmpty(video.getNavigationEndpoint().getUrl())) {
            return false;
        }
        return true;
    }

    public static Card Z(Video video, String str, boolean z2) {
        return a0(video, str, z2, false);
    }

    public static /* synthetic */ ListPageResponse Z0(String str, AdapterResult adapterResult) {
        if (!U(adapterResult) && !E1(((UserPlaylist) adapterResult.getData()).getPlaylists())) {
            ArrayList arrayList = new ArrayList();
            for (Playlist playlist : ((UserPlaylist) adapterResult.getData()).getPlaylists().getItems()) {
                if (!K1(playlist) && !C1(playlist)) {
                    arrayList.add(S0(playlist, str));
                }
            }
            return new ListPageResponse.Builder().card(arrayList).nextOffset(null).clear(Boolean.FALSE).build();
        }
        return new ListPageResponse.Builder().clear(Boolean.FALSE).build();
    }

    public static Intent Z1(Video video, String str, String str2, String str3) {
        String url;
        String videoId = video.getVideoId();
        String url2 = video.getNavigationEndpoint().getUrl();
        String title = video.getTitle();
        Thumbnail Q0 = Q0(video);
        Intent w02 = w0(url2, title, videoId, str3, Q0);
        if (str != null) {
            w02.putExtra("playlistUrl", str);
        }
        if (str2 != null) {
            w02.putExtra("playlistTitle", str2);
        }
        if (Q0 == null) {
            url = H0(video.getThumbnails());
        } else {
            url = Q0.getUrl();
        }
        w02.putExtra(IntentUtil.DURATION, video.getDurationText());
        w02.putExtra(IntentUtil.COVER_URL, url);
        String musicVideoType = video.getMusicVideoType();
        if (!TextUtils.isEmpty(musicVideoType)) {
            w02.putExtra("music_video_type", musicVideoType);
        }
        return w02;
    }

    public static Card a0(Video video, String str, boolean z2, boolean z3) {
        String str2;
        NavigationEndpoint navigationEndpoint;
        String str3;
        Intent w02;
        String videoId = video.getVideoId();
        String url = video.getNavigationEndpoint().getUrl();
        String title = video.getTitle();
        String durationText = video.getDurationText();
        String viewsTextShort = video.getViewsTextShort();
        String viewsTextLong = video.getViewsTextLong();
        String H0 = H0(video.getThumbnails());
        String H02 = H0(video.getRichThumbnails());
        Author author = video.getAuthor();
        if (author != null) {
            str2 = author.getName();
            if (z2) {
                str3 = G0(video.getChannelThumbnails());
            } else {
                str3 = G0(author.getAvatar());
            }
            navigationEndpoint = author.getNavigationEndpoint();
        } else {
            str2 = null;
            navigationEndpoint = null;
            str3 = null;
        }
        String publishTime = video.getPublishTime();
        if (z3) {
            w02 = o0(url, title, videoId, str);
        } else {
            w02 = w0(url, title, videoId, str, Q0(video));
        }
        if (!TextUtils.isEmpty(video.getMusicVideoType())) {
            w02.putExtra("music_video_type", video.getMusicVideoType());
        }
        Intent a2 = a2(navigationEndpoint, str, str2);
        ProductionEnv.debugLog(d, I0("Video title=%s, url=%s", title, url));
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (!TextUtils.isEmpty(publishTime)) {
            arrayList.add(publishTime);
        }
        if (!TextUtils.isEmpty(viewsTextShort)) {
            arrayList.add(viewsTextShort);
        }
        ei0 d2 = ei0.x().w(1178).a(W0(w02)).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, title).g(20002, H0).g(20057, H02).g(20036, viewsTextShort).g(20037, a79.a(" · \u200f", arrayList)).g(20004, durationText).e(20044, 1).g(20038, str2).g(20131, str2).f(20132, video.getDuration()).g(20058, videoId).g(20046, P0(video)).f(20102, e08.B(viewsTextLong, 0L)).g(20131, str2).d(20009, str2, W0(a2));
        if (!TextUtils.isEmpty(str3)) {
            d2.d(20023, str3, W0(a2));
        }
        return d2.k();
    }

    public static Intent a2(NavigationEndpoint navigationEndpoint, String str, String str2) {
        String str3 = null;
        if (D0(navigationEndpoint)) {
            return null;
        }
        Intent intent = new Intent();
        String url = navigationEndpoint.getUrl();
        int i2 = s0.b[navigationEndpoint.getType().ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                switch (i2) {
                    case 11:
                        str3 = "/list/youtube/playlist";
                        break;
                    case 12:
                        intent.putExtra("show_list_divider", false);
                        str3 = "/list/youtube/feed/trending";
                        break;
                    case 13:
                        str3 = "/list/youtube/history";
                        break;
                    case 14:
                        ProductionEnv.throwExceptForDebugging(new RuntimeException("WATCH_VIDEOS not supported yet"));
                        break;
                    case 15:
                        str3 = "/watch";
                        break;
                    default:
                        ProductionEnv.throwExceptForDebugging(new RuntimeException(I0("Unsupported PageType found: %s, url: %s", navigationEndpoint.getType(), navigationEndpoint.getUrl())));
                        break;
                }
            } else {
                url = u0(navigationEndpoint);
                str3 = "/list/youtube/channel/videos";
            }
        } else {
            str3 = "/tab/youtube/channel";
            if (!url.endsWith("/featured")) {
                url = url + "/featured";
            }
        }
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath(str3).appendQueryParameter("url", url).build());
        intent.putExtra(IntentUtil.POS, str);
        intent.putExtra("title", str2);
        if (hb9.q(url)) {
            intent.putExtra("playlistUrl", url);
        }
        return intent;
    }

    public static Card b0(Playlist playlist, String str, ContentCollection.ContentType contentType) {
        return U0(playlist, str, 1207, contentType);
    }

    public static Card b2(AdapterResult adapterResult, String str) {
        List<CaptionTrack> list;
        String str2;
        SubscribeButton subscribeButton;
        String str3;
        Video video = ((VideoWatchInfo) adapterResult.getData()).getVideo();
        String title = video.getTitle();
        String viewsTextLong = video.getViewsTextLong();
        String viewsTextShort = video.getViewsTextShort();
        Author author = video.getAuthor();
        String W0 = W0(a2(author.getNavigationEndpoint(), str, author.getName()));
        String t02 = t0(((VideoWatchInfo) adapterResult.getData()).getCommentContinuation());
        List<CaptionTrack> captionTracks = ((VideoWatchInfo) adapterResult.getData()).getCaptionTracks();
        String str4 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        String str5 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        Button button = null;
        Button button2 = null;
        for (Button button3 : ((VideoWatchInfo) adapterResult.getData()).getActions().getButtons()) {
            if (button3.getIconType() == IconType.LIKE) {
                str4 = button3.getShortText();
                button = button3;
            } else if (button3.getIconType() == IconType.DISLIKE) {
                str5 = button3.getShortText();
                button2 = button3;
            }
        }
        String name = author.getName();
        SubscribeButton subscribeButton2 = author.getSubscribeButton();
        String H0 = H0(author.getAvatar());
        boolean isSubscribed = author.isSubscribed();
        if (author.getNavigationEndpoint() != null) {
            list = captionTracks;
            str2 = author.getNavigationEndpoint().getUrl();
        } else {
            list = captionTracks;
            str2 = null;
        }
        String H02 = H0(author.getBanner());
        List<Tracking> trackings = ((VideoWatchInfo) adapterResult.getData()).getTrackings();
        if (trackings != null) {
            ArrayList arrayList = new ArrayList();
            for (Tracking tracking : trackings) {
                SubscribeButton subscribeButton3 = subscribeButton2;
                if (tracking.getElapsedMediaTimeSeconds() == 0) {
                    arrayList.add(tracking);
                }
                subscribeButton2 = subscribeButton3;
            }
            subscribeButton = subscribeButton2;
            str3 = d03.h(arrayList);
        } else {
            subscribeButton = subscribeButton2;
            str3 = null;
        }
        return ei0.v(1183, null, ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, title), ei0.s(20023, H0), ei0.s(20024, name), ei0.s(20060, H02), ei0.s(20059, str2), ei0.s(20036, viewsTextLong), ei0.s(20041, viewsTextShort), ei0.s(20037, ((VideoWatchInfo) adapterResult.getData()).getDescription()), ei0.s(20043, W0), ei0.s(20042, video.getAuthor().getTotalSubscribersText()), ei0.s(20038, str3), ei0.s(20048, str4), ei0.s(20049, str5), ei0.s(20040, String.valueOf(isSubscribed)), ei0.s(20053, T1(button)), ei0.s(20054, T1(button2)), ei0.s(20055, T1(subscribeButton)), ei0.s(20061, t02), ei0.s(20073, T1(list)), ei0.s(11, video.getPublishTime()));
    }

    public static Card c0(ei0 ei0Var, Comment comment, boolean z2, String str) {
        String str2;
        ei0Var.g(9, comment.getCommentId());
        ei0Var.i(20063, comment.isAuthorIsChannelOwner());
        ei0Var.g(20053, T1(comment.getLikeButton()));
        ei0Var.g(20054, T1(comment.getDislikeButton()));
        ei0Var.g(20066, T1(comment.getReplyButton()));
        ei0Var.i(20064, comment.isLiked());
        if (comment.getVoteStatus() == null) {
            comment.setVoteStatus(Comment.VoteStatus.INDIFFERENT);
        }
        ei0Var.g(20065, comment.getVoteStatus().name());
        ei0Var.f(Sdk.SDKError.Reason.AD_NO_FILL_VALUE, comment.getLikeCount());
        ei0Var.g(20008, comment.getPublishedTimeText());
        ei0Var.g(20016, comment.getContentText());
        ei0Var.i(20068, z2);
        Author author = comment.getAuthor();
        if (author != null) {
            ei0Var.g(20026, L0(author.getAvatar())).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName());
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = W0(a2(author.getNavigationEndpoint(), str, author.getName()));
        } else {
            str2 = null;
        }
        return ei0Var.a(str2).k();
    }

    public static Card f0(Comment comment, boolean z2) {
        return c0(ei0.x().w(1196), comment, z2, "youtube_comment_replies_page");
    }

    public static boolean h1(List list) {
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public static String j0(String str, String str2, int i2, String str3) {
        Intent intent = new Intent("snaptube.intent.action.DOWNLOAD_ALL", Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", str).build());
        intent.putExtra("title", str2);
        intent.putExtra(IntentUtil.POS, str3);
        intent.putExtra("list_size", i2);
        return W0(intent);
    }

    public static Intent o0(String str, String str2, String str3, String str4) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("watch").appendQueryParameter("url", str);
        if (!TextUtils.isEmpty(str3)) {
            appendQueryParameter.appendQueryParameter(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, str3);
        }
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.VIDEO_TITLE, str2);
        intent.putExtra(IntentUtil.POS, str4);
        intent.putExtra(IntentUtil.SERVER_TAG, str4);
        return intent;
    }

    public static List p0(ContentCollection contentCollection, String str) {
        List<Playlist> contents = contentCollection.getContents(Playlist.class);
        if (contents == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Playlist playlist : contents) {
            if (!K1(playlist)) {
                arrayList.add(T0(playlist, str, contentCollection.getType()));
            }
        }
        return arrayList;
    }

    public static Card q0(Video video, String str) {
        return r0(video, false, str, "", "");
    }

    public static Card r0(Video video, boolean z2, String str, String str2, String str3) {
        return D1(video, str, str2, str3).w(1204).e(20045, z2 ? 1 : 0).k();
    }

    public static Card s0(Comment comment) {
        return c0(ei0.x().w(1194), comment, false, "youtube_comment_page");
    }

    public static String t0(Continuation continuation) {
        if (continuation == null) {
            return null;
        }
        return d03.h(continuation);
    }

    public static String u0(NavigationEndpoint navigationEndpoint) {
        return d03.h(navigationEndpoint);
    }

    public static Intent w0(String str, String str2, String str3, String str4, Thumbnail thumbnail) {
        if (str.contains("shorts")) {
            return gm8.d(str, str2, thumbnail, str3, str4);
        }
        return o0(str, str2, str3, str4);
    }

    public final rx.c A1(String str, String str2) {
        return rx.c.K(new c(str)).x0(q18.c).S(new b(str2)).w(new a()).v(new x0());
    }

    public final void B0() {
        if (!GlobalConfig.shouldCheckPluginUpdateWhenError()) {
            return;
        }
        RxBus.d().h(1107, this.b, Boolean.FALSE);
    }

    public final Card F0(ContentCollection contentCollection, String str) {
        for (Video video : contentCollection.getContents(Video.class)) {
            if (!X0(video)) {
                return Y(video, str);
            }
        }
        return null;
    }

    public final Card H1(AdapterResult adapterResult, String str) {
        return X(((PagedList) adapterResult.getData()).getItems(), str, null, ContentCollection.ContentType.PLAYLIST);
    }

    public final Card I1(ContentCollection contentCollection, String str) {
        return X(contentCollection.getContents(Playlist.class), str, contentCollection.getTitle(), contentCollection.getType());
    }

    public final Card M1(Author author, String str) {
        Intent a2 = a2(author.getNavigationEndpoint(), str, author.getName());
        String H0 = H0(author.getAvatar());
        String W0 = W0(a2);
        return ei0.v(1179, W0, ei0.s(20026, H0), ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName()), ei0.s(30008, W0), ei0.s(20008, author.getTotalSubscribersText()));
    }

    public final Card N1(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Author author = (Author) it2.next();
            NavigationEndpoint navigationEndpoint = author.getNavigationEndpoint();
            if (navigationEndpoint != null) {
                String W0 = W0(a2(navigationEndpoint, str, author.getName()));
                String H0 = H0(author.getAvatar());
                String url = navigationEndpoint.getUrl();
                if (url == null || !url.contains("UClgRkhTL3_hImCAmdLfDE4g")) {
                    if (W0 != null) {
                        arrayList.add(ei0.v(1180, W0, ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName()), ei0.s(20026, H0)));
                    }
                }
            }
        }
        return ei0.u(2028, null, arrayList);
    }

    public final rx.c Q1(String str, String str2) {
        return rx.c.K(new d0(str)).x0(q18.c).S(new b0(str2));
    }

    public final int R0(ContentCollection contentCollection) {
        List<Author> contents = contentCollection.getContents(Author.class);
        int size = contents.size();
        for (Author author : contents) {
            if (A0(author)) {
                size--;
            }
        }
        return size;
    }

    public final Card V1(AdapterResult adapterResult, String str, r99 r99Var) {
        return T(((PagedList) adapterResult.getData()).getItems(), str, 2021, null, null, r99Var);
    }

    public final Card W1(ContentCollection contentCollection, String str) {
        return S(contentCollection.getContents(Video.class), str, 2021, contentCollection.getNavigationEndpoint(), contentCollection.getTitle());
    }

    public final Card X(List list, String str, String str2, ContentCollection.ContentType contentType) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Playlist playlist = (Playlist) it2.next();
            if (!K1(playlist)) {
                arrayList.add(T0(playlist, str, contentType));
            }
        }
        ProductionEnv.debugLog(d, I0("Playlist Collection title=%s, size=%d", str2, Integer.valueOf(arrayList.size())));
        return ei0.x().w(2020).a(null).B(arrayList).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, str2).k();
    }

    public final /* synthetic */ AdapterResult Y0() {
        return this.a.getUserPlaylist();
    }

    public final rx.c a1(String str, String str2, boolean z2) {
        return rx.c.K(new f0(str2, str)).x0(q18.c).S(new e0(z2, str2));
    }

    public final rx.c b1(String str) {
        return rx.c.K(new h0()).x0(q18.c).S(new g0());
    }

    @Override // o.p34
    public rx.c c(String str, int i2, CacheControl cacheControl) {
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter(IntentUtil.POS);
        String queryParameter2 = parse.getQueryParameter("url");
        if (str.contains("/tab/youtube/channel")) {
            if (queryParameter == null) {
                queryParameter = "youtube_channel";
            }
            return Q1(queryParameter2, queryParameter);
        }
        return null;
    }

    public final rx.c c1(String str) {
        return rx.c.K(new k(str)).x0(q18.c).S(new j());
    }

    @Override // o.p34
    public rx.c d(String str, String str2, int i2, boolean z2, CacheControl cacheControl) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z3 = true;
        if ("/youtube/comment".equals(str)) {
            if (i2 != 0) {
                z3 = false;
            }
            return e1(str2, z3);
        }
        Uri parse = Uri.parse(str);
        if (!parse.isOpaque()) {
            str4 = parse.getQueryParameter(IntentUtil.POS);
            str3 = parse.getQueryParameter("url");
        } else {
            str3 = null;
            str4 = null;
        }
        if (str.contains("/list/youtube/home")) {
            if (str4 == null) {
                str4 = "youtube_foryou";
            }
            return A1(str2, str4);
        } else if (str.contains("/list/youtube/playlist")) {
            if (str4 == null) {
                str4 = "youtube_playlist";
            }
            r99 r99Var = new r99();
            r99Var.a = str3;
            if (str2 == null) {
                return s1(str3, str4);
            }
            return r1(str3, str2, str4, r99Var);
        } else if (str.contains("/list/youtube/me/playlist")) {
            if (str4 == null) {
                str4 = "me_playlist";
            }
            return i1(str4);
        } else if (str.contains("/list/youtube/feed/trending")) {
            if (str4 == null) {
                str4 = "youtube_trending";
            }
            return x1(str2, str4);
        } else if (str.contains("/list/youtube/channels")) {
            if (str4 == null) {
                str4 = "youtube_channels";
            }
            return b1(str4);
        } else if (str.contains("/list/youtube/watchlater")) {
            if (str4 == null) {
                str4 = "me_watchlater";
            }
            if (str2 == null) {
                return z1(str2, str4);
            }
            return q1(str3, str2, str4);
        } else if (str.contains("/list/youtube/history")) {
            if (str4 == null) {
                str4 = "me_history";
            }
            if (str2 == null) {
                return g1(str2, str4);
            }
            return q1(str3, str2, str4);
        } else if (str.contains("/list/youtube/me-embed-history")) {
            if (str4 == null) {
                str4 = "youtube_me_embed_history";
            }
            if (str2 == null) {
                return f1(str2, str4);
            }
            return q1(str3, str2, str4).S(ji0.f);
        } else if (str.contains("/list/youtube/channel/featured")) {
            if (str4 != null) {
                str9 = zo8.a.a(str4, "channel_home");
            } else {
                str9 = "youtube_channel_home";
            }
            if (str2 == null) {
                return a1(str3, str9, true);
            }
            return q1(str3, str2, str9);
        } else if (str.contains("/list/youtube/channel/videos")) {
            if (str4 != null) {
                str8 = zo8.a.a(str4, "channel_videos");
            } else {
                str8 = "youtube_channel_videos";
            }
            if (str2 == null) {
                return a1(str3, str8, false);
            }
            return q1(str3, str2, str8);
        } else if (str.contains("/list/youtube/channel/playlists")) {
            if (str4 != null) {
                str7 = zo8.a.a(str4, "channel_playlists");
            } else {
                str7 = "youtube_channel_playlist";
            }
            if (str2 == null) {
                return a1(str3, str7, false);
            }
            return m1(str3, str2, str7);
        } else if (str.contains("/list/youtube/channel/channels")) {
            if (str4 != null) {
                str6 = zo8.a.a(str4, "channel_channels");
            } else {
                str6 = "youtube_channel_channels";
            }
            if (str2 == null) {
                return a1(str3, str6, false);
            }
            return k1(str3, str2, str6);
        } else if (str.contains("/list/youtube/channel/about")) {
            if (str4 != null) {
                str5 = zo8.a.a(str4, "channel_about");
            } else {
                str5 = "youtube_channel_about";
            }
            return a1(str3, str5, false);
        } else if (str.startsWith("/watch")) {
            if (str4 == null) {
                str4 = "watch";
            }
            String c2 = zo8.a.c(str4);
            if (str2 == null) {
                return y1(hb9.k(str3), hb9.e(str3), str4);
            }
            return n1(str3, str2, c2);
        } else if (str.startsWith("/recommend/detail")) {
            return t1(hb9.k(str3), hb9.e(str3));
        } else {
            if (str.startsWith("/list/youtube/mix")) {
                return j1(str3, str2, "youtube_detailview_recommend");
            }
            if (str.startsWith("/list/youtube/subscription/top/authors")) {
                return v1();
            }
            if (str.startsWith("/list/youtube/subscription/videos")) {
                if (str4 == null) {
                    str4 = "/list/youtube/subscription/videos";
                }
                if (str2 == null) {
                    return w1(str3, str4);
                }
                return p1(str3, str2, str4);
            } else if (str.startsWith("/list/youtube/subscription/authors")) {
                if (str2 == null) {
                    return u1();
                }
                return o1(str2);
            } else if (!str.startsWith("/list/youtube/comment/replies")) {
                return null;
            } else {
                return c1(str2);
            }
        }
    }

    public final List d0(PagedList pagedList) {
        if (E1(pagedList)) {
            return Collections.emptyList();
        }
        List<Comment> items = pagedList.getItems();
        ArrayList arrayList = new ArrayList(items.size());
        for (Comment comment : items) {
            if (comment != null) {
                arrayList.add(f0(comment, true));
            }
        }
        return arrayList;
    }

    public final rx.c d1(Continuation continuation) {
        return rx.c.K(new p0(continuation)).x0(q18.c).S(new o0());
    }

    public final Card e0(CommentSection commentSection) {
        ei0 w2 = ei0.x().w(1193);
        w2.g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, commentSection.getCountText());
        w2.g(20069, T1(commentSection.getCreateCommentBox().getSubmitButton()));
        for (CommentSection.SortMenu sortMenu : commentSection.getSortMenus()) {
            w2.A(g0(sortMenu));
        }
        return w2.k();
    }

    public rx.c e1(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Continuation F1 = F1(str);
        if (z2) {
            return d1(F1);
        }
        return l1(F1);
    }

    public final rx.c f1(String str, String str2) {
        return g1(str, str2).S(new k0());
    }

    public final Card g0(CommentSection.SortMenu sortMenu) {
        ei0 w2 = ei0.x().w(1195);
        w2.g(20016, sortMenu.getText());
        w2.g(20061, t0(sortMenu.getContinuation()));
        w2.i(20067, sortMenu.isSelected());
        return w2.k();
    }

    public final rx.c g1(String str, String str2) {
        return rx.c.K(new m0()).x0(q18.c).S(new l0(str2));
    }

    public final Card h0(CommentThread commentThread) {
        ei0 w2 = ei0.x().w(1194);
        CommentThread.CommentReplies replies = commentThread.getReplies();
        if (replies != null) {
            w2.g(20037, replies.getMoreText());
            w2.g(20062, t0(replies.getContinuation()));
        }
        return c0(w2, commentThread.getComment(), false, "youtube_comment_page");
    }

    public final List i0(PagedList pagedList) {
        if (E1(pagedList)) {
            return Collections.emptyList();
        }
        List<CommentThread> items = pagedList.getItems();
        ArrayList arrayList = new ArrayList(items.size());
        for (CommentThread commentThread : items) {
            if (commentThread != null && commentThread.getComment() != null) {
                arrayList.add(h0(commentThread));
            }
        }
        return arrayList;
    }

    public final rx.c i1(final String str) {
        return rx.c.K(new Callable() { // from class: o.b79
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AdapterResult Y0;
                Y0 = d79.this.Y0();
                return Y0;
            }
        }).x0(q18.c).S(new pu2() { // from class: o.c79
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse Z0;
                Z0 = d79.Z0(str, (AdapterResult) obj);
                return Z0;
            }
        });
    }

    public final rx.c j1(String str, String str2, String str3) {
        return rx.c.K(new u0(str, str2)).x0(q18.c).S(new t0(str, str3));
    }

    public final ListPageResponse k0() {
        Card k2 = ei0.x().w(1184).k();
        ArrayList arrayList = new ArrayList();
        arrayList.add(k2);
        return new ListPageResponse.Builder().card(arrayList).clear(Boolean.FALSE).build();
    }

    public final rx.c k1(String str, String str2, String str3) {
        return rx.c.K(new n0(str2)).x0(q18.c).S(new c0(str, str3));
    }

    public final Card l0(List list, String str) {
        int size;
        Card card;
        String str2;
        String str3;
        Context appContext = GlobalConfig.getAppContext();
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        String string = appContext.getString(R$string.history);
        String quantityString = appContext.getResources().getQuantityString(R$plurals.count_video, size, Integer.valueOf(size));
        if (size > 0) {
            card = (Card) list.get(0);
        } else {
            card = null;
        }
        String n2 = ri0.n(card);
        if (mw5.c("https://www.youtube.com/feed/history")) {
            str2 = W0(mw5.a("https://www.youtube.com/feed/history", string, str, size));
        } else {
            str2 = null;
        }
        if (mw5.b("https://www.youtube.com/feed/history", str)) {
            str3 = j0("https://www.youtube.com/feed/history", string, size, str);
        } else {
            str3 = null;
        }
        return ei0.v(1175, null, ei0.s(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, string), ei0.s(20002, n2), ei0.o(10, R$drawable.ic_playlist_video), ei0.s(20024, "Youtube"), ei0.s(20039, quantityString), ei0.o(20047, size), ei0.m(30008, str2), ei0.m(30006, str3));
    }

    public final rx.c l1(Continuation continuation) {
        return rx.c.K(new r0(continuation)).x0(q18.c).S(new q0());
    }

    public final ListPageResponse m0(PagedList pagedList, String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        for (ContentCollection contentCollection : pagedList.getItems()) {
            if (!C0(contentCollection)) {
                int i2 = s0.a[contentCollection.getType().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3 && i2 != 4) {
                            if (i2 != 5) {
                                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException(I0("Unsupported Content Type=%s", contentCollection.getType())));
                            } else {
                                V(arrayList, ra9.a(contentCollection, str));
                            }
                        } else {
                            W(arrayList, n0(contentCollection, str));
                        }
                    } else {
                        if ("youtube_foryou".equals(str)) {
                            str2 = "phoenix.intent.action.foryou.list_expand";
                        } else {
                            str2 = "phoenix.intent.action.channel.list_expand";
                        }
                        W(arrayList, z89.d(str2, 4, z0(contentCollection, str)));
                    }
                } else {
                    W(arrayList, ra9.b(contentCollection, str));
                }
            }
        }
        String t02 = t0(pagedList.getContinuation());
        ProductionEnv.debugLog(d, I0("youtube home nextOffset=%s", t02));
        return new ListPageResponse.Builder().card(arrayList).nextOffset(t02).clear(Boolean.FALSE).build();
    }

    public final rx.c m1(String str, String str2, String str3) {
        return rx.c.K(new a0(str2)).x0(q18.c).S(new z(str, str3));
    }

    public final List n0(ContentCollection contentCollection, String str) {
        ArrayList arrayList = new ArrayList();
        for (Playlist playlist : contentCollection.getContents(Playlist.class)) {
            if (!K1(playlist)) {
                arrayList.add(b0(playlist, str, contentCollection.getType()));
            }
        }
        return arrayList;
    }

    public final rx.c n1(String str, String str2, String str3) {
        return rx.c.K(new y(str2)).x0(q18.c).S(new x(str, str3));
    }

    public final rx.c o1(String str) {
        return rx.c.K(new s(str)).x0(q18.c).S(new r());
    }

    public final rx.c p1(String str, String str2, String str3) {
        return rx.c.K(new o(str2)).x0(q18.c).S(new n(str, str3));
    }

    public final rx.c q1(String str, String str2, String str3) {
        return r1(str, str2, str3, null);
    }

    public final rx.c r1(String str, String str2, String str3, r99 r99Var) {
        return rx.c.K(new w(str2)).x0(q18.c).S(new v(str, str3, r99Var));
    }

    public final rx.c s1(String str, String str2) {
        return rx.c.K(new e(str)).x0(q18.c).S(new d(str, str2));
    }

    public final rx.c t1(String str, String str2) {
        return rx.c.K(new i(str2, str)).S(new h());
    }

    public final rx.c u1() {
        return rx.c.K(new q()).x0(q18.c).S(new p());
    }

    public final ListPageResponse v0(PagedList pagedList, List list, String str) {
        for (ContentCollection contentCollection : pagedList.getItems()) {
            if (contentCollection != null) {
                int i2 = s0.a[contentCollection.getType().ordinal()];
                if (i2 != 1) {
                    if (i2 != 3 && i2 != 4) {
                        if (i2 == 5) {
                            W(list, ra9.c(contentCollection, str, true));
                        }
                    } else {
                        W(list, p0(contentCollection, str));
                    }
                } else {
                    W(list, ra9.b(contentCollection, str));
                }
            }
        }
        return new ListPageResponse.Builder().card(list).nextOffset(t0(pagedList.getContinuation())).clear(Boolean.FALSE).build();
    }

    public final rx.c v1() {
        return rx.c.K(new u()).x0(q18.c).S(new t());
    }

    public final rx.c w1(String str, String str2) {
        return rx.c.K(new m()).x0(q18.c).S(new l(str, str2));
    }

    public final Card x0(ContentCollection contentCollection, String str) {
        if (contentCollection == null || contentCollection.getContents(AuthorAbout.class).isEmpty()) {
            return null;
        }
        AuthorAbout authorAbout = (AuthorAbout) contentCollection.getContents(AuthorAbout.class).get(0);
        return ei0.x().w(1182).a(null).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, authorAbout.getDescriptionLabel()).g(20008, authorAbout.getDescription()).g(20037, authorAbout.getPrimaryLinksLabel()).g(20038, authorAbout.getViewsText()).g(20039, authorAbout.getJoinedText()).g(20089, T1(new PrimaryLinksWrapper(authorAbout.getPrimaryLinks()))).k();
    }

    public final rx.c x1(String str, String str2) {
        return rx.c.K(new w0(str)).x0(q18.c).S(new v0(str2));
    }

    public final Card y0(AuthorDetail authorDetail, String str) {
        String str2;
        Author author = authorDetail.getAuthor();
        if (author == null) {
            return null;
        }
        String H0 = H0(author.getAvatar());
        if (TextUtils.isEmpty(H0)) {
            return null;
        }
        String H02 = H0(author.getBanner());
        if (author.getNavigationEndpoint() != null) {
            str2 = author.getNavigationEndpoint().getUrl();
        } else {
            str2 = null;
        }
        return ei0.x().w(1181).a(null).g(20026, H0).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, author.getName()).g(20024, author.getName()).g(20060, H02).g(20059, str2).g(20008, author.getTotalSubscribersText()).i(20040, author.isSubscribed()).g(20055, T1(author.getSubscribeButton())).k();
    }

    public final rx.c y1(String str, String str2, String str3) {
        return rx.c.K(new g(str2, str)).x0(q18.c).S(new f(str, str3));
    }

    public final Card z0(ContentCollection contentCollection, String str) {
        boolean z2;
        int i2;
        ArrayList arrayList = new ArrayList();
        if (GlobalConfig.enableChangeSmallCardToBigCard() && R0(contentCollection) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        f = z2;
        for (Author author : contentCollection.getContents(Author.class)) {
            if (!A0(author)) {
                arrayList.add(M1(author, str));
            }
        }
        ProductionEnv.debugLog(d, I0("Channel Collection title=%s, size=%d", contentCollection.getTitle(), Integer.valueOf(arrayList.size())));
        ei0 x2 = ei0.x();
        if (f) {
            i2 = 1178;
        } else {
            i2 = 2022;
        }
        return x2.w(Integer.valueOf(i2)).a(null).B(arrayList).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, contentCollection.getTitle()).k();
    }

    public final rx.c z1(String str, String str2) {
        return rx.c.K(new j0()).x0(q18.c).S(new i0(str2));
    }

    public final void L1() {
    }
}
