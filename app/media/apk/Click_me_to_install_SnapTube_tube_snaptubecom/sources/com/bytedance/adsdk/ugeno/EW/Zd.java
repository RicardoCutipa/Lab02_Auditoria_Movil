package com.bytedance.adsdk.ugeno.EW;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.intercom.android.sdk.views.holder.AttributeType;
/* loaded from: classes.dex */
public enum Zd {
    TRANSLATE("translate", "translation", "point"),
    TRANSLATE_X("translateX", "translationX", AttributeType.FLOAT),
    TRANSLATE_Y("translateY", "translationY", AttributeType.FLOAT),
    ROTATE_X("rotateX", "rotationX", AttributeType.FLOAT),
    ROTATE_Y("rotateY", "rotationY", AttributeType.FLOAT),
    ROTATE_Z("rotateZ", "rotation", AttributeType.FLOAT),
    SCALE("scale", "scale", "point"),
    SCALE_X("scaleX", "scaleX", AttributeType.FLOAT),
    SCALE_Y("scaleY", "scaleY", AttributeType.FLOAT),
    ALPHA("opacity", "alpha", AttributeType.FLOAT),
    BACKGROUND_COLOR(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "int"),
    BORDER_RADIUS("borderRadius", "borderRadius", AttributeType.FLOAT),
    RIPPLE("ripple", "ripple", AttributeType.FLOAT),
    SHINE("shine", "shine", AttributeType.FLOAT);
    
    private final String Jjt;
    private final String Mw;
    private final String PS;

    Zd(String str, String str2, String str3) {
        this.Jjt = str;
        this.Mw = str2;
        this.PS = str3;
    }

    public String EW() {
        return this.Jjt;
    }

    public String NP() {
        return this.Mw;
    }

    public String lc() {
        return this.PS;
    }

    public static Zd EW(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1721943862:
                if (str.equals("translateX")) {
                    c = 0;
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    c = 1;
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = 2;
                    break;
                }
                break;
            case -930826704:
                if (str.equals("ripple")) {
                    c = 3;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 4;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 5;
                    break;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    c = 6;
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = 7;
                    break;
                }
                break;
            case 1287124693:
                if (str.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    c = '\b';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    c = '\t';
                    break;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    c = '\n';
                    break;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    c = 11;
                    break;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    c = '\f';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return TRANSLATE_X;
            case 1:
                return TRANSLATE_Y;
            case 2:
                return ALPHA;
            case 3:
                return RIPPLE;
            case 4:
                return SCALE_X;
            case 5:
                return SCALE_Y;
            case 6:
                return SCALE;
            case 7:
                return TRANSLATE;
            case '\b':
                return BACKGROUND_COLOR;
            case '\t':
                return BORDER_RADIUS;
            case '\n':
                return ROTATE_X;
            case 11:
                return ROTATE_Y;
            case '\f':
                return ROTATE_Z;
            default:
                return TRANSLATE_X;
        }
    }
}
