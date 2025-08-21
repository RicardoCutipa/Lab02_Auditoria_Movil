package com.bytedance.sdk.component.adexpress.dynamic.Zd;

import android.text.TextUtils;
import io.intercom.android.sdk.models.carousel.ActionType;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class oA {
    public static final Map<String, Integer> EW;
    private String NP;
    private bTk Zd;
    private String bTk;
    private String lc;
    private bTk oA;

    static {
        HashMap hashMap = new HashMap();
        EW = hashMap;
        hashMap.put("root", 8);
        hashMap.put("footer", 6);
        hashMap.put("empty", 6);
        hashMap.put("title", 0);
        hashMap.put("subtitle", 0);
        hashMap.put("source", 0);
        hashMap.put("score-count", 0);
        hashMap.put("text_star", 0);
        hashMap.put("text", 0);
        hashMap.put("tag-group", 17);
        hashMap.put("app-version", 0);
        hashMap.put("development-name", 0);
        hashMap.put("privacy-detail", 23);
        hashMap.put(AppearanceType.IMAGE, 1);
        hashMap.put("image-wide", 1);
        hashMap.put("image-square", 1);
        hashMap.put("image-long", 1);
        hashMap.put("image-splash", 1);
        hashMap.put("image-cover", 1);
        hashMap.put("app-icon", 1);
        hashMap.put("icon-download", 1);
        hashMap.put("logoad", 4);
        hashMap.put("logounion", 5);
        hashMap.put("logo-union", 9);
        hashMap.put("dislike", 3);
        hashMap.put("close", 3);
        hashMap.put("close-fill", 3);
        hashMap.put("webview-close", 22);
        hashMap.put("feedback-dislike", 12);
        hashMap.put("button", 2);
        hashMap.put("downloadWithIcon", 2);
        hashMap.put("downloadButton", 2);
        hashMap.put("fillButton", 2);
        hashMap.put("laceButton", 2);
        hashMap.put("cardButton", 2);
        hashMap.put("colourMixtureButton", 2);
        hashMap.put("arrowButton", 1);
        hashMap.put("download-progress-button", 2);
        hashMap.put("vessel", 6);
        hashMap.put("image-group", 6);
        hashMap.put("custom-component-vessel", 6);
        hashMap.put("carousel", 24);
        hashMap.put("carousel-vessel", 26);
        hashMap.put("leisure-interact", 25);
        hashMap.put("video-hd", 7);
        hashMap.put("video", 7);
        hashMap.put("video-vd", 7);
        hashMap.put("video-sq", 7);
        hashMap.put("muted", 10);
        hashMap.put("star", 11);
        hashMap.put("skip-countdowns", 19);
        hashMap.put("skip-with-countdowns-skip-btn", 21);
        hashMap.put("skip-with-countdowns-video-countdown", 13);
        hashMap.put("skip-with-countdowns-skip-countdown", 20);
        hashMap.put("skip-with-time", 14);
        hashMap.put("skip-with-time-countdown", 13);
        hashMap.put("skip-with-time-skip-btn", 15);
        hashMap.put(ActionType.SKIP, 27);
        hashMap.put("timedown", 13);
        hashMap.put("icon", 16);
        hashMap.put("scoreCountWithIcon", 6);
        hashMap.put("split-line", 18);
        hashMap.put("creative-playable-bait", 0);
        hashMap.put("score-count-type-2", 0);
        hashMap.put("lottie", 28);
    }

    public int EW() {
        if (TextUtils.isEmpty(this.NP)) {
            return 0;
        }
        if (this.NP.equals("logo")) {
            String str = this.NP + this.lc;
            this.NP = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.NP.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = EW;
        if (map.get(this.NP) != null) {
            return map.get(this.NP).intValue();
        }
        return -1;
    }

    public String NP() {
        return this.NP;
    }

    public String Zd() {
        return this.bTk;
    }

    public int bTk() {
        return this.Zd.ds();
    }

    public String lc() {
        return this.lc;
    }

    public bTk oA() {
        return this.Zd;
    }

    public bTk oIF() {
        return this.oA;
    }

    public String toString() {
        return "DynamicLayoutBrick{type='" + this.NP + "', data='" + this.lc + "', value=" + this.Zd + ", themeValue=" + this.oA + ", dataExtraInfo='" + this.bTk + "'}";
    }

    public void NP(String str) {
        this.lc = str;
    }

    public void lc(String str) {
        this.bTk = str;
    }

    public void NP(bTk btk) {
        this.oA = btk;
    }

    public void EW(String str) {
        this.NP = str;
    }

    public void EW(bTk btk) {
        this.Zd = btk;
    }
}
