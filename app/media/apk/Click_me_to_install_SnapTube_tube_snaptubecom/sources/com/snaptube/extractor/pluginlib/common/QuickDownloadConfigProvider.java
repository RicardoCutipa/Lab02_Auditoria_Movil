package com.snaptube.extractor.pluginlib.common;

import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.impl.xvideos.XVideosCodec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.bd7;
import o.gf3;
import o.n53;
/* loaded from: classes3.dex */
public class QuickDownloadConfigProvider implements gf3 {
    public static final String METHOD_GET = "get";
    public static final String METHOD_GET_INSTANCE = "getInstance";
    private static volatile gf3 instance;
    private Object pluginProvider;

    /* loaded from: classes3.dex */
    public static class a {
        public final String a;
        public final List b;

        public a(String str, List list) {
            this.a = str;
            this.b = list;
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (bd7 bd7Var : this.b) {
                if (sb.length() > 0) {
                    sb.append(RequestTimeModel.DELIMITER);
                }
                sb.append(QuickDownloadConfigProvider.siteCodecToJson(bd7Var));
            }
            return String.format("{\"regex\":\"%s\",\"formats\":[%s]}", this.a, sb.toString());
        }
    }

    private List<a> getFormatConfigs() {
        a aVar;
        a aVar2;
        ArrayList arrayList = new ArrayList();
        XVideosCodec xVideosCodec = XVideosCodec.MP4_LOW_QUALITY;
        XVideosCodec xVideosCodec2 = XVideosCodec.MP4_HIGH_QUALITY;
        arrayList.add(new a(".*\\\\.xnxx(?!\\\\.gold).*/video[-\\\\w]+/.*", Arrays.asList(xVideosCodec, xVideosCodec2)));
        arrayList.add(new a(".*.xvideos.*/video[\\\\w.]*/.*", Arrays.asList(xVideosCodec, xVideosCodec2)));
        arrayList.add(new a(".*.tiktok.*/((v/\\\\d+\\\\.html.*)|(.*/video/\\\\d+/?.*))", Arrays.asList(TikTokCodec.CLASSIC_MP3, TikTokCodec.CLASSIC_MP4)));
        if (n53.d()) {
            aVar = new a(".*.(instagram.*|ig.me)/reels?/.*", Arrays.asList(InstagramCodec.CLASSIC_MP3, InstagramCodec.CLASSIC_REEL_VIDEO));
        } else {
            aVar = new a(".*.(instagram.*|ig.me)/reels?/.*", Collections.singletonList(InstagramCodec.CLASSIC_REEL_VIDEO));
        }
        arrayList.add(aVar);
        if (n53.b()) {
            aVar2 = new a(".*.facebook.*/(reel/|share/r/|share/v).*", Arrays.asList(FacebookCodec.FBAudio.Mp4, FacebookCodec.FBAudio.MP3, FacebookCodec.FBVideo.FB_SD_480P, FacebookCodec.FBVideo.FB_HD_720P));
        } else {
            aVar2 = new a(".*.facebook.*/(reel/|share/r/|share/v).*", Arrays.asList(FacebookCodec.FBAudio.Mp4, FacebookCodec.FBVideo.FB_SD, FacebookCodec.FBVideo.FB_HD));
        }
        arrayList.add(aVar2);
        return arrayList;
    }

    public static gf3 getInstance() {
        if (instance == null) {
            synchronized (QuickDownloadConfigProvider.class) {
                try {
                    if (instance == null) {
                        instance = new QuickDownloadConfigProvider();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private String getResultFormPlugin() {
        if (this.pluginProvider == null || QuickDownloadConfigProvider.class.getClassLoader() == this.pluginProvider.getClass().getClassLoader()) {
            return null;
        }
        try {
            return (String) this.pluginProvider.getClass().getMethod(METHOD_GET, null).invoke(this.pluginProvider, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String siteCodecToJson(bd7 bd7Var) {
        return String.format("{\"alias\":\"%s\",\"tag\":\"%s\",\"mime\":\"%s\"}", bd7Var.getAlias(), bd7Var.getTag(), bd7Var.getMime());
    }

    @Override // o.gf3
    public String get() {
        String resultFormPlugin = getResultFormPlugin();
        if (resultFormPlugin != null) {
            return resultFormPlugin;
        }
        StringBuilder sb = new StringBuilder();
        for (a aVar : getFormatConfigs()) {
            if (sb.length() > 0) {
                sb.append(RequestTimeModel.DELIMITER);
            }
            sb.append(aVar.a());
        }
        return String.format("[%s]", sb);
    }

    @Override // o.gf3
    public void loadPlugin(ClassLoader classLoader) {
        try {
            this.pluginProvider = classLoader.loadClass(QuickDownloadConfigProvider.class.getName()).getMethod(METHOD_GET_INSTANCE, null).invoke(null, null);
        } catch (Throwable unused) {
        }
    }
}
