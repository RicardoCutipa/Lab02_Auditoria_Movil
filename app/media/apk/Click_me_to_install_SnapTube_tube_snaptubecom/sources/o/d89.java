package o;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.deserializers.VideoDeserializers;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.search.model.Filter;
import com.snaptube.premium.search.model.FilterData;
import com.snaptube.premium.search.model.FilterOption;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.premium.search.plugin.YouTubeProtocol$Continuation;
import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.proto.Album2;
import com.wandoujia.em.common.proto.AlbumList2;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.HeroMix;
import com.wandoujia.em.common.proto.HorizontalList;
import com.wandoujia.em.common.proto.Mix;
import com.wandoujia.em.common.proto.Picture;
import com.wandoujia.em.common.proto.PlayInfo;
import com.wandoujia.em.common.proto.PlayList;
import com.wandoujia.em.common.proto.PlaylistRichHeader;
import com.wandoujia.em.common.proto.RichHeader;
import com.wandoujia.em.common.proto.SearchRecommend;
import com.wandoujia.em.common.proto.Shelf;
import com.wandoujia.em.common.proto.SingleHeroMix;
import com.wandoujia.em.common.proto.SubscribeButton;
import com.wandoujia.em.common.proto.Thumbnail;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public abstract class d89 {
    public static final String A(av3 av3Var) {
        av3 o2;
        nv3 g = g(av3Var);
        if (g != null && (o2 = o(g, "text", "content")) != null) {
            return h(o2);
        }
        return null;
    }

    public static final String B(nv3 nv3Var) {
        av3 t;
        nv3 g;
        av3 v;
        av3 v2 = nv3Var.v("navigationEndpoint");
        if (v2 != null && (t = t(v2, "commandMetadata", "webCommandMetadata")) != null && (g = g(t)) != null && (v = g.v("url")) != null) {
            return h(v);
        }
        return null;
    }

    public static final String C(av3 av3Var) {
        av3 v;
        ou3 f;
        av3 av3Var2;
        nv3 g;
        av3 v2;
        nv3 g2 = g(av3Var);
        if (g2 != null && (v = g2.v("runs")) != null && (f = f(v)) != null && (av3Var2 = (av3) CollectionsKt___CollectionsKt.Y(f)) != null && (g = g(av3Var2)) != null && (v2 = g.v("text")) != null) {
            return h(v2);
        }
        return null;
    }

    public static final String D(av3 av3Var) {
        String str;
        av3 v;
        ou3<av3> f;
        av3 v2;
        av3 v3;
        cr3.f(av3Var, "<this>");
        if (av3Var.o()) {
            return h(av3Var);
        }
        nv3 g = g(av3Var);
        if (g != null && (v3 = g.v("simpleText")) != null) {
            str = h(v3);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            return str;
        }
        nv3 g2 = g(av3Var);
        if (g2 == null || (v = g2.v("runs")) == null || (f = f(v)) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (av3 av3Var2 : f) {
            cr3.e(av3Var2, "it");
            nv3 g3 = g(av3Var2);
            if (g3 != null && (v2 = g3.v("text")) != null) {
                cr3.e(v2, "get(\"text\")");
                String h = h(v2);
                if (h != null) {
                    sb.append(h);
                }
            }
        }
        return sb.toString();
    }

    public static final boolean E(String str) {
        if (str == null || !wq7.M(str, "/shorts", false, 2, null) || !ol8.a.c(70800000L)) {
            return false;
        }
        return true;
    }

    public static final boolean F(String str) {
        return new Regex("\\d+:\\d+").matches(str);
    }

    public static final String G(av3 av3Var) {
        av3 v;
        nv3 g;
        av3 v2;
        nv3 g2 = g(av3Var);
        if (g2 != null && (v = g2.v("musicResponsiveListItemFixedColumnRenderer")) != null && (g = g(v)) != null && (v2 = g.v("text")) != null) {
            return D(v2);
        }
        return null;
    }

    public static final String H(av3 av3Var) {
        av3 v;
        nv3 g;
        av3 v2;
        nv3 g2 = g(av3Var);
        if (g2 != null && (v = g2.v("musicResponsiveListItemFlexColumnRenderer")) != null && (g = g(v)) != null && (v2 = g.v("text")) != null) {
            return D(v2);
        }
        return null;
    }

    public static final int I(nv3 nv3Var) {
        String str;
        String str2;
        ou3 f;
        av3 av3Var;
        ou3 f2;
        av3 av3Var2;
        String C;
        Integer m;
        nv3 g;
        if (nv3Var == null) {
            return 0;
        }
        av3 v = nv3Var.v("numVideosText");
        String str3 = null;
        if (v != null && (g = g(v)) != null) {
            str = C(g);
        } else {
            str = null;
        }
        if (str != null && !wq7.A(str)) {
            str2 = str;
        } else {
            av3 v2 = nv3Var.v("stats");
            if (v2 != null && (f = f(v2)) != null && (av3Var = (av3) CollectionsKt___CollectionsKt.Y(f)) != null) {
                str3 = C(av3Var);
            }
            str2 = str3;
        }
        if (str2 != null) {
            Integer m2 = vq7.m(wq7.G(str2, RequestTimeModel.DELIMITER, "", false, 4, null));
            if (m2 == null) {
                return 0;
            }
            return m2.intValue();
        }
        av3 v3 = nv3Var.v("stats");
        if (v3 == null || (f2 = f(v3)) == null || (av3Var2 = (av3) CollectionsKt___CollectionsKt.Y(f2)) == null || (C = C(av3Var2)) == null || (m = vq7.m(C)) == null) {
            return 0;
        }
        return m.intValue();
    }

    public static final Album2 J(nv3 nv3Var) {
        String str;
        String str2;
        Album2 album2 = new Album2();
        album2.setThumbnail(s(nv3Var, null, 1, null));
        av3 v = nv3Var.v("query");
        if (v != null) {
            cr3.e(v, "get(\"query\")");
            str = D(v);
        } else {
            str = null;
        }
        album2.setTitle(str);
        av3 o2 = o(nv3Var, "searchEndpoint", "watchPlaylistEndpoint", "playlistId");
        if (o2 != null) {
            str2 = D(o2);
        } else {
            str2 = null;
        }
        album2.setPlaylistId(str2);
        album2.setUrl(y(nv3Var, "searchEndpoint", false, 2, null));
        if (!pc1.a(album2)) {
            return null;
        }
        return album2;
    }

    public static final SearchResult.Entity K(nv3 nv3Var) {
        String str;
        ou3<av3> f;
        av3 v;
        nv3 g;
        Album2 J;
        cr3.f(nv3Var, "<this>");
        AlbumList2 albumList2 = new AlbumList2();
        av3 o2 = o(nv3Var, "header", "titleAndButtonListHeaderRenderer", "title");
        if (o2 != null) {
            str = D(o2);
        } else {
            str = null;
        }
        albumList2.setTitle(str);
        ArrayList arrayList = new ArrayList();
        av3 v2 = nv3Var.v("cards");
        if (v2 != null && (f = f(v2)) != null) {
            for (av3 av3Var : f) {
                cr3.e(av3Var, "element");
                nv3 g2 = g(av3Var);
                if (g2 != null && (v = g2.v("searchRefinementCardRenderer")) != null && (g = g(v)) != null && (J = J(g)) != null) {
                    arrayList.add(J);
                }
            }
        }
        albumList2.setItemsList(arrayList);
        if (!pc1.b(albumList2)) {
            albumList2 = null;
        }
        if (albumList2 == null) {
            return null;
        }
        return SearchResult.entityBuilder().a(albumList2).b();
    }

    public static final SearchResult.Entity L(nv3 nv3Var) {
        String str;
        String h;
        av3 o2;
        String h2;
        String str2;
        String str3;
        String str4;
        SubscribeButton subscribeButton;
        String str5;
        String str6;
        String D;
        nv3 g;
        String D2;
        Channel channel = new Channel();
        av3 v = nv3Var.v("title");
        if (v != null) {
            str = D(v);
        } else {
            str = null;
        }
        channel.setTitle(str);
        av3 v2 = nv3Var.v("videoCountText");
        String str7 = "";
        channel.setVideoCount(Integer.valueOf((int) com.snaptube.premium.search.plugin.b.a((v2 == null || (r3 = D(v2)) == null) ? "" : "")));
        av3 v3 = nv3Var.v("subscriberCountText");
        if (v3 != null && (D2 = D(v3)) != null) {
            str7 = D2;
        }
        channel.setSubscribeCount(Integer.valueOf((int) com.snaptube.premium.search.plugin.b.a(str7)));
        av3 o3 = o(nv3Var, "navigationEndpoint", "clickTrackingParams");
        if (o3 == null || (h = h(o3)) == null || (o2 = o(nv3Var, "navigationEndpoint", "browseEndpoint", "canonicalBaseUrl")) == null || (h2 = h(o2)) == null) {
            return null;
        }
        av3 o4 = o(nv3Var, "navigationEndpoint", "browseEndpoint", "browseId");
        if (o4 != null) {
            str2 = h(o4);
        } else {
            str2 = null;
        }
        channel.setChannelId(ib9.c(h2, h, str2));
        channel.setPicture(s(nv3Var, null, 1, null));
        av3 v4 = nv3Var.v("videoCountText");
        if (v4 != null) {
            str3 = D(v4);
        } else {
            str3 = null;
        }
        channel.setVideoCountText(str3);
        av3 v5 = nv3Var.v("subscriberCountText");
        if (v5 != null) {
            str4 = D(v5);
        } else {
            str4 = null;
        }
        channel.setSubscriberCountText(str4);
        av3 o5 = o(nv3Var, "subscribeButton", "subscribeButtonRenderer");
        if (o5 == null) {
            o5 = o(nv3Var, "subscribeButton", "buttonRenderer");
        }
        if (o5 != null && (g = g(o5)) != null) {
            subscribeButton = i0(g);
        } else {
            subscribeButton = null;
        }
        channel.setSubscribeButton(subscribeButton);
        av3 v6 = nv3Var.v("channelId");
        if (v6 != null && (D = D(v6)) != null) {
            str5 = ib9.e("/channel/" + D);
        } else {
            str5 = null;
        }
        channel.setUrl(str5);
        av3 v7 = nv3Var.v("shortBylineText");
        if (v7 == null || (str6 = D(v7)) == null) {
            av3 v8 = nv3Var.v("longBylineText");
            if (v8 != null) {
                str6 = D(v8);
            } else {
                str6 = null;
            }
        }
        channel.setAuthor(str6);
        if (!pc1.c(channel)) {
            return null;
        }
        return SearchResult.entityBuilder().c(channel).b();
    }

    public static final YouTubeProtocol$Continuation M(ou3 ou3Var, String str) {
        nv3 g;
        String str2;
        String str3;
        cr3.f(ou3Var, "<this>");
        cr3.f(str, "type");
        av3 av3Var = (av3) CollectionsKt___CollectionsKt.Y(ou3Var);
        if (av3Var == null || (g = g(av3Var)) == null) {
            return null;
        }
        av3 o2 = o(g, "nextContinuationData", "continuation");
        if (o2 != null) {
            str2 = h(o2);
        } else {
            str2 = null;
        }
        av3 o3 = o(g, "nextContinuationData", "clickTrackingParams");
        if (o3 != null) {
            str3 = h(o3);
        } else {
            str3 = null;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        YouTubeProtocol$Continuation youTubeProtocol$Continuation = new YouTubeProtocol$Continuation();
        youTubeProtocol$Continuation.click_tracking_params = str3;
        youTubeProtocol$Continuation.continuation = str2;
        youTubeProtocol$Continuation.item_type = str;
        return youTubeProtocol$Continuation;
    }

    public static final YouTubeProtocol$Continuation N(nv3 nv3Var, String str) {
        String str2;
        String str3;
        String str4;
        nv3 g;
        av3 o2;
        ou3 f;
        cr3.f(nv3Var, "<this>");
        cr3.f(str, "type");
        YouTubeProtocol$Continuation youTubeProtocol$Continuation = new YouTubeProtocol$Continuation();
        av3 o3 = o(nv3Var, "continuationEndpoint", "continuationCommand");
        if (o3 == null) {
            av3 o4 = o(nv3Var, "continuationEndpoint", "commandExecutorCommand", "commands");
            if (o4 != null && (f = f(o4)) != null) {
                o3 = q(f, "continuationCommand");
            } else {
                o3 = null;
            }
        }
        if (o3 != null && (g = g(o3)) != null && (o2 = o(g, BidResponsed.KEY_TOKEN)) != null) {
            str2 = D(o2);
        } else {
            str2 = null;
        }
        youTubeProtocol$Continuation.continuation = str2;
        av3 o5 = o(nv3Var, "continuationEndpoint", "clickTrackingParams");
        if (o5 != null) {
            str3 = D(o5);
        } else {
            str3 = null;
        }
        youTubeProtocol$Continuation.click_tracking_params = str3;
        youTubeProtocol$Continuation.item_type = str;
        String str5 = youTubeProtocol$Continuation.continuation;
        if (str5 != null) {
            cr3.e(str5, "continuation");
            if ((!wq7.A(str5)) && (str4 = youTubeProtocol$Continuation.click_tracking_params) != null) {
                cr3.e(str4, "click_tracking_params");
                if (!wq7.A(str4)) {
                    return youTubeProtocol$Continuation;
                }
            }
        }
        return null;
    }

    public static final SearchResult.Entity O(nv3 nv3Var, String str) {
        SearchResult.Entity entity;
        nv3 g;
        nv3 g2;
        nv3 g3;
        nv3 g4;
        nv3 g5;
        nv3 g6;
        nv3 g7;
        nv3 g8;
        nv3 g9;
        nv3 g10;
        nv3 g11;
        nv3 g12;
        SearchResult.Entity entity2;
        nv3 g13;
        nv3 g14;
        nv3 g15;
        nv3 g16;
        nv3 g17;
        nv3 g18;
        nv3 g19;
        nv3 g20;
        nv3 g21;
        cr3.f(nv3Var, "<this>");
        cr3.f(str, "type");
        switch (str.hashCode()) {
            case -710149494:
                if (!str.equals("search_all")) {
                    return null;
                }
                av3 v = nv3Var.v("videoRenderer");
                if (v == null || (g9 = g(v)) == null || (entity = j0(g9)) == null) {
                    av3 v2 = nv3Var.v("channelRenderer");
                    if (v2 != null && (g8 = g(v2)) != null) {
                        entity = L(g8);
                    } else {
                        entity = null;
                    }
                    if (entity == null) {
                        av3 v3 = nv3Var.v("playlistRenderer");
                        if (v3 != null && (g7 = g(v3)) != null) {
                            entity = Z(g7);
                        } else {
                            entity = null;
                        }
                        if (entity == null) {
                            av3 v4 = nv3Var.v("lockupViewModel");
                            if (v4 != null && (g6 = g(v4)) != null) {
                                entity = U(g6);
                            } else {
                                entity = null;
                            }
                            if (entity == null) {
                                av3 v5 = nv3Var.v("shelfRenderer");
                                if (v5 != null && (g5 = g(v5)) != null) {
                                    entity = f0(g5);
                                } else {
                                    entity = null;
                                }
                                if (entity == null) {
                                    av3 v6 = nv3Var.v("radioRenderer");
                                    if (v6 != null && (g4 = g(v6)) != null) {
                                        entity = V(g4);
                                    } else {
                                        entity = null;
                                    }
                                    if (entity == null) {
                                        av3 v7 = nv3Var.v("horizontalCardListRenderer");
                                        if (v7 != null && (g3 = g(v7)) != null) {
                                            entity = T(g3);
                                        } else {
                                            entity = null;
                                        }
                                        if (entity == null) {
                                            av3 v8 = nv3Var.v("reelShelfRenderer");
                                            if (v8 != null && (g2 = g(v8)) != null) {
                                                entity = b0(g2);
                                            } else {
                                                entity = null;
                                            }
                                            if (entity == null) {
                                                av3 v9 = nv3Var.v("gridShelfViewModel");
                                                if (v9 == null || (g = g(v9)) == null) {
                                                    return null;
                                                }
                                                return b0(g);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 464812209:
                if (!str.equals("search_users")) {
                    return null;
                }
                av3 v10 = nv3Var.v("compactChannelRenderer");
                if (v10 == null) {
                    v10 = nv3Var.v("channelRenderer");
                }
                if (v10 == null || (g10 = g(v10)) == null) {
                    return null;
                }
                return L(g10);
            case 1109403402:
                if (!str.equals("search_playlists")) {
                    return null;
                }
                av3 v11 = nv3Var.v("compactPlaylistRenderer");
                if (v11 == null) {
                    v11 = nv3Var.v("playlistRenderer");
                }
                if (v11 == null || (g12 = g(v11)) == null || (entity = Z(g12)) == null) {
                    av3 v12 = nv3Var.v("lockupViewModel");
                    if (v12 == null || (g11 = g(v12)) == null) {
                        return null;
                    }
                    return U(g11);
                }
                break;
            case 1543628239:
                if (!str.equals("search_videos")) {
                    return null;
                }
                av3 v13 = nv3Var.v("compactVideoRenderer");
                if (v13 == null || (g21 = g(v13)) == null || (entity = j0(g21)) == null) {
                    av3 v14 = nv3Var.v("playlistVideoRenderer");
                    if (v14 != null && (g20 = g(v14)) != null) {
                        entity = j0(g20);
                    } else {
                        entity = null;
                    }
                    if (entity == null) {
                        av3 v15 = nv3Var.v("promotedVideoRenderer");
                        if (v15 != null && (g19 = g(v15)) != null) {
                            entity = j0(g19);
                        } else {
                            entity = null;
                        }
                        if (entity == null) {
                            av3 v16 = nv3Var.v("videoWithContextRenderer");
                            if (v16 != null && (g18 = g(v16)) != null) {
                                entity = j0(g18);
                            } else {
                                entity = null;
                            }
                            if (entity == null) {
                                av3 v17 = nv3Var.v("videoRenderer");
                                if (v17 != null && (g17 = g(v17)) != null) {
                                    entity = j0(g17);
                                } else {
                                    entity = null;
                                }
                                if (entity == null) {
                                    av3 v18 = nv3Var.v("reelItemRenderer");
                                    if (v18 != null && (g16 = g(v18)) != null) {
                                        entity = g0(g16);
                                    } else {
                                        entity = null;
                                    }
                                    if (entity == null) {
                                        av3 v19 = nv3Var.v("shortsLockupViewModel");
                                        if (v19 != null && (g15 = g(v19)) != null) {
                                            entity2 = h0(g15);
                                        } else {
                                            entity2 = null;
                                        }
                                        if (entity2 == null) {
                                            av3 v20 = nv3Var.v("musicResponsiveListItemRenderer");
                                            if (v20 != null && (g14 = g(v20)) != null) {
                                                entity2 = W(g14);
                                            } else {
                                                entity2 = null;
                                            }
                                            if (entity2 == null) {
                                                av3 o2 = o(nv3Var, "richItemRenderer", "content", "shortsLockupViewModel");
                                                if (o2 == null || (g13 = g(o2)) == null) {
                                                    return null;
                                                }
                                                return h0(g13);
                                            }
                                        }
                                        return entity2;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            default:
                return null;
        }
        return entity;
    }

    public static final Filter P(nv3 nv3Var) {
        String str;
        List<FilterOption> filterOptions;
        ou3<av3> f;
        av3 v;
        nv3 g;
        FilterOption R;
        cr3.f(nv3Var, "<this>");
        av3 v2 = nv3Var.v("title");
        if (v2 != null) {
            str = D(v2);
        } else {
            str = null;
        }
        ArrayList arrayList = new ArrayList();
        av3 v3 = nv3Var.v("filters");
        if (v3 != null && (f = f(v3)) != null) {
            for (av3 av3Var : f) {
                cr3.e(av3Var, "e");
                nv3 g2 = g(av3Var);
                if (g2 != null && (v = g2.v("searchFilterRenderer")) != null && (g = g(v)) != null && (R = R(g)) != null) {
                    arrayList.add(R);
                }
            }
        }
        Filter filter = new Filter();
        filter.setTitle(str);
        filter.setFilterOptions(arrayList);
        String title = filter.getTitle();
        if (title == null || title.length() <= 0 || (filterOptions = filter.getFilterOptions()) == null || !(!filterOptions.isEmpty())) {
            return null;
        }
        return filter;
    }

    public static final SearchResult.Entity Q(nv3 nv3Var) {
        List<FilterOption> filterOptions;
        ou3<av3> f;
        av3 v;
        nv3 g;
        Filter P;
        cr3.f(nv3Var, "<this>");
        ArrayList arrayList = new ArrayList();
        av3 v2 = nv3Var.v("groups");
        if (v2 != null && (f = f(v2)) != null) {
            for (av3 av3Var : f) {
                cr3.e(av3Var, "e");
                nv3 g2 = g(av3Var);
                if (g2 != null && (v = g2.v("searchFilterGroupRenderer")) != null && (g = g(v)) != null && (P = P(g)) != null) {
                    arrayList.add(P);
                }
            }
        }
        Filter filter = (Filter) CollectionsKt___CollectionsKt.l0(arrayList);
        if (filter != null && (filterOptions = filter.getFilterOptions()) != null) {
            for (FilterOption filterOption : filterOptions) {
                filterOption.setRemovable(false);
            }
        }
        FilterData filterData = new FilterData();
        filterData.setFilters(arrayList);
        av3 o2 = o(nv3Var, "button", "toggleButtonRenderer", "defaultText");
        filterData.setTitle((o2 == null || (r4 = D(o2)) == null) ? "Filter" : "Filter");
        List<Filter> filters = filterData.getFilters();
        return SearchResult.entityBuilder().d((filters == null || !(filters.isEmpty() ^ true)) ? null : null).b();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.snaptube.premium.search.model.FilterOption R(o.nv3 r8) {
        /*
            java.lang.String r0 = "<this>"
            o.cr3.f(r8, r0)
            com.snaptube.premium.search.model.FilterOption r0 = new com.snaptube.premium.search.model.FilterOption
            r0.<init>()
            java.lang.String r1 = "label"
            o.av3 r1 = r8.v(r1)
            r2 = 0
            if (r1 == 0) goto L1d
            java.lang.String r3 = "get(\"label\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L1e
        L1d:
            r1 = r2
        L1e:
            r0.setName(r1)
            java.lang.String r1 = "searchEndpoint"
            java.lang.String r3 = "params"
            java.lang.String r4 = "navigationEndpoint"
            java.lang.String[] r1 = new java.lang.String[]{r4, r1, r3}
            o.av3 r1 = o(r8, r1)
            if (r1 == 0) goto L36
            java.lang.String r1 = D(r1)
            goto L37
        L36:
            r1 = r2
        L37:
            r0.setParams(r1)
            java.lang.String r1 = "status"
            o.av3 r3 = r8.v(r1)
            r4 = 0
            java.lang.String r5 = "get(\"status\")"
            r6 = 1
            if (r3 == 0) goto L56
            o.cr3.e(r3, r5)
            java.lang.String r3 = D(r3)
            if (r3 == 0) goto L56
            java.lang.String r7 = "selected"
            boolean r3 = kotlin.text.StringsKt__StringsKt.P(r3, r7, r6)
            goto L57
        L56:
            r3 = 0
        L57:
            r0.setSelected(r3)
            o.av3 r8 = r8.v(r1)
            if (r8 == 0) goto L6f
            o.cr3.e(r8, r5)
            java.lang.String r8 = D(r8)
            if (r8 == 0) goto L6f
            java.lang.String r1 = "disabled"
            boolean r4 = kotlin.text.StringsKt__StringsKt.P(r8, r1, r6)
        L6f:
            r8 = r4 ^ 1
            r0.setEnabled(r8)
            r0.setRemovable(r6)
            java.lang.String r8 = r0.getName()
            if (r8 == 0) goto L84
            int r8 = r8.length()
            if (r8 <= 0) goto L84
            goto L85
        L84:
            r0 = r2
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.R(o.nv3):com.snaptube.premium.search.model.FilterOption");
    }

    public static final SearchResult.Entity S(nv3 nv3Var) {
        String str;
        String str2;
        String str3;
        Picture picture;
        av3 o2 = o(nv3Var, "callToActionButton", "callToActionButtonRenderer", "label");
        if (o2 != null) {
            str = D(o2);
        } else {
            str = null;
        }
        String y = y(nv3Var, null, false, 3, null);
        av3 o3 = o(nv3Var, "navigationEndpoint", "watchEndpoint", IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        if (o3 != null) {
            str2 = D(o3);
        } else {
            str2 = null;
        }
        av3 o4 = o(nv3Var, "navigationEndpoint", "watchEndpoint", "playlistId");
        if (o4 == null || (str3 = D(o4)) == null) {
            av3 o5 = o(nv3Var, "navigationEndpoint", "watchPlaylistEndpoint", "playlistId");
            if (o5 != null) {
                str3 = D(o5);
            } else {
                str3 = null;
            }
        }
        av3 o6 = o(nv3Var, "heroImage", "collageHeroImageRenderer");
        av3 o7 = o(nv3Var, "heroImage", "singleHeroImageRenderer");
        if (o6 != null) {
            HeroMix heroMix = new HeroMix();
            heroMix.setCallToActionButton(str);
            heroMix.setUrl(y);
            heroMix.setVideoId(str2);
            heroMix.setPlaylistId(str3);
            nv3 g = g(o6);
            if (g != null) {
                heroMix.setLeftThumbnail(r(g, "leftThumbnail"));
                heroMix.setTopRightThumbnail(r(g, "topRightThumbnail"));
                heroMix.setBottomRightThumbnail(r(g, "bottomRightThumbnail"));
            }
            if (!pc1.d(heroMix)) {
                heroMix = null;
            }
            if (heroMix == null) {
                return null;
            }
            return SearchResult.entityBuilder().e(heroMix).b();
        } else if (o7 == null) {
            return null;
        } else {
            SingleHeroMix singleHeroMix = new SingleHeroMix();
            singleHeroMix.setCallToActionButton(str);
            singleHeroMix.setUrl(y);
            singleHeroMix.setVideoId(str2);
            singleHeroMix.setPlaylistId(str3);
            nv3 g2 = g(o7);
            if (g2 != null) {
                picture = s(g2, null, 1, null);
            } else {
                picture = null;
            }
            singleHeroMix.setThumbnail(picture);
            if (!pc1.l(singleHeroMix)) {
                singleHeroMix = null;
            }
            if (singleHeroMix == null) {
                return null;
            }
            return SearchResult.entityBuilder().n(singleHeroMix).b();
        }
    }

    public static final SearchResult.Entity T(nv3 nv3Var) {
        String str;
        av3 v;
        nv3 g;
        SearchRecommend d0;
        HorizontalList horizontalList = new HorizontalList();
        av3 o2 = o(nv3Var, "header", "richListHeaderRenderer", "title");
        if (o2 != null) {
            str = D(o2);
        } else {
            str = null;
        }
        horizontalList.setTitle(str);
        ArrayList arrayList = new ArrayList();
        av3 v2 = nv3Var.v("cards");
        if (v2 != null) {
            cr3.e(v2, "get(\"cards\")");
            ou3<av3> f = f(v2);
            if (f != null) {
                for (av3 av3Var : f) {
                    cr3.e(av3Var, "element");
                    nv3 g2 = g(av3Var);
                    if (g2 != null && (v = g2.v("searchRefinementCardRenderer")) != null && (g = g(v)) != null && (d0 = d0(g)) != null) {
                        arrayList.add(d0);
                    }
                }
            }
        }
        horizontalList.setCardsList(arrayList);
        if (!pc1.e(horizontalList)) {
            horizontalList = null;
        }
        if (horizontalList == null) {
            return null;
        }
        return SearchResult.entityBuilder().f(horizontalList).b();
    }

    public static final SearchResult.Entity U(nv3 nv3Var) {
        String h;
        nv3 nv3Var2;
        ou3 ou3Var;
        nv3 nv3Var3;
        String str;
        Integer num;
        av3 v;
        String h2;
        nv3 nv3Var4;
        String str2;
        String str3;
        int i;
        nv3 nv3Var5;
        String str4;
        Picture picture;
        String str5;
        String str6;
        av3 t;
        av3 t2;
        ou3 f;
        av3 r;
        nv3 g;
        av3 v2;
        ou3 f2;
        av3 av3Var;
        String str7;
        String str8;
        av3 o2;
        av3 o3;
        ou3 f3;
        av3 v3;
        nv3 g2;
        av3 v4;
        av3 v5;
        String D;
        av3 o4;
        ou3 f4;
        av3 av3Var2;
        nv3 g3;
        av3 v6;
        ou3 f5;
        av3 av3Var3;
        av3 o5;
        av3 o6;
        ou3 f6;
        av3 av3Var4;
        nv3 g4;
        av3 o7;
        av3 av3Var5;
        nv3 g5;
        av3 o8;
        ou3 f7;
        av3 av3Var6;
        nv3 g6;
        av3 v7;
        av3 v8;
        av3 v9 = nv3Var.v("contentType");
        if (v9 == null || (h = h(v9)) == null) {
            return null;
        }
        if (!cr3.a(h, "LOCKUP_CONTENT_TYPE_PLAYLIST") && !cr3.a(h, "LOCKUP_CONTENT_TYPE_PODCAST") && !cr3.a(h, "LOCKUP_CONTENT_TYPE_VIDEO")) {
            return null;
        }
        av3 o9 = o(nv3Var, "contentImage", "collectionThumbnailViewModel", "primaryThumbnail", "thumbnailViewModel");
        if (o9 == null) {
            o9 = o(nv3Var, "contentImage", "thumbnailViewModel");
        }
        if (o9 != null) {
            nv3Var2 = g(o9);
        } else {
            nv3Var2 = null;
        }
        if (nv3Var2 != null && (v8 = nv3Var2.v("overlays")) != null) {
            ou3Var = f(v8);
        } else {
            ou3Var = null;
        }
        if (ou3Var != null && (av3Var5 = (av3) CollectionsKt___CollectionsKt.Y(ou3Var)) != null && (g5 = g(av3Var5)) != null && (o8 = o(g5, "thumbnailOverlayBadgeViewModel", "thumbnailBadges")) != null && (f7 = f(o8)) != null && (av3Var6 = (av3) CollectionsKt___CollectionsKt.Y(f7)) != null && (g6 = g(av3Var6)) != null && (v7 = g6.v("thumbnailBadgeViewModel")) != null) {
            nv3Var3 = g(v7);
        } else {
            nv3Var3 = null;
        }
        if (nv3Var3 != null && (o6 = o(nv3Var3, "icon", "sources")) != null && (f6 = f(o6)) != null && (av3Var4 = (av3) CollectionsKt___CollectionsKt.Y(f6)) != null && (g4 = g(av3Var4)) != null && (o7 = o(g4, "clientResource", "imageName")) != null) {
            str = h(o7);
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 76348) {
                num = hashCode != 920766657 ? 1 : 1;
            } else if (str.equals("MIX")) {
                num = 5;
            }
            if (num != null || (v = nv3Var.v("contentId")) == null || (h2 = h(v)) == null) {
                return null;
            }
            av3 o10 = o(nv3Var, TtmlNode.TAG_METADATA, "lockupMetadataViewModel");
            if (o10 != null) {
                nv3Var4 = g(o10);
            } else {
                nv3Var4 = null;
            }
            String str9 = (nv3Var4 == null || (o5 = o(nv3Var4, "title", "content")) == null || (str9 = D(o5)) == null) ? "" : "";
            String str10 = "";
            if (nv3Var4 == null || (o4 = o(nv3Var4, TtmlNode.TAG_METADATA, "contentMetadataViewModel", "metadataRows")) == null || (f4 = f(o4)) == null || (av3Var2 = (av3) CollectionsKt___CollectionsKt.Y(f4)) == null || (g3 = g(av3Var2)) == null || (v6 = g3.v("metadataParts")) == null || (f5 = f(v6)) == null || (av3Var3 = (av3) CollectionsKt___CollectionsKt.Y(f5)) == null) {
                str2 = "thumbnailBadgeViewModel";
                str3 = null;
            } else {
                str3 = A(av3Var3);
                str2 = "thumbnailBadgeViewModel";
            }
            if (num.intValue() == 1) {
                if (nv3Var3 != null && (v5 = nv3Var3.v("text")) != null && (D = D(v5)) != null) {
                    str10 = D;
                }
                i = (int) com.snaptube.premium.search.plugin.b.a(str10);
            } else {
                i = 0;
            }
            av3 o11 = o(nv3Var, "rendererContext", "commandContext", "onTap");
            if (o11 != null) {
                nv3Var5 = g(o11);
            } else {
                nv3Var5 = null;
            }
            if (nv3Var5 != null && (v3 = nv3Var5.v("innertubeCommand")) != null && (g2 = g(v3)) != null && (v4 = g2.v("clickTrackingParams")) != null) {
                str4 = h(v4);
            } else {
                str4 = null;
            }
            String f8 = ib9.f(str4, h2);
            if (nv3Var2 != null && (o3 = o(nv3Var2, AppearanceType.IMAGE, "sources")) != null && (f3 = f(o3)) != null) {
                picture = Y(f3);
            } else {
                picture = null;
            }
            nv3 nv3Var6 = nv3Var2;
            if (num.intValue() == 1) {
                PlayList playList = new PlayList();
                playList.setTitle(str9);
                playList.setAuthor(str3);
                playList.setVideoCount(Integer.valueOf(i));
                playList.setPlayListId(f8);
                playList.setPicture(picture);
                if (!pc1.g(playList)) {
                    playList = null;
                }
                if (playList != null) {
                    return SearchResult.entityBuilder().h(playList).b();
                }
                return null;
            } else if (num.intValue() == 5) {
                Mix mix = new Mix();
                mix.setTitle(str9);
                mix.setPlaylistId(h2);
                if (nv3Var5 != null) {
                    str7 = y(nv3Var5, "innertubeCommand", false, 2, null);
                } else {
                    str7 = null;
                }
                mix.setUrl(str7);
                mix.setSubtitle(str3);
                if (nv3Var5 != null && (o2 = o(nv3Var5, "innertubeCommand", "watchEndpoint", IntentUtil.KEY_SNAPTUBE_VIDEO_ID)) != null) {
                    str8 = D(o2);
                } else {
                    str8 = null;
                }
                mix.setVideoId(str8);
                mix.setPicture(picture);
                if (!pc1.f(mix)) {
                    mix = null;
                }
                if (mix != null) {
                    return SearchResult.entityBuilder().g(mix).b();
                }
                return null;
            } else if (num.intValue() == 0) {
                Video video = new Video();
                video.setDetailParam("independent-search");
                video.setTitle(str9);
                video.setPictures(picture);
                video.setDownloadUrl(ib9.i(h2));
                video.setPlayCount(0L);
                video.setTotalEpisodesNum(1);
                if (nv3Var4 != null && (t2 = t(nv3Var4, TtmlNode.TAG_METADATA, "contentMetadataViewModel", "metadataRows")) != null && (f = f(t2)) != null && (r = f.r(1)) != null && (g = g(r)) != null && (v2 = g.v("metadataParts")) != null && (f2 = f(v2)) != null && (av3Var = (av3) CollectionsKt___CollectionsKt.Y(f2)) != null) {
                    str5 = A(av3Var);
                } else {
                    str5 = null;
                }
                video.setViewCountText(str5);
                VideoEpisode videoEpisode = new VideoEpisode();
                videoEpisode.setTitle(video.getTitle());
                if (nv3Var6 != null && (t = t(nv3Var6, "overlays", "thumbnailOverlayBadgeViewModel", "thumbnailBadges", str2, "text")) != null) {
                    str6 = D(t);
                } else {
                    str6 = null;
                }
                videoEpisode.setDuration(str6);
                videoEpisode.setEpisodeNum(1);
                List<VideoEpisode> singletonList = Collections.singletonList(videoEpisode);
                PlayInfo playInfo = new PlayInfo();
                if (str3 == null) {
                    str3 = "youtube";
                }
                playInfo.setProvider(str3);
                playInfo.setUrlsList(Collections.singletonList(video.getDownloadUrl()));
                videoEpisode.setPlayInfosList(Collections.singletonList(playInfo));
                video.setVideoEpisodesList(singletonList);
                if (!pc1.m(video)) {
                    video = null;
                }
                if (video != null) {
                    return SearchResult.entityBuilder().o(video).b();
                }
                return null;
            } else {
                return null;
            }
        }
        if (cr3.a(h, "LOCKUP_CONTENT_TYPE_VIDEO")) {
            num = 0;
        } else {
            num = null;
        }
        if (num != null) {
            return null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (r1 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.snaptube.search.SearchResult.Entity V(o.nv3 r5) {
        /*
            com.wandoujia.em.common.proto.Mix r0 = new com.wandoujia.em.common.proto.Mix
            r0.<init>()
            java.lang.String r1 = "title"
            o.av3 r1 = r5.v(r1)
            r2 = 0
            if (r1 == 0) goto L18
            java.lang.String r3 = "get(\"title\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L19
        L18:
            r1 = r2
        L19:
            r0.setTitle(r1)
            java.lang.String r1 = "videoCountShortText"
            o.av3 r1 = r5.v(r1)
            if (r1 == 0) goto L2f
            java.lang.String r3 = "get(\"videoCountShortText\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            if (r1 != 0) goto L42
        L2f:
            java.lang.String r1 = "videoCountText"
            o.av3 r1 = r5.v(r1)
            if (r1 == 0) goto L41
            java.lang.String r3 = "get(\"videoCountText\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L42
        L41:
            r1 = r2
        L42:
            r0.setVideoCountText(r1)
            java.lang.String r1 = "playlistId"
            o.av3 r1 = r5.v(r1)
            java.lang.String r3 = "get(\"playlistId\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            r0.setPlaylistId(r1)
            r1 = 0
            r3 = 3
            java.lang.String r1 = y(r5, r2, r1, r3, r2)
            r0.setUrl(r1)
            java.lang.String r1 = "longBylineText"
            o.av3 r1 = r5.v(r1)
            if (r1 == 0) goto L72
            java.lang.String r3 = "get(\"longBylineText\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L73
        L72:
            r1 = r2
        L73:
            r0.setSubtitle(r1)
            java.lang.String r1 = "watchEndpoint"
            java.lang.String r3 = "videoId"
            java.lang.String r4 = "navigationEndpoint"
            java.lang.String[] r1 = new java.lang.String[]{r4, r1, r3}
            o.av3 r1 = o(r5, r1)
            if (r1 == 0) goto L8b
            java.lang.String r1 = D(r1)
            goto L8c
        L8b:
            r1 = r2
        L8c:
            r0.setVideoId(r1)
            r1 = 1
            com.wandoujia.em.common.proto.Picture r5 = s(r5, r2, r1, r2)
            r0.setPicture(r5)
            boolean r5 = o.pc1.f(r0)
            if (r5 == 0) goto L9e
            goto L9f
        L9e:
            r0 = r2
        L9f:
            if (r0 == 0) goto Lad
            com.snaptube.search.SearchResult$Entity$a r5 = com.snaptube.search.SearchResult.entityBuilder()
            com.snaptube.search.SearchResult$Entity$a r5 = r5.g(r0)
            com.snaptube.search.SearchResult$Entity r2 = r5.b()
        Lad:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.V(o.nv3):com.snaptube.search.SearchResult$Entity");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e5, code lost:
        if (r6 == null) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.snaptube.search.SearchResult.Entity W(o.nv3 r6) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.W(o.nv3):com.snaptube.search.SearchResult$Entity");
    }

    public static final String X(YouTubeProtocol$Continuation youTubeProtocol$Continuation) {
        cr3.f(youTubeProtocol$Continuation, "<this>");
        String encode = Uri.encode(youTubeProtocol$Continuation.click_tracking_params);
        String encode2 = Uri.encode(youTubeProtocol$Continuation.continuation);
        return encode + "#" + encode2;
    }

    public static final Picture Y(ou3 ou3Var) {
        List<String> list;
        List<String> list2;
        Picture picture = new Picture();
        List<String> list3 = null;
        if (ou3Var.size() > 0) {
            av3 r = ou3Var.r(0);
            if (r != null) {
                cr3.e(r, "get(0)");
                String m = m(r);
                if (m != null) {
                    list2 = uu0.d(m);
                    picture.setSmallsList(list2);
                }
            }
            list2 = null;
            picture.setSmallsList(list2);
        }
        if (ou3Var.size() > 1) {
            av3 r2 = ou3Var.r(1);
            if (r2 != null) {
                cr3.e(r2, "get(1)");
                String m2 = m(r2);
                if (m2 != null) {
                    list = uu0.d(m2);
                    picture.setMiddlesList(list);
                }
            }
            list = null;
            picture.setMiddlesList(list);
        }
        if (ou3Var.size() > 2) {
            av3 r3 = ou3Var.r(ou3Var.size() - 1);
            if (r3 != null) {
                cr3.e(r3, "get(size() - 1)");
                String m3 = m(r3);
                if (m3 != null) {
                    list3 = uu0.d(m3);
                }
            }
            picture.setLargesList(list3);
        }
        return picture;
    }

    public static final SearchResult.Entity Z(nv3 nv3Var) {
        String str;
        String str2;
        String h;
        av3 o2;
        String h2;
        PlayList playList = new PlayList();
        av3 v = nv3Var.v("title");
        if (v != null) {
            str = D(v);
        } else {
            str = null;
        }
        playList.setTitle(str);
        av3 v2 = nv3Var.v("shortBylineText");
        if (v2 == null || (str2 = D(v2)) == null) {
            av3 v3 = nv3Var.v("longBylineText");
            if (v3 != null) {
                str2 = D(v3);
            } else {
                str2 = null;
            }
        }
        playList.setAuthor(str2);
        av3 v4 = nv3Var.v("videoCountText");
        playList.setVideoCount(Integer.valueOf((int) com.snaptube.premium.search.plugin.b.a((v4 == null || (r1 = D(v4)) == null) ? "" : "")));
        av3 v5 = nv3Var.v("playlistId");
        if (v5 == null || (h = h(v5)) == null || (o2 = o(nv3Var, "navigationEndpoint", "clickTrackingParams")) == null || (h2 = h(o2)) == null) {
            return null;
        }
        playList.setPlayListId(ib9.f(h2, h));
        playList.setPicture(s(nv3Var, null, 1, null));
        if (!pc1.g(playList)) {
            return null;
        }
        return SearchResult.entityBuilder().h(playList).b();
    }

    public static final SearchResult.Entity a0(nv3 nv3Var) {
        String str;
        String str2;
        String str3;
        av3 av3Var;
        cr3.f(nv3Var, "<this>");
        PlaylistInfo playlistInfo = new PlaylistInfo();
        av3 v = nv3Var.v("title");
        String str4 = null;
        if (v != null) {
            cr3.e(v, "get(\"title\")");
            str = D(v);
        } else {
            str = null;
        }
        playlistInfo.setTitle(str);
        av3 v2 = nv3Var.v("ownerText");
        if (v2 != null) {
            cr3.e(v2, "get(\"ownerText\")");
            str2 = D(v2);
        } else {
            str2 = null;
        }
        playlistInfo.setAuthor(str2);
        av3 v3 = nv3Var.v("viewCountText");
        if (v3 != null) {
            cr3.e(v3, "get(\"viewCountText\")");
            str3 = D(v3);
        } else {
            str3 = null;
        }
        playlistInfo.setViewCountText(str3);
        av3 v4 = nv3Var.v("numVideosText");
        if (v4 != null) {
            cr3.e(v4, "get(\"numVideosText\")");
            String D = D(v4);
            if (D != null) {
                str4 = D;
                playlistInfo.setNumVideosText(str4);
                playlistInfo.setVideoCount(I(nv3Var));
                return SearchResult.entityBuilder().i(playlistInfo).b();
            }
        }
        av3 v5 = nv3Var.v("stats");
        if (v5 != null) {
            cr3.e(v5, "get(\"stats\")");
            ou3 f = f(v5);
            if (f != null && (av3Var = (av3) CollectionsKt___CollectionsKt.Y(f)) != null) {
                str4 = D(av3Var);
            }
        }
        playlistInfo.setNumVideosText(str4);
        playlistInfo.setVideoCount(I(nv3Var));
        return SearchResult.entityBuilder().i(playlistInfo).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
        if (r2 == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.snaptube.search.SearchResult.Entity b0(o.nv3 r7) {
        /*
            com.wandoujia.em.common.proto.ReelShelf r0 = new com.wandoujia.em.common.proto.ReelShelf
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "title"
            o.av3 r2 = r7.v(r2)
            r3 = 0
            if (r2 == 0) goto L1e
            java.lang.String r4 = "get(\"title\")"
            o.cr3.e(r2, r4)
            java.lang.String r2 = D(r2)
            if (r2 != 0) goto L36
        L1e:
            java.lang.String r2 = "headline"
            java.lang.String r4 = "content"
            java.lang.String r5 = "header"
            java.lang.String r6 = "sectionHeaderViewModel"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r2, r4}
            o.av3 r2 = o(r7, r2)
            if (r2 == 0) goto L35
            java.lang.String r2 = D(r2)
            goto L36
        L35:
            r2 = r3
        L36:
            r0.setTitle(r2)
            java.lang.String r2 = "items"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            o.av3 r2 = o(r7, r2)
            if (r2 != 0) goto L4f
            java.lang.String r2 = "contents"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            o.av3 r2 = o(r7, r2)
        L4f:
            if (r2 == 0) goto L7e
            o.ou3 r7 = f(r2)
            if (r7 == 0) goto L7e
            java.util.Iterator r7 = r7.iterator()
        L5b:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L7e
            java.lang.Object r2 = r7.next()
            o.av3 r2 = (o.av3) r2
            java.lang.String r4 = "it"
            o.cr3.e(r2, r4)
            o.nv3 r2 = g(r2)
            if (r2 == 0) goto L5b
            java.lang.String r4 = "search_videos"
            com.snaptube.search.SearchResult$Entity r2 = O(r2, r4)
            if (r2 == 0) goto L5b
            r1.add(r2)
            goto L5b
        L7e:
            java.util.ArrayList r7 = new java.util.ArrayList
            r2 = 10
            int r2 = o.wu0.t(r1, r2)
            r7.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L8d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La1
            java.lang.Object r2 = r1.next()
            com.snaptube.search.SearchResult$Entity r2 = (com.snaptube.search.SearchResult.Entity) r2
            com.wandoujia.em.common.proto.Video r2 = r2.getVideo()
            r7.add(r2)
            goto L8d
        La1:
            r0.setItemsList(r7)
            boolean r7 = o.pc1.h(r0)
            if (r7 == 0) goto Lab
            goto Lac
        Lab:
            r0 = r3
        Lac:
            if (r0 == 0) goto Lba
            com.snaptube.search.SearchResult$Entity$a r7 = com.snaptube.search.SearchResult.entityBuilder()
            com.snaptube.search.SearchResult$Entity$a r7 = r7.k(r0)
            com.snaptube.search.SearchResult$Entity r3 = r7.b()
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.b0(o.nv3):com.snaptube.search.SearchResult$Entity");
    }

    public static final SearchResult.Entity c0(nv3 nv3Var) {
        String str;
        String str2;
        nv3 nv3Var2;
        SubscribeButton subscribeButton;
        String str3;
        String str4 = null;
        String y = y(nv3Var, "titleNavigationEndpoint", false, 2, null);
        if (y == null || wq7.A(y)) {
            return null;
        }
        if (gb9.j(y)) {
            PlaylistRichHeader playlistRichHeader = new PlaylistRichHeader();
            av3 v = nv3Var.v("title");
            if (v != null) {
                cr3.e(v, "get(\"title\")");
                str3 = D(v);
            } else {
                str3 = null;
            }
            playlistRichHeader.setTitle(str3);
            av3 v2 = nv3Var.v("subtitle");
            if (v2 != null) {
                cr3.e(v2, "get(\"subtitle\")");
                str4 = D(v2);
            }
            playlistRichHeader.setSubtitle(str4);
            playlistRichHeader.setUrl(y);
            return SearchResult.entityBuilder().j(playlistRichHeader).b();
        } else if (!gb9.m(y)) {
            return null;
        } else {
            RichHeader richHeader = new RichHeader();
            av3 v3 = nv3Var.v("title");
            if (v3 != null) {
                cr3.e(v3, "get(\"title\")");
                str = D(v3);
            } else {
                str = null;
            }
            richHeader.setTitle(str);
            av3 v4 = nv3Var.v("subtitle");
            if (v4 != null) {
                cr3.e(v4, "get(\"subtitle\")");
                str2 = D(v4);
            } else {
                str2 = null;
            }
            richHeader.setSubtitle(str2);
            richHeader.setAvatar(r(nv3Var, "avatar"));
            richHeader.setUrl(y);
            av3 o2 = o(nv3Var, "callToActionButton", "subscribeButtonRenderer");
            if (o2 != null) {
                nv3Var2 = g(o2);
            } else {
                nv3Var2 = null;
            }
            if (nv3Var2 != null) {
                subscribeButton = i0(nv3Var2);
            } else {
                subscribeButton = null;
            }
            richHeader.setSubscribeButton(subscribeButton);
            if (!pc1.i(richHeader)) {
                richHeader = null;
            }
            if (richHeader == null) {
                return null;
            }
            return SearchResult.entityBuilder().l(richHeader).b();
        }
    }

    public static final Boolean d(av3 av3Var) {
        try {
            return Boolean.valueOf(av3Var.a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final SearchRecommend d0(nv3 nv3Var) {
        String str;
        SearchRecommend searchRecommend = new SearchRecommend();
        searchRecommend.setThumbnail(s(nv3Var, null, 1, null));
        av3 v = nv3Var.v("query");
        if (v != null) {
            cr3.e(v, "get(\"query\")");
            str = D(v);
        } else {
            str = null;
        }
        searchRecommend.setQuery(str);
        searchRecommend.setUrl(y(nv3Var, "searchEndpoint", false, 2, null));
        if (!pc1.j(searchRecommend)) {
            return null;
        }
        return searchRecommend;
    }

    public static final Integer e(av3 av3Var) {
        try {
            return Integer.valueOf(av3Var.e());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        if (r4 == null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.wandoujia.em.common.proto.ServiceEndpoint e0(o.nv3 r4) {
        /*
            com.wandoujia.em.common.proto.ServiceEndpoint r0 = new com.wandoujia.em.common.proto.ServiceEndpoint
            r0.<init>()
            java.lang.String r1 = r4.toString()
            r0.setData(r1)
            java.lang.String r1 = "commandMetadata"
            java.lang.String r2 = "webCommandMetadata"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            o.av3 r4 = o(r4, r1)
            r1 = 0
            if (r4 == 0) goto L20
            o.nv3 r4 = g(r4)
            goto L21
        L20:
            r4 = r1
        L21:
            com.wandoujia.em.common.proto.WebCommandMetadata r2 = new com.wandoujia.em.common.proto.WebCommandMetadata
            r2.<init>()
            if (r4 == 0) goto L39
            java.lang.String r3 = "url"
            o.av3 r3 = r4.v(r3)
            if (r3 == 0) goto L39
            java.lang.String r1 = "get(\"url\")"
            o.cr3.e(r3, r1)
            java.lang.String r1 = D(r3)
        L39:
            r2.setUrl(r1)
            if (r4 == 0) goto L51
            java.lang.String r1 = "sendPost"
            o.av3 r4 = r4.v(r1)
            if (r4 == 0) goto L51
            java.lang.String r1 = "get(\"sendPost\")"
            o.cr3.e(r4, r1)
            java.lang.Boolean r4 = d(r4)
            if (r4 != 0) goto L53
        L51:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
        L53:
            r2.setSendPost(r4)
            r0.setWebCommandMetadata(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.e0(o.nv3):com.wandoujia.em.common.proto.ServiceEndpoint");
    }

    public static final ou3 f(av3 av3Var) {
        cr3.f(av3Var, "<this>");
        if (av3Var.l()) {
            return av3Var.f();
        }
        return null;
    }

    public static final SearchResult.Entity f0(nv3 nv3Var) {
        String str;
        ou3<av3> f;
        SearchResult.Entity O;
        cr3.f(nv3Var, "<this>");
        Shelf shelf = new Shelf();
        ArrayList<SearchResult.Entity> arrayList = new ArrayList();
        av3 v = nv3Var.v("title");
        if (v != null) {
            cr3.e(v, "get(\"title\")");
            str = D(v);
        } else {
            str = null;
        }
        shelf.setTitle(str);
        av3 t = t(nv3Var, "content", "items");
        if (t != null && (f = f(t)) != null) {
            for (av3 av3Var : f) {
                cr3.e(av3Var, "it");
                nv3 g = g(av3Var);
                if (g != null && (O = O(g, "search_videos")) != null) {
                    arrayList.add(O);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (SearchResult.Entity entity : arrayList) {
            arrayList2.add(entity.getVideo());
        }
        shelf.setItemsList(arrayList2);
        if (!pc1.k(shelf)) {
            shelf = null;
        }
        if (shelf == null) {
            return null;
        }
        return SearchResult.entityBuilder().m(shelf).b();
    }

    public static final nv3 g(av3 av3Var) {
        cr3.f(av3Var, "<this>");
        if (av3Var.n()) {
            return av3Var.g();
        }
        return null;
    }

    public static final SearchResult.Entity g0(nv3 nv3Var) {
        String str;
        cr3.f(nv3Var, "<this>");
        String B = B(nv3Var);
        if (B == null || wq7.A(B)) {
            return null;
        }
        Video video = new Video();
        video.setDetailParam("independent-search");
        video.setDownloadUrl("https://www.youtube.com" + B);
        av3 v = nv3Var.v("title");
        if (v == null || (str = D(v)) == null) {
            av3 v2 = nv3Var.v("headline");
            if (v2 != null) {
                str = D(v2);
            } else {
                str = null;
            }
        }
        video.setTitle(str);
        video.setPlayCount(0L);
        av3 v3 = nv3Var.v("viewCountText");
        video.setViewCountText((v3 == null || (r0 = D(v3)) == null) ? "" : "");
        video.setPictures(s(nv3Var, null, 1, null));
        video.setThumbnail(w(nv3Var, null, 1, null));
        if (!pc1.m(video)) {
            return null;
        }
        return SearchResult.entityBuilder().o(video).b();
    }

    public static final String h(av3 av3Var) {
        try {
            return av3Var.k();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final SearchResult.Entity h0(nv3 nv3Var) {
        nv3 nv3Var2;
        String str;
        nv3 nv3Var3;
        av3 o2;
        String D;
        av3 o3;
        av3 v;
        av3 o4 = o(nv3Var, "onTap", "innertubeCommand", "reelWatchEndpoint");
        if (o4 != null) {
            nv3Var2 = g(o4);
        } else {
            nv3Var2 = null;
        }
        if (nv3Var2 != null && (v = nv3Var2.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)) != null) {
            str = D(v);
        } else {
            str = null;
        }
        if (str == null || wq7.A(str)) {
            return null;
        }
        av3 v2 = nv3Var.v("overlayMetadata");
        if (v2 != null) {
            nv3Var3 = g(v2);
        } else {
            nv3Var3 = null;
        }
        Video video = new Video();
        video.setDetailParam("independent-search");
        video.setDownloadUrl("https://www.youtube.com/shorts/" + str);
        String str2 = "";
        video.setTitle((nv3Var3 == null || (o3 = o(nv3Var3, "primaryText", "content")) == null || (r5 = D(o3)) == null) ? "" : "");
        video.setPlayCount(0L);
        if (nv3Var3 != null && (o2 = o(nv3Var3, "secondaryText", "content")) != null && (D = D(o2)) != null) {
            str2 = D;
        }
        video.setViewCountText(str2);
        video.setPictures(s(nv3Var2, null, 1, null));
        video.setThumbnail(w(nv3Var2, null, 1, null));
        VideoEpisode videoEpisode = new VideoEpisode();
        videoEpisode.setTitle(video.getTitle());
        videoEpisode.setEpisodeNum(1);
        videoEpisode.setDuration(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        PlayInfo playInfo = new PlayInfo();
        playInfo.setProvider("youtube");
        playInfo.setUrlsList(Collections.singletonList(video.getDownloadUrl()));
        videoEpisode.setPlayInfosList(Collections.singletonList(playInfo));
        video.setVideoEpisodesList(Collections.singletonList(videoEpisode));
        if (!pc1.m(video)) {
            return null;
        }
        return SearchResult.entityBuilder().o(video).b();
    }

    public static final SearchResult.Entity i(PlaylistRichHeader playlistRichHeader, SingleHeroMix singleHeroMix, int i) {
        String str;
        String str2;
        String str3;
        Picture picture = null;
        if (playlistRichHeader == null && singleHeroMix == null) {
            return null;
        }
        PlaylistRichHeader playlistRichHeader2 = new PlaylistRichHeader();
        if (playlistRichHeader != null) {
            str = playlistRichHeader.getTitle();
        } else {
            str = null;
        }
        playlistRichHeader2.setTitle(str);
        if (playlistRichHeader != null) {
            str2 = playlistRichHeader.getSubtitle();
        } else {
            str2 = null;
        }
        playlistRichHeader2.setSubtitle(str2);
        if (playlistRichHeader != null) {
            str3 = playlistRichHeader.getUrl();
        } else {
            str3 = null;
        }
        playlistRichHeader2.setUrl(str3);
        if (singleHeroMix != null) {
            picture = singleHeroMix.getThumbnail();
        }
        playlistRichHeader2.setThumbnail(picture);
        playlistRichHeader2.setVideoCountText(String.valueOf(i));
        return SearchResult.entityBuilder().j(playlistRichHeader2).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        if (r1 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r1 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r1 == null) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.wandoujia.em.common.proto.SubscribeButton i0(o.nv3 r6) {
        /*
            com.wandoujia.em.common.proto.SubscribeButton r0 = new com.wandoujia.em.common.proto.SubscribeButton
            r0.<init>()
            java.lang.String r1 = "buttonText"
            o.av3 r1 = r6.v(r1)
            r2 = 0
            if (r1 == 0) goto L19
            java.lang.String r3 = "get(\"buttonText\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            if (r1 != 0) goto L2c
        L19:
            java.lang.String r1 = "text"
            o.av3 r1 = r6.v(r1)
            if (r1 == 0) goto L2b
            java.lang.String r3 = "get(\"text\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L2c
        L2b:
            r1 = r2
        L2c:
            r0.setButtonText(r1)
            java.lang.String r1 = "subscribed"
            o.av3 r1 = r6.v(r1)
            if (r1 == 0) goto L42
            java.lang.String r3 = "get(\"subscribed\")"
            o.cr3.e(r1, r3)
            java.lang.Boolean r1 = d(r1)
            if (r1 != 0) goto L44
        L42:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L44:
            r0.setSubscribed(r1)
            java.lang.String r1 = "enabled"
            o.av3 r1 = r6.v(r1)
            if (r1 == 0) goto L5a
            java.lang.String r3 = "get(\"enabled\")"
            o.cr3.e(r1, r3)
            java.lang.Boolean r1 = d(r1)
            if (r1 != 0) goto L5c
        L5a:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L5c:
            r0.setEnabled(r1)
            java.lang.String r1 = "channelId"
            o.av3 r1 = r6.v(r1)
            if (r1 == 0) goto L71
            java.lang.String r3 = "get(\"channelId\")"
            o.cr3.e(r1, r3)
            java.lang.String r1 = D(r1)
            goto L72
        L71:
            r1 = r2
        L72:
            r0.setChannelId(r1)
            java.lang.String r1 = "onSubscribeEndpoints"
            o.av3 r1 = r6.v(r1)
            if (r1 == 0) goto L90
            o.ou3 r1 = f(r1)
            if (r1 == 0) goto L90
            java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.Y(r1)
            o.av3 r1 = (o.av3) r1
            if (r1 == 0) goto L90
            o.nv3 r1 = g(r1)
            goto L91
        L90:
            r1 = r2
        L91:
            if (r1 == 0) goto L98
            com.wandoujia.em.common.proto.ServiceEndpoint r1 = e0(r1)
            goto L99
        L98:
            r1 = r2
        L99:
            r0.setSubscribeEndpoint(r1)
            java.lang.String r1 = "confirmButton"
            java.lang.String r3 = "serviceEndpoint"
            java.lang.String r4 = "onUnsubscribeEndpoints"
            java.lang.String r5 = "signalServiceEndpoint"
            java.lang.String[] r1 = new java.lang.String[]{r4, r5, r1, r3}
            o.av3 r6 = t(r6, r1)
            if (r6 == 0) goto Lb3
            o.nv3 r6 = g(r6)
            goto Lb4
        Lb3:
            r6 = r2
        Lb4:
            if (r6 == 0) goto Lba
            com.wandoujia.em.common.proto.ServiceEndpoint r2 = e0(r6)
        Lba:
            r0.setUnsubscribeEndpoint(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.i0(o.nv3):com.wandoujia.em.common.proto.SubscribeButton");
    }

    public static final nv3 j(av3 av3Var, int i) {
        nv3 g;
        av3 v;
        ou3 f;
        av3 r;
        av3 g2 = g(av3Var);
        if (g2 == null) {
            ou3 f2 = f(av3Var);
            if (f2 != null) {
                g2 = (av3) CollectionsKt___CollectionsKt.Y(f2);
            } else {
                g2 = null;
            }
        }
        if (g2 == null || (g = g(g2)) == null || (v = g.v("thumbnails")) == null || (f = f(v)) == null) {
            return null;
        }
        if (f.size() <= i) {
            f = null;
        }
        if (f == null || (r = f.r(i)) == null) {
            return null;
        }
        return g(r);
    }

    public static final SearchResult.Entity j0(nv3 nv3Var) {
        String str;
        String str2;
        String str3;
        String D;
        String str4;
        ou3<av3> f;
        String str5;
        av3 o2;
        Thumbnail thumbnail;
        nv3 g;
        cr3.f(nv3Var, "<this>");
        av3 v = nv3Var.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        if (v != null) {
            str = h(v);
        } else {
            str = null;
        }
        if (str != null && (!wq7.A(str))) {
            Video video = new Video();
            video.setDetailParam("independent-search");
            String B = B(nv3Var);
            if (E(B)) {
                av3 o3 = o(nv3Var, "navigationEndpoint", "reelWatchEndpoint");
                if (o3 != null && (g = g(o3)) != null) {
                    thumbnail = w(g, null, 1, null);
                } else {
                    thumbnail = null;
                }
                video.setThumbnail(thumbnail);
                str2 = "https://www.youtube.com" + B;
            } else {
                str2 = "https://m.youtube.com/watch?v=" + str;
            }
            video.setDownloadUrl(str2);
            av3 v2 = nv3Var.v("title");
            if (v2 == null || (str3 = D(v2)) == null) {
                av3 v3 = nv3Var.v("headline");
                if (v3 != null) {
                    str3 = D(v3);
                } else {
                    str3 = null;
                }
            }
            video.setTitle(str3);
            video.setTotalEpisodesNum(1);
            av3 v4 = nv3Var.v("viewCountText");
            video.setPlayCount(Long.valueOf(com.snaptube.premium.search.plugin.b.a((v4 == null || (r0 = D(v4)) == null) ? "" : "")));
            VideoEpisode videoEpisode = new VideoEpisode();
            videoEpisode.setTitle(video.getTitle());
            av3 v5 = nv3Var.v("lengthText");
            if (v5 != null && (D = D(v5)) != null) {
                videoEpisode.setDuration(D);
                videoEpisode.setEpisodeNum(1);
                List<VideoEpisode> singletonList = Collections.singletonList(videoEpisode);
                PlayInfo playInfo = new PlayInfo();
                av3 v6 = nv3Var.v("shortBylineText");
                if (v6 == null || (str4 = D(v6)) == null) {
                    av3 v7 = nv3Var.v("longBylineText");
                    if (v7 != null) {
                        str4 = D(v7);
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        str4 = "youtube";
                    }
                }
                playInfo.setProvider(str4);
                playInfo.setUrlsList(Collections.singletonList(video.getDownloadUrl()));
                videoEpisode.setPlayInfosList(Collections.singletonList(playInfo));
                video.setVideoEpisodesList(singletonList);
                video.setPictures(s(nv3Var, null, 1, null));
                av3 v8 = nv3Var.v("badges");
                if (v8 != null && (f = f(v8)) != null && (!(f instanceof Collection) || !((Collection) f).isEmpty())) {
                    for (av3 av3Var : f) {
                        cr3.e(av3Var, "it");
                        nv3 g2 = g(av3Var);
                        if (g2 != null && (o2 = o(g2, "metadataBadgeRenderer", TtmlNode.TAG_STYLE)) != null) {
                            str5 = D(o2);
                        } else {
                            str5 = null;
                        }
                        if (cr3.a(str5, VideoDeserializers.LIVE_BADGE_STYLE)) {
                            return null;
                        }
                    }
                }
                if (!pc1.m(video)) {
                    return null;
                }
                return SearchResult.entityBuilder().o(video).b();
            }
        }
        return null;
    }

    public static /* synthetic */ nv3 k(av3 av3Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return j(av3Var, i);
    }

    public static final String l(av3 av3Var, int i) {
        nv3 g;
        av3 v;
        ou3 f;
        av3 r;
        av3 g2 = g(av3Var);
        if (g2 == null) {
            ou3 f2 = f(av3Var);
            if (f2 != null) {
                g2 = (av3) CollectionsKt___CollectionsKt.Y(f2);
            } else {
                g2 = null;
            }
        }
        if (g2 == null || (g = g(g2)) == null || (v = g.v("thumbnails")) == null || (f = f(v)) == null) {
            return null;
        }
        if (f.size() <= i) {
            f = null;
        }
        if (f == null || (r = f.r(i)) == null) {
            return null;
        }
        return m(r);
    }

    public static final String m(av3 av3Var) {
        String str;
        av3 v;
        nv3 g = g(av3Var);
        if (g != null && (v = g.v("url")) != null) {
            str = h(v);
        } else {
            str = null;
        }
        if (str != null && wq7.M(str, "//", false, 2, null)) {
            return "https:" + str;
        }
        return str;
    }

    public static final nv3 n(ou3 ou3Var, String str) {
        cr3.f(ou3Var, "<this>");
        cr3.f(str, "key");
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "this");
            av3 av3Var = (av3) next;
            if (av3Var.n() && av3Var.g().v(str) != null) {
                return av3Var.g();
            }
        }
        return null;
    }

    public static final av3 o(nv3 nv3Var, String... strArr) {
        cr3.f(nv3Var, "<this>");
        cr3.f(strArr, "names");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            if (i < strArr.length - 1) {
                av3 v = nv3Var.v(str);
                if (v == null || (nv3Var = g(v)) == null) {
                    return null;
                }
            } else {
                return nv3Var.v(str);
            }
        }
        return nv3Var;
    }

    public static final List p(ou3 ou3Var, String str) {
        cr3.f(ou3Var, "<this>");
        cr3.f(str, "key");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "this");
            av3 av3Var = (av3) next;
            if (av3Var.n() && av3Var.g().v(str) != null) {
                arrayList.add(av3Var.g().v(str).g());
            }
        }
        return arrayList;
    }

    public static final nv3 q(ou3 ou3Var, String str) {
        cr3.f(ou3Var, "<this>");
        cr3.f(str, "key");
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "this");
            av3 av3Var = (av3) next;
            if (av3Var.n() && av3Var.g().v(str) != null) {
                return av3Var.g().v(str).g();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.wandoujia.em.common.proto.Picture r(o.nv3 r4, java.lang.String r5) {
        /*
            com.wandoujia.em.common.proto.Picture r0 = new com.wandoujia.em.common.proto.Picture
            r0.<init>()
            o.av3 r5 = r4.v(r5)
            if (r5 != 0) goto L11
            java.lang.String r5 = "thumbnails"
            o.av3 r5 = r4.v(r5)
        L11:
            java.lang.String r1 = "videoId"
            o.av3 r4 = r4.v(r1)
            r1 = 0
            if (r4 == 0) goto L24
            java.lang.String r2 = "get(\"videoId\")"
            o.cr3.e(r4, r2)
            java.lang.String r4 = h(r4)
            goto L25
        L24:
            r4 = r1
        L25:
            java.lang.String r2 = "thumbnail"
            if (r5 == 0) goto L3e
            o.cr3.e(r5, r2)
            r3 = 0
            java.lang.String r3 = l(r5, r3)
            if (r3 == 0) goto L3e
            java.lang.String r3 = z(r3, r4)
            if (r3 == 0) goto L3e
            java.util.List r3 = o.uu0.d(r3)
            goto L3f
        L3e:
            r3 = r1
        L3f:
            r0.setSmallsList(r3)
            if (r5 == 0) goto L59
            o.cr3.e(r5, r2)
            r3 = 1
            java.lang.String r3 = l(r5, r3)
            if (r3 == 0) goto L59
            java.lang.String r3 = z(r3, r4)
            if (r3 == 0) goto L59
            java.util.List r3 = o.uu0.d(r3)
            goto L5a
        L59:
            r3 = r1
        L5a:
            r0.setMiddlesList(r3)
            if (r5 == 0) goto L73
            o.cr3.e(r5, r2)
            r2 = 2
            java.lang.String r5 = l(r5, r2)
            if (r5 == 0) goto L73
            java.lang.String r4 = z(r5, r4)
            if (r4 == 0) goto L73
            java.util.List r1 = o.uu0.d(r4)
        L73:
            r0.setLargesList(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d89.r(o.nv3, java.lang.String):com.wandoujia.em.common.proto.Picture");
    }

    public static /* synthetic */ Picture s(nv3 nv3Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Format.Fields.THUMBNAIL;
        }
        return r(nv3Var, str);
    }

    public static final av3 t(av3 av3Var, String... strArr) {
        cr3.f(av3Var, "<this>");
        cr3.f(strArr, "names");
        for (String str : strArr) {
            if (av3Var == null) {
                return null;
            }
            if (av3Var.n()) {
                av3 av3Var2 = null;
                for (Map.Entry entry : av3Var.g().u()) {
                    cr3.e(entry, "obj.entrySet()");
                    av3Var2 = (av3) entry.getValue();
                    if (cr3.a((String) entry.getKey(), str)) {
                        break;
                    }
                    if (av3Var2 != null) {
                        av3Var2 = t(av3Var2, str);
                        continue;
                    } else {
                        av3Var2 = null;
                        continue;
                    }
                    if (av3Var2 != null) {
                        break;
                    }
                }
                av3Var = av3Var2;
            } else if (av3Var.l()) {
                ou3 f = av3Var.f();
                int size = f.size();
                av3 av3Var3 = null;
                for (int i = 0; i < size; i++) {
                    av3 r = f.r(i);
                    if (r != null) {
                        av3Var3 = t(r, str);
                    } else {
                        av3Var3 = null;
                    }
                    if (av3Var3 != null) {
                        break;
                    }
                }
                av3Var = av3Var3;
            } else {
                av3Var = null;
            }
        }
        return av3Var;
    }

    public static final av3 u(av3 av3Var) {
        cr3.f(av3Var, "<this>");
        av3 t = t(av3Var, "response");
        if (t != null) {
            return t;
        }
        return av3Var;
    }

    public static final Thumbnail v(nv3 nv3Var, String str) {
        nv3 nv3Var2;
        String str2;
        Integer num;
        av3 v;
        av3 v2;
        av3 v3;
        Thumbnail thumbnail = new Thumbnail();
        av3 v4 = nv3Var.v(str);
        if (v4 == null) {
            v4 = nv3Var.v("thumbnails");
        }
        Integer num2 = null;
        if (v4 != null) {
            cr3.e(v4, Format.Fields.THUMBNAIL);
            nv3Var2 = k(v4, 0, 1, null);
        } else {
            nv3Var2 = null;
        }
        if (nv3Var2 != null && (v3 = nv3Var2.v("url")) != null) {
            cr3.e(v3, "get(\"url\")");
            str2 = h(v3);
        } else {
            str2 = null;
        }
        if (str2 != null && wq7.M(str2, "//", false, 2, null)) {
            str2 = "https:" + str2;
        }
        thumbnail.setUrl(str2);
        if (nv3Var2 != null && (v2 = nv3Var2.v("width")) != null) {
            cr3.e(v2, "get(\"width\")");
            num = e(v2);
        } else {
            num = null;
        }
        thumbnail.setWidth(num);
        if (nv3Var2 != null && (v = nv3Var2.v("height")) != null) {
            cr3.e(v, "get(\"height\")");
            num2 = e(v);
        }
        thumbnail.setHeight(num2);
        return thumbnail;
    }

    public static /* synthetic */ Thumbnail w(nv3 nv3Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = Format.Fields.THUMBNAIL;
        }
        return v(nv3Var, str);
    }

    public static final String x(nv3 nv3Var, String str, boolean z) {
        nv3 g;
        av3 o2;
        String D;
        av3 v = nv3Var.v(str);
        if (v != null && (g = g(v)) != null && (o2 = o(g, "commandMetadata", "webCommandMetadata", "url")) != null && (D = D(o2)) != null) {
            if (z) {
                return "https://www.youtube.com" + D;
            }
            return D;
        }
        return null;
    }

    public static /* synthetic */ String y(nv3 nv3Var, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "navigationEndpoint";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return x(nv3Var, str, z);
    }

    public static final String z(String str, String str2) {
        if (str2 != null && !wq7.A(str2) && StringsKt__StringsKt.R(str, "i9.ytimg.com", false, 2, null)) {
            return "https://i1.ytimg.com/vi/" + str2 + "/sddefault.jpg";
        }
        return str;
    }
}
