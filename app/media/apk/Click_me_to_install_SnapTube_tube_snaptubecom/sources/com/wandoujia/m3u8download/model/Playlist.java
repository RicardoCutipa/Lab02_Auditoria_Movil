package com.wandoujia.m3u8download.model;

import android.net.Uri;
import java.io.Serializable;
/* loaded from: classes4.dex */
public class Playlist implements Serializable {
    protected String url;

    public String getResUrl(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.startsWith("http")) {
                return str;
            }
            if (str.startsWith("/")) {
                Uri parse = Uri.parse(this.url);
                return Uri.parse(str).buildUpon().scheme(parse.getScheme()).authority(parse.getAuthority()).build().toString();
            }
            String str2 = this.url;
            String substring = str2.substring(0, str2.lastIndexOf(47) + 1);
            return substring + str;
        }
        return str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
