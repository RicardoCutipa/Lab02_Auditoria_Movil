package com.snaptube.mixed_list.util;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.util.ProductionEnv;
import o.hb9;
/* loaded from: classes3.dex */
public enum VideoSource {
    UNKNOWN("", "", -1, -1),
    YOUTUBE(YtbUtil.YOUTUBE_COM, "YouTube", R$drawable.ic_source_youtube, com.snaptube.premium.base.ui.R$drawable.ic_video_source_youtube),
    FACEBOOK("facebook.com", "Facebook", R$drawable.ic_source_facebook, com.snaptube.premium.base.ui.R$drawable.ic_video_source_fb),
    INSTAGRAM("instagram.com", "Instagram", R$drawable.ic_source_instagram, com.snaptube.ui.library.R$drawable.ic_instagram),
    VIMEO("vimeo.com", "Vimeo", R$drawable.ic_source_vimeo, com.snaptube.premium.base.ui.R$drawable.ic_video_source_vimeo),
    MUSICALLY("musical.ly", "Musical.ly", R$drawable.ic_source_musically, com.snaptube.premium.base.ui.R$drawable.ic_video_source_musically);
    
    private final String host;
    private final int icon;
    private final String name;
    private final int whiteIcon;

    VideoSource(String str, String str2, int i, int i2) {
        this.host = str;
        this.name = str2;
        this.icon = i;
        this.whiteIcon = i2;
    }

    public static VideoSource parseSource(String str) {
        VideoSource[] values;
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Video url is null"));
            return UNKNOWN;
        }
        String host = Uri.parse(str).getHost();
        if (hb9.w(host)) {
            return YOUTUBE;
        }
        for (VideoSource videoSource : values()) {
            if (hb9.l(host, videoSource.host)) {
                return videoSource;
            }
        }
        return UNKNOWN;
    }

    public String getHost() {
        return this.host;
    }

    public int getIcon() {
        return this.icon;
    }

    public String getName() {
        return this.name;
    }

    public int getWhiteIcon() {
        return this.whiteIcon;
    }
}
