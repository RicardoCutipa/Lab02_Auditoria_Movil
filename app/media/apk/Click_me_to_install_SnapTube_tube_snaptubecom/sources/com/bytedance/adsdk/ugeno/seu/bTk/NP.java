package com.bytedance.adsdk.ugeno.seu.bTk;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
/* loaded from: classes.dex */
public class NP extends lc<EW> {
    protected int Do;
    protected String EW;
    @Deprecated
    private float HYR;
    private int Ig;
    private int JWZ;
    private float Me;
    protected int NP;
    @Deprecated
    private TextUtils.TruncateAt Pfm;
    @Deprecated
    private float Qz;
    private int TTc;
    private TextUtils.TruncateAt TgP;
    private int Ws;
    private boolean YeO;
    private int ZdT;
    private float aKF;
    private float av;
    private float ke;
    private float tKy;
    private int xPu;
    private float xQO;
    private float xS;

    public NP(Context context) {
        super(context);
        this.NP = ViewCompat.MEASURED_STATE_MASK;
        this.aKF = 12.0f;
        this.JWZ = Integer.MAX_VALUE;
        this.Ws = 2;
        this.Do = 3;
        this.TgP = TextUtils.TruncateAt.END;
        this.tKy = -1.0f;
        this.Me = 400.0f;
    }

