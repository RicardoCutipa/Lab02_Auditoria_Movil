package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.mopub.mraid.ImpressionData;
import com.snaptube.dataadapter.model.Author;
import com.snaptube.dataadapter.model.AuthorAbout;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.library.request.PubnativeAsset;
import o.av3;
import o.c03;
import o.nv3;
import o.ou3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class AuthorDeserializers {
    private static zu3 authorAboutJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.AuthorDeserializers.3
            @Override // o.zu3
            public AuthorAbout deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                List<NavigationEndpoint> arrayList = new ArrayList<>();
                if (g.z("primaryLinks")) {
                    arrayList = YouTubeJsonUtil.parseList(yu3Var, g.w("primaryLinks"), (String) null, NavigationEndpoint.class);
                }
                return AuthorAbout.builder().descriptionLabel(YouTubeJsonUtil.getString(g.v("descriptionLabel"))).description(YouTubeJsonUtil.getString(g.v(PubnativeAsset.DESCRIPTION))).detailsLabel(YouTubeJsonUtil.getString(g.v("detailsLabel"))).countryLabel(YouTubeJsonUtil.getString(g.v("countryLabel"))).country(YouTubeJsonUtil.getString(g.v(ImpressionData.COUNTRY))).statsLabel(YouTubeJsonUtil.getString(g.v("statsLabel"))).joinedText(YouTubeJsonUtil.getString(g.v("joinedDateText"))).viewsText(YouTubeJsonUtil.getString(g.v("viewCountText"))).subscriberCountText(YouTubeJsonUtil.getString(g.v("subscriberCountText"))).primaryLinksLabel(YouTubeJsonUtil.getString(g.v("primaryLinksLabel"))).primaryLinks(arrayList).build();
            }
        };
    }

    private static zu3 authorJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.AuthorDeserializers.1
            @Override // o.zu3
            public Author deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                av3 find;
                boolean z = false;
                z = false;
                z = false;
                z = false;
                if (av3Var.l()) {
                    ou3 f = av3Var.f();
                    for (int i = 0; i < f.size(); i++) {
                        nv3 g = f.r(i).g();
                        NavigationEndpoint navigationEndpoint = (NavigationEndpoint) yu3Var.a(JsonUtil.find(g, "navigationEndpoint"), NavigationEndpoint.class);
                        if (navigationEndpoint != null) {
                            return Author.builder().name(g.v("text").k()).navigationEndpoint(navigationEndpoint).build();
                        }
                    }
                    return null;
                } else if (av3Var.n()) {
                    nv3 g2 = av3Var.g();
                    List<Thumbnail> parseThumbnail = YouTubeJsonUtil.parseThumbnail(g2.v(Format.Fields.THUMBNAIL), yu3Var);
                    if (parseThumbnail == null) {
                        parseThumbnail = YouTubeJsonUtil.parseThumbnail(g2.v("avatar"), yu3Var);
                    }
                    String string = YouTubeJsonUtil.getString(g2.v("title"));
                    String string2 = YouTubeJsonUtil.getString(g2.v("subscriberCountText"));
                    NavigationEndpoint navigationEndpoint2 = (NavigationEndpoint) yu3Var.a(JsonUtil.find(g2, "title", "navigationEndpoint"), NavigationEndpoint.class);
                    if (navigationEndpoint2 == null) {
                        navigationEndpoint2 = (NavigationEndpoint) yu3Var.a(g2.v("navigationEndpoint"), NavigationEndpoint.class);
                    }
                    av3 v = g2.v("subscribeButton");
                    if (v != null && (find = JsonUtil.find(v, "subscribed")) != null && find.o() && find.a()) {
                        z = true;
                    }
                    if (navigationEndpoint2 != null) {
                        SubscribeButton subscribeButton = (SubscribeButton) yu3Var.a(v, SubscribeButton.class);
                        if (TextUtils.isEmpty(string2) && subscribeButton != null) {
                            string2 = subscribeButton.getSubscriberCountText();
                        }
                        return Author.builder().name(string).avatar(parseThumbnail).subscribeButton(subscribeButton).banner(YouTubeJsonUtil.parseThumbnail(g2.v("banner"), yu3Var)).totalSubscribersText(string2).subscribed(z).navigationEndpoint(navigationEndpoint2).build();
                    }
                    return null;
                } else {
                    return null;
                }
            }
        };
    }

    public static void register(c03 c03Var) {
        c03Var.c(Author.class, authorJsonDeserializer()).c(SubscribeButton.class, subscribeButtonJsonDeserializer()).c(AuthorAbout.class, authorAboutJsonDeserializer());
    }

    private static zu3 subscribeButtonJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.AuthorDeserializers.2
            @Override // o.zu3
            public SubscribeButton deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                ServiceEndpoint serviceEndpoint;
                ServiceEndpoint serviceEndpoint2;
                if (av3Var == null || !av3Var.n()) {
                    return null;
                }
                nv3 g = av3Var.g();
                if (g.z("subscribeButtonRenderer")) {
                    g = g.x("subscribeButtonRenderer");
                }
                ou3 w = g.w("onSubscribeEndpoints");
                ou3 w2 = g.w("onUnsubscribeEndpoints");
                int i = 0;
                if (w == null || w2 == null) {
                    return SubscribeButton.builder().subscriberCountText(YouTubeJsonUtil.getString(JsonUtil.find(g, "text"))).enabled(false).build();
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= w.size()) {
                        serviceEndpoint = null;
                        break;
                    }
                    nv3 g2 = w.r(i2).g();
                    if (g2.z("subscribeEndpoint")) {
                        serviceEndpoint = (ServiceEndpoint) yu3Var.a(g2, ServiceEndpoint.class);
                        break;
                    }
                    i2++;
                }
                while (true) {
                    if (i >= w2.size()) {
                        break;
                    }
                    nv3 g3 = w2.r(i).g();
                    if (g3.z("signalServiceEndpoint")) {
                        nv3 findObject = JsonUtil.findObject(g3, "confirmButton", "serviceEndpoint");
                        if (findObject != null) {
                            serviceEndpoint2 = (ServiceEndpoint) yu3Var.a(findObject, ServiceEndpoint.class);
                        }
                    } else {
                        i++;
                    }
                }
                serviceEndpoint2 = null;
                if (serviceEndpoint == null || serviceEndpoint2 == null) {
                    return null;
                }
                return SubscribeButton.builder().enabled(g.v("enabled").a()).subscribed(g.v("subscribed").a()).subscriberCountText(YouTubeJsonUtil.getString(g.v("subscriberCountText"))).subscriberCountWithSubscribeText(YouTubeJsonUtil.getString(g.v("subscriberCountWithSubscribeText"))).subscribeEndpoint(serviceEndpoint).unsubscribeEndpoint(serviceEndpoint2).build();
            }
        };
    }
}
