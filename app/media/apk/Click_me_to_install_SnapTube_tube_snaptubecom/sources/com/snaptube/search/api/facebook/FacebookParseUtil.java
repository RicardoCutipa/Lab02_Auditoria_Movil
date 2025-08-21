package com.snaptube.search.api.facebook;

import com.google.gson.JsonParseException;
import com.snaptube.premium.R;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.api.facebook.pojo.FacebookUser;
import com.snaptube.search.api.facebook.pojo.FacebookVideo;
import com.snaptube.search.api.facebook.pojo.Post;
import com.snaptube.search.api.facebook.pojo.a;
import com.snaptube.search.api.facebook.pojo.response.ClickMetadataModel;
import com.snaptube.search.api.facebook.pojo.response.ClickModel;
import com.snaptube.search.api.facebook.pojo.response.Edge;
import com.snaptube.search.api.facebook.pojo.response.MetaData;
import com.snaptube.search.api.facebook.pojo.response.Payload;
import com.snaptube.search.api.facebook.pojo.response.Profile;
import com.snaptube.search.api.facebook.pojo.response.ProfilePicture;
import com.snaptube.search.api.facebook.pojo.response.RelayRenderingStrategy;
import com.snaptube.search.api.facebook.pojo.response.Story;
import com.snaptube.search.api.facebook.pojo.response.ThumbnailImage;
import com.snaptube.search.api.facebook.pojo.response.VideoClickModel;
import com.snaptube.search.api.facebook.pojo.response.VideoMetadataModel;
import com.snaptube.search.api.facebook.pojo.response.VideoThumbnailModel;
import com.snaptube.search.api.facebook.pojo.response.ViewModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.StringReader;
import java.util.List;
import kotlin.io.TextStreamsKt;
import o.av3;
import o.cr3;
import o.dq7;
import o.g03;
import o.nf1;
import o.nv3;
import o.ou3;
import o.pd1;
import o.qv3;
import o.tu2;
import o.wq7;
import o.yc2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public abstract class FacebookParseUtil {
    public static final Companion a = new Companion(null);

    /* loaded from: classes4.dex */
    public static final class Companion {
        public Companion() {
        }

        public final void a(RelayRenderingStrategy relayRenderingStrategy, a.C0452a c0452a) {
            String str;
            String str2;
            String str3;
            String str4;
            ProfilePicture profilePicture;
            Profile n = yc2.n(relayRenderingStrategy);
            final FacebookUser facebookUser = new FacebookUser(null, null, null, null, null, null, 63, null);
            String str5 = null;
            if (n != null) {
                str = n.getId();
            } else {
                str = null;
            }
            facebookUser.setUserId(str);
            if (n == null || (str2 = n.getUrl()) == null) {
                if (n != null) {
                    str2 = n.getProfileUrl();
                } else {
                    str2 = null;
                }
            }
            facebookUser.setActionUrl(str2);
            if (n == null || (str3 = n.getNickName()) == null) {
                if (n != null) {
                    str3 = n.getName();
                } else {
                    str3 = null;
                }
            }
            facebookUser.setTitle(str3);
            if (n != null) {
                str4 = n.getName();
            } else {
                str4 = null;
            }
            facebookUser.setAuthor(str4);
            if (n != null && (profilePicture = n.getProfilePicture()) != null) {
                str5 = profilePicture.getUri();
            }
            facebookUser.setThumbnail(str5);
            facebookUser.setSubTitle(yc2.o(relayRenderingStrategy));
            d(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookParseUtil$Companion$addUserEntity$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final String invoke() {
                    FacebookUser facebookUser2 = FacebookUser.this;
                    return ">> parseUser facebookUser = " + facebookUser2;
                }
            });
            c0452a.a(facebookUser);
        }

        public final void b(RelayRenderingStrategy relayRenderingStrategy, a.C0452a c0452a) {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            VideoClickModel videoClickModel;
            ClickMetadataModel clickMetadataModel;
            Payload payload;
            String openVideoUri;
            VideoThumbnailModel videoThumbnailModel;
            ThumbnailImage thumbnailImage;
            VideoThumbnailModel videoThumbnailModel2;
            VideoMetadataModel videoMetadataModel;
            Profile videoOwnerProfile;
            VideoMetadataModel videoMetadataModel2;
            VideoMetadataModel videoMetadataModel3;
            ViewModel viewMode = relayRenderingStrategy.getViewMode();
            String str6 = null;
            if (viewMode != null && (videoMetadataModel3 = viewMode.getVideoMetadataModel()) != null) {
                str = videoMetadataModel3.getTitle();
            } else {
                str = null;
            }
            ViewModel viewMode2 = relayRenderingStrategy.getViewMode();
            if (viewMode2 != null && (videoMetadataModel2 = viewMode2.getVideoMetadataModel()) != null) {
                str2 = videoMetadataModel2.getRelativeTimeString();
            } else {
                str2 = null;
            }
            ViewModel viewMode3 = relayRenderingStrategy.getViewMode();
            if (viewMode3 != null && (videoMetadataModel = viewMode3.getVideoMetadataModel()) != null && (videoOwnerProfile = videoMetadataModel.getVideoOwnerProfile()) != null) {
                str3 = videoOwnerProfile.getName();
            } else {
                str3 = null;
            }
            ViewModel viewMode4 = relayRenderingStrategy.getViewMode();
            if (viewMode4 != null && (videoThumbnailModel2 = viewMode4.getVideoThumbnailModel()) != null) {
                str4 = videoThumbnailModel2.getVideoDurationText();
            } else {
                str4 = null;
            }
            ViewModel viewMode5 = relayRenderingStrategy.getViewMode();
            if (viewMode5 != null && (videoThumbnailModel = viewMode5.getVideoThumbnailModel()) != null && (thumbnailImage = videoThumbnailModel.getThumbnailImage()) != null) {
                str5 = thumbnailImage.getUri();
            } else {
                str5 = null;
            }
            ViewModel viewMode6 = relayRenderingStrategy.getViewMode();
            if (viewMode6 != null && (videoClickModel = viewMode6.getVideoClickModel()) != null && (clickMetadataModel = videoClickModel.getClickMetadataModel()) != null && (payload = clickMetadataModel.getPayload()) != null && (openVideoUri = payload.getOpenVideoUri()) != null) {
                if (!wq7.M(openVideoUri, "http", false, 2, null)) {
                    str6 = "https://www.facebook.com" + openVideoUri;
                } else {
                    str6 = openVideoUri;
                }
            }
            String str7 = str6;
            final FacebookVideo facebookVideo = new FacebookVideo(null, null, null, null, null, null, null, 127, null);
            facebookVideo.setTitle(str);
            facebookVideo.setAuthor(str3);
            facebookVideo.setRelativeString(str2);
            facebookVideo.setDurationString(str4);
            facebookVideo.setThumbnail(str5);
            facebookVideo.setDownloadUrl(str7);
            facebookVideo.setActionUrl(str7);
            d(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookParseUtil$Companion$addVideoEntity$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final String invoke() {
                    FacebookVideo facebookVideo2 = FacebookVideo.this;
                    return ">> parseUser facebookUser = " + facebookVideo2;
                }
            });
            c0452a.a(facebookVideo);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.snaptube.premium.search.plugin.log.SearchError c(java.lang.String r8) {
            /*
                r7 = this;
                java.lang.String r0 = "for (;;)"
                r1 = 0
                r2 = 2
                r3 = 0
                boolean r0 = o.wq7.M(r8, r0, r1, r2, r3)
                if (r0 == 0) goto L70
                int r0 = r8.length()
            Lf:
                r2 = -1
                if (r1 >= r0) goto L26
                char r4 = r8.charAt(r1)
                java.lang.String r4 = java.lang.String.valueOf(r4)
                java.lang.String r5 = "{"
                boolean r4 = o.cr3.a(r4, r5)
                if (r4 == 0) goto L23
                goto L27
            L23:
                int r1 = r1 + 1
                goto Lf
            L26:
                r1 = -1
            L27:
                int r0 = r8.length()
                int r0 = r0 + r2
                if (r0 < 0) goto L46
            L2e:
                int r4 = r0 + (-1)
                char r5 = r8.charAt(r0)
                java.lang.String r5 = java.lang.String.valueOf(r5)
                java.lang.String r6 = "}"
                boolean r5 = o.cr3.a(r5, r6)
                if (r5 == 0) goto L41
                goto L47
            L41:
                if (r4 >= 0) goto L44
                goto L46
            L44:
                r0 = r4
                goto L2e
            L46:
                r0 = -1
            L47:
                if (r1 == r2) goto L70
                if (r0 == r2) goto L70
                int r0 = r0 + 1
                java.lang.String r8 = r8.substring(r1, r0)
                java.lang.String r0 = "substring(...)"
                o.cr3.e(r8, r0)
                o.av3 r8 = o.qv3.e(r8)
                o.nv3 r8 = r8.g()
                java.lang.String r0 = "error"
                o.av3 r8 = r8.v(r0)
                int r8 = r8.e()
                r0 = 1357004(0x14b4cc, float:1.901568E-39)
                if (r8 != r0) goto L70
                com.snaptube.premium.search.plugin.log.SearchError r8 = com.snaptube.premium.search.plugin.log.SearchError.LOGIN_DTSG_EXPIRED
                return r8
            L70:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.api.facebook.FacebookParseUtil.Companion.c(java.lang.String):com.snaptube.premium.search.plugin.log.SearchError");
        }

        public final void d(tu2 tu2Var) {
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.d("FacebookParseUtil", (String) tu2Var.invoke());
            }
        }

        public final void e(nv3 nv3Var, a.C0452a c0452a) {
            final nv3 x = nv3Var.x("page_info");
            d(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookParseUtil$Companion$parsePageInfo$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final String invoke() {
                    nv3 nv3Var2 = nv3.this;
                    return ">> parsePageInfo pageInfo = " + nv3Var2;
                }
            });
            if (x != null) {
                String k = x.v("end_cursor").k();
                boolean a = x.v("has_next_page").a();
                c0452a.d(k);
                c0452a.e(Boolean.valueOf(a));
            }
        }

        public final void f(Edge edge, a.C0452a c0452a) {
            RelayRenderingStrategy relayRenderingStrategy = edge.getRelayRenderingStrategy();
            if (relayRenderingStrategy != null) {
                FacebookParseUtil.a.a(relayRenderingStrategy, c0452a);
            }
        }

        public final void g(Edge edge, a.C0452a c0452a) {
            Story story;
            MetaData metaData;
            Profile profile;
            String str;
            String str2;
            String str3;
            long j;
            String str4;
            String str5;
            String str6;
            String k;
            String str7;
            Long c;
            String id;
            String postId;
            ViewModel viewMode;
            ClickModel clickModel;
            Post post = new Post(null, null, null, null, null, null, null, 127, null);
            RelayRenderingStrategy relayRenderingStrategy = edge.getRelayRenderingStrategy();
            List<String> list = null;
            if (relayRenderingStrategy != null && (viewMode = relayRenderingStrategy.getViewMode()) != null && (clickModel = viewMode.getClickModel()) != null) {
                story = clickModel.getStory();
            } else {
                story = null;
            }
            if (story != null) {
                metaData = yc2.k(story);
            } else {
                metaData = null;
            }
            if (story != null) {
                profile = yc2.b(story);
            } else {
                profile = null;
            }
            if (story != null && (postId = story.getPostId()) != null) {
                dq7.c(postId);
            }
            if (profile != null && (id = profile.getId()) != null) {
                dq7.c(id);
            }
            if (story != null) {
                str = yc2.s(story);
            } else {
                str = null;
            }
            if (story != null) {
                str2 = yc2.i(story);
            } else {
                str2 = null;
            }
            if (story != null) {
                str3 = yc2.d(story);
            } else {
                str3 = null;
            }
            if (story != null && (c = yc2.c(story)) != null) {
                j = c.longValue();
            } else {
                j = 0;
            }
            if (story != null) {
                str4 = yc2.g(story);
            } else {
                str4 = null;
            }
            if (str == null) {
                if (str2 == null) {
                    if (str3 == null) {
                        String string = GlobalConfig.getAppContext().getString(R.string.video);
                        if (profile != null) {
                            str7 = profile.getName();
                        } else {
                            str7 = null;
                        }
                        str = string + "@" + str7;
                    } else {
                        str = str3;
                    }
                } else {
                    str = str2;
                }
            }
            post.setTitle(str);
            if (metaData == null || (str5 = yc2.r(metaData)) == null) {
                if (story != null) {
                    str5 = yc2.p(story);
                } else {
                    str5 = null;
                }
            }
            post.setThumbnail(str5);
            if (story != null) {
                str6 = yc2.a(story);
            } else {
                str6 = null;
            }
            post.setActionUrl(str6);
            post.setDownloadUrl(post.getActionUrl());
            if (profile == null || (k = profile.getName()) == null) {
                k = pd1.k(j);
            }
            post.setAuthor(k);
            post.setLikeCount(str4);
            if (story != null) {
                list = yc2.e(story);
            }
            post.setImageList(list);
            c0452a.a(post);
        }

        public final a h(String str) {
            List list;
            nv3 x;
            nv3 nv3Var = null;
            if (str != null) {
                list = TextStreamsKt.e(new StringReader(str));
            } else {
                list = null;
            }
            if (list != null && (!list.isEmpty())) {
                String str2 = (String) list.get(0);
                SearchError c = c(str2);
                if (c == null) {
                    nv3 x2 = qv3.e(str2).g().x("data");
                    if (x2 != null && (x = x2.x("serpResponse")) != null) {
                        nv3Var = x.x("results");
                    }
                    if (nv3Var != null) {
                        return i(nv3Var);
                    }
                } else {
                    throw new SearchException(c);
                }
            }
            throw new JsonParseException("data is null");
        }

        public final a i(nv3 nv3Var) {
            a.C0452a c0452a = new a.C0452a();
            if (nv3Var.z("edges")) {
                ou3<av3> w = nv3Var.w("edges");
                cr3.e(w, "itemList");
                for (av3 av3Var : w) {
                    if (av3Var instanceof nv3) {
                        nv3 nv3Var2 = (nv3) av3Var;
                        final av3 v = nv3Var2.x("node").v("role");
                        Companion companion = FacebookParseUtil.a;
                        companion.d(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookParseUtil$Companion$parseResult$1$1
                            {
                                super(0);
                            }

                            @Override // o.tu2
                            @NotNull
                            public final String invoke() {
                                av3 av3Var2 = av3.this;
                                return ">> itemType = " + av3Var2;
                            }
                        });
                        String k = v.k();
                        if (k != null) {
                            switch (k.hashCode()) {
                                case -1628942639:
                                    if (k.equals("LOCAL_PUBLIC_POSTS")) {
                                        companion.g(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                                case -1065974732:
                                    if (k.equals("VIDEOS_MIXED")) {
                                        companion.k(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                                case -830719321:
                                    if (k.equals("ENTITY_USER")) {
                                        companion.j(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                                case -187475363:
                                    if (k.equals("PUBLIC_POSTS")) {
                                        companion.g(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 12352584:
                                    if (k.equals("ENTITY_PAGES")) {
                                        companion.f(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                                case 1980274130:
                                    if (k.equals("FEED_POSTS")) {
                                        companion.g(companion.l(nv3Var2), c0452a);
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        }
                    }
                }
            }
            e(nv3Var, c0452a);
            return c0452a.b();
        }

        public final void j(Edge edge, a.C0452a c0452a) {
            List<RelayRenderingStrategy> resultRenderingStrategies;
            RelayRenderingStrategy relayRenderingStrategy = edge.getRelayRenderingStrategy();
            if (relayRenderingStrategy != null && (resultRenderingStrategies = relayRenderingStrategy.getResultRenderingStrategies()) != null) {
                for (RelayRenderingStrategy relayRenderingStrategy2 : resultRenderingStrategies) {
                    FacebookParseUtil.a.a(relayRenderingStrategy2, c0452a);
                }
            }
        }

        public final void k(Edge edge, a.C0452a c0452a) {
            List<RelayRenderingStrategy> resultRenderingStrategies;
            RelayRenderingStrategy relayRenderingStrategy = edge.getRelayRenderingStrategy();
            if (relayRenderingStrategy != null && (resultRenderingStrategies = relayRenderingStrategy.getResultRenderingStrategies()) != null) {
                for (RelayRenderingStrategy relayRenderingStrategy2 : resultRenderingStrategies) {
                    FacebookParseUtil.a.b(relayRenderingStrategy2, c0452a);
                }
            }
        }

        public final Edge l(nv3 nv3Var) {
            final Edge edge = (Edge) g03.a(nv3Var.toString(), Edge.class);
            d(new tu2() { // from class: com.snaptube.search.api.facebook.FacebookParseUtil$Companion$toEdge$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final String invoke() {
                    Edge edge2 = Edge.this;
                    return ">> parseResult item = " + edge2;
                }
            });
            cr3.e(edge, "edge");
            return edge;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }
}