    private int AJB(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -1178781136) {
            if (hashCode != -1039745817) {
                if (hashCode == 3029637 && str.equals(TtmlNode.BOLD)) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (str.equals("normal")) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (str.equals(TtmlNode.ITALIC)) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                return 2;
            }
            return 0;
        }
        return 1;
    }

    private int YB(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 1;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 17;
            case 1:
                return 3;
            case 2:
                return 5;
            default:
                return 2;
        }
    }

    private void Yx() {
        float f = this.tKy;
        if (f <= 3.0f) {
            ((EW) this.bTk).setLineSpacing(0.0f, f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            int round = Math.round(dZO.EW(this.lc, (f - (this.aKF * 1.2f)) / 2.0f));
            int paddingTop = ((EW) this.bTk).getPaddingTop() + round;
            int paddingBottom = ((EW) this.bTk).getPaddingBottom() + round;
            T t = this.bTk;
            ((EW) t).setPadding(((EW) t).getPaddingLeft(), paddingTop, ((EW) this.bTk).getPaddingRight(), paddingBottom);
            ((EW) this.bTk).setLineHeight(Math.round(dZO.EW(this.lc, this.tKy)));
        }
    }

    private TextUtils.TruncateAt dZO(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case 100571:
                if (str.equals(TtmlNode.END)) {
                    c = 1;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.Pfm = TextUtils.TruncateAt.MIDDLE;
                break;
            case 1:
                this.Pfm = TextUtils.TruncateAt.END;
                break;
            case 2:
                this.Pfm = TextUtils.TruncateAt.START;
                break;
            default:
                this.Pfm = null;
                break;
        }
        return this.Pfm;
    }

    private void lc() {
        ((EW) this.bTk).setLineSpacing(0.0f, this.tKy);
    }

    private TextUtils.TruncateAt seu(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int ypP(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1026963764:
                if (str.equals(TtmlNode.UNDERLINE)) {
                    c = 0;
                    break;
                }
                break;
            case -972521773:
                if (str.equals("strikethrough")) {
                    c = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 8;
            case 1:
                return 16;
            case 2:
            default:
                return Integer.MAX_VALUE;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public EW Zd() {
        EW ew = new EW(this.lc);
        ew.EW(this);
        return ew;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        Typeface create;
        super.NP();
        if (TextUtils.equals("null", this.EW)) {
            this.EW = "";
        }
        oIF(this.EW);
        boolean z = true;
        ((EW) this.bTk).setTextSize(1, this.aKF);
        ((EW) this.bTk).setTextColor(this.NP);
        ((EW) this.bTk).setLines(this.xPu);
        ((EW) this.bTk).setMaxLines(this.JWZ);
        ((EW) this.bTk).setGravity(this.Ws);
        ((EW) this.bTk).setIncludeFontPadding(false);
        EW(this.ZdT);
        if (MsH()) {
            EW(this.TgP);
        } else {
            EW(this.Pfm);
        }
        if (this.tKy > 0.0f) {
            if (MsH()) {
                Yx();
            } else {
                lc();
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            ((EW) this.bTk).setBreakStrategy(0);
        }
        if (MsH()) {
            if (this.YeO) {
                if (this.xQO <= 0.0f) {
                    this.xQO = 1.0E-5f;
                }
                ((EW) this.bTk).setShadowLayer(this.xQO, this.ke, this.av, this.Ig);
            }
        } else {
            ((EW) this.bTk).setShadowLayer(this.xQO, this.Qz, this.HYR, this.Ig);
        }
        int i2 = this.TTc;
        if (i2 == 1) {
            ((EW) this.bTk).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            Typeface typeface = Typeface.DEFAULT;
            int i3 = (int) this.Me;
            if (i2 != 2) {
                z = false;
            }
            create = Typeface.create(typeface, i3, z);
            ((EW) this.bTk).setTypeface(create);
        } else if (this.Me >= 500.0f) {
            ((EW) this.bTk).setTypeface(Typeface.DEFAULT, 1);
        }
        if (dZO.EW(this.lc, this.aKF) > 0.0f) {
            ((EW) this.bTk).setLetterSpacing(this.xS / dZO.EW(this.lc, this.aKF));
        }
    }

    public void oIF(String str) {
        this.EW = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.EW = "";
        }
        ((EW) this.bTk).setText(this.EW);
    }

    public void EW(int i) {
        this.ZdT = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((EW) this.bTk).setPaintFlags(i);
    }

    public void EW(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((EW) this.bTk).setEllipsize(truncateAt);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1621067310:
                if (str.equals("shadowRadius")) {
                    c = 0;
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    c = 1;
                    break;
                }
                break;
            case -1230714651:
                if (str.equals("shadowOffsetX")) {
                    c = 2;
                    break;
                }
                break;
            case -1230714650:
                if (str.equals("shadowOffsetY")) {
                    c = 3;
                    break;
                }
                break;
            case -1065511464:
                if (str.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                    c = 4;
                    break;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    c = 5;
                    break;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    c = 6;
                    break;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    c = 7;
                    break;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    c = '\b';
                    break;
                }
                break;
            case -879295043:
                if (str.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                    c = '\t';
                    break;
                }
                break;
            case -756368940:
                if (str.equals("shadowDx")) {
                    c = '\n';
                    break;
                }
                break;
            case -756368939:
                if (str.equals("shadowDy")) {
                    c = 11;
                    break;
                }
                break;
            case -734428249:
                if (str.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                    c = '\f';
                    break;
                }
                break;
            case -515807685:
                if (str.equals("lineHeight")) {
                    c = '\r';
                    break;
                }
                break;
            case 3556653:
                if (str.equals("text")) {
                    c = 14;
                    break;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    c = 15;
                    break;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    c = 16;
                    break;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    c = 17;
                    break;
                }
                break;
            case 1554823821:
                if (str.equals("ellipsize")) {
                    c = 18;
                    break;
                }
                break;
            case 2111078717:
                if (str.equals("letterSpacing")) {
                    c = 19;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 7:
                this.xQO = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 1:
                this.Ig = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                this.YeO = true;
                return;
            case 2:
                this.ke = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 3:
                this.av = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            case 4:
                this.Ws = YB(str2);
                return;
            case 5:
                this.NP = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                return;
            case 6:
                this.TTc = AJB(str2);
                return;
            case '\b':
                this.aKF = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case '\t':
                this.ZdT = ypP(str2);
                return;
            case '\n':
                this.Qz = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case 11:
                this.HYR = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f);
                return;
            case '\f':
                float EW = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, -1.0f);
                this.Me = EW;
                if (EW < 1.0f || EW > 1000.0f) {
                    this.Me = 400.0f;
                    return;
                }
                return;
            case '\r':
                this.tKy = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 1.0f);
                return;
            case 14:
                this.EW = str2;
                return;
            case 15:
                this.xPu = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0);
                return;
            case 16:
                this.TgP = seu(str2);
                return;
            case 17:
                int EW2 = com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, Integer.MAX_VALUE);
                this.JWZ = EW2 > 0 ? EW2 : Integer.MAX_VALUE;
                return;
            case 18:
                this.Pfm = dZO(str2);
                return;
            case 19:
                this.xS = dZO.EW(this.lc, com.bytedance.adsdk.ugeno.oIF.lc.EW(str2, 0.0f));
                return;
            default:
                return;
        }
    }
}
