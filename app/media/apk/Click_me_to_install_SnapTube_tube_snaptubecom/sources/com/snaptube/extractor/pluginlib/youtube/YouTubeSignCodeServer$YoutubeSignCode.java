package com.snaptube.extractor.pluginlib.youtube;

import android.text.TextUtils;
import androidx.annotation.Keep;
import java.io.Serializable;
@Keep
/* loaded from: classes3.dex */
public class YouTubeSignCodeServer$YoutubeSignCode implements Serializable {
    String code;
    String function;
    boolean needUrlDecode;

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.function) && !TextUtils.isEmpty(this.code)) {
            return true;
        }
        return false;
    }
}
