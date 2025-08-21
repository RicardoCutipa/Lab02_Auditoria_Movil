package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.DecimalFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes.dex */
public class XiW extends bTk {
    public XiW(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.dZO += 6;
        if (this.ypP.vWG()) {
            com.bytedance.sdk.component.adexpress.bTk.EW ew = new com.bytedance.sdk.component.adexpress.bTk.EW(context, this.ypP.oIF(), this.ypP.oA(), 1, this.ypP.dZO());
            this.Jjt = ew;
            ew.setMaxLines(1);
        } else {
            TextView textView = new TextView(context);
            this.Jjt = textView;
            textView.setIncludeFontPadding(false);
        }
        this.Jjt.setTag(Integer.valueOf(getClickArea()));
        addView(this.Jjt, getWidgetLayoutParams());
    }

    private void AJB() {
        int EW;
        if (TextUtils.equals(this.dms.AJB().NP(), "source") || TextUtils.equals(this.dms.AJB().NP(), "title") || TextUtils.equals(this.dms.AJB().NP(), "text_star")) {
            int[] NP = com.bytedance.sdk.component.adexpress.dynamic.oA.YB.NP(this.ypP.bTk(), this.ypP.oA(), true);
            int EW2 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.ypP.NP());
            int EW3 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.ypP.lc());
            int EW4 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.ypP.Zd());
            int EW5 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.ypP.EW());
            int min = Math.min(EW2, EW5);
            if (TextUtils.equals(this.dms.AJB().NP(), "source") && (EW = ((this.dZO - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.ypP.oA()))) - EW2) - EW5) > 1 && EW <= min * 2) {
                int i = EW / 2;
                this.Jjt.setPadding(EW3, EW2 - i, EW4, EW5 - (EW - i));
                return;
            }
            int i2 = (((NP[1] + EW2) + EW5) - this.dZO) - 2;
            if (i2 <= 1) {
                return;
            }
            if (i2 <= min * 2) {
                int i3 = i2 / 2;
                this.Jjt.setPadding(EW3, EW2 - i3, EW4, EW5 - (i2 - i3));
            } else if (i2 <= EW2 + EW5) {
                if (EW2 > EW5) {
                    this.Jjt.setPadding(EW3, EW2 - (i2 - min), EW4, EW5 - min);
                } else {
                    this.Jjt.setPadding(EW3, EW2 - min, EW4, EW5 - (i2 - min));
                }
            } else {
                final int i4 = (i2 - EW2) - EW5;
                this.Jjt.setPadding(EW3, 0, EW4, 0);
                if (i4 <= ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 1.0f)) + 1) {
                    ((TextView) this.Jjt).setTextSize(this.ypP.oA() - 1.0f);
                } else if (i4 <= (((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 1.0f)) + 1) * 2) {
                    ((TextView) this.Jjt).setTextSize(this.ypP.oA() - 2.0f);
                } else {
                    post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.XiW.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ViewGroup.LayoutParams layoutParams = XiW.this.Jjt.getLayoutParams();
                                XiW xiW = XiW.this;
                                layoutParams.height = xiW.dZO + i4;
                                xiW.Jjt.setLayoutParams(layoutParams);
                                XiW.this.Jjt.setTranslationY(-i4);
                                ((ViewGroup) XiW.this.Jjt.getParent()).setClipChildren(false);
                                ((ViewGroup) XiW.this.Jjt.getParent().getParent()).setClipChildren(false);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            }
        }
        if (TextUtils.equals(this.dms.AJB().NP(), "fillButton")) {
            this.Jjt.setTextAlignment(2);
            ((TextView) this.Jjt).setGravity(17);
        }
    }

    private boolean EW() {
        DynamicRootView dynamicRootView = this.Wd;
        return (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || this.Wd.getRenderRequest().AJB() == 4) ? false : true;
    }

    private void YB() {
        if (!(this.Jjt instanceof com.bytedance.sdk.component.adexpress.bTk.EW)) {
            return;
        }
        String text = getText();
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(text);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
        } catch (JSONException unused) {
            arrayList.add(text);
        }
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setMaxLines(1);
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setTextColor(this.ypP.oIF());
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setTextSize(this.ypP.oA());
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setAnimationText(arrayList);
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setAnimationType(this.ypP.qcH());
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).setAnimationDuration(this.ypP.uZU() * 1000);
        ((com.bytedance.sdk.component.adexpress.bTk.EW) this.Jjt).EW();
    }

    public String getText() {
        String bTk = this.ypP.bTk();
        if (TextUtils.isEmpty(bTk)) {
            if (!com.bytedance.sdk.component.adexpress.Zd.NP() && TextUtils.equals(this.dms.AJB().NP(), "text_star")) {
                bTk = CampaignEx.CLICKMODE_ON;
            }
            if (!com.bytedance.sdk.component.adexpress.Zd.NP() && TextUtils.equals(this.dms.AJB().NP(), "score-count")) {
                bTk = "6870";
            }
        }
        if (TextUtils.equals(this.dms.AJB().NP(), "title") || TextUtils.equals(this.dms.AJB().NP(), "subtitle")) {
            return bTk.replace("\n", "");
        }
        return bTk;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        int i;
        double d;
        super.seu();
        if (TextUtils.isEmpty(getText())) {
            this.Jjt.setVisibility(4);
            return true;
        } else if (this.ypP.vWG()) {
            YB();
            return true;
        } else {
            ((TextView) this.Jjt).setText(this.ypP.bTk());
            ((TextView) this.Jjt).setTextDirection(5);
            this.Jjt.setTextAlignment(this.ypP.dZO());
            ((TextView) this.Jjt).setTextColor(this.ypP.oIF());
            ((TextView) this.Jjt).setTextSize(this.ypP.oA());
            if (!this.ypP.Ps()) {
                ((TextView) this.Jjt).setMaxLines(1);
                ((TextView) this.Jjt).setGravity(17);
                ((TextView) this.Jjt).setEllipsize(TextUtils.TruncateAt.END);
            } else {
                int rHn = this.ypP.rHn();
                if (rHn > 0) {
                    ((TextView) this.Jjt).setLines(rHn);
                    ((TextView) this.Jjt).setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms;
            if (dzo != null && dzo.AJB() != null) {
                if (com.bytedance.sdk.component.adexpress.Zd.NP() && EW() && (TextUtils.equals(this.dms.AJB().NP(), "text_star") || TextUtils.equals(this.dms.AJB().NP(), "score-count") || TextUtils.equals(this.dms.AJB().NP(), "score-count-type-1") || TextUtils.equals(this.dms.AJB().NP(), "score-count-type-2"))) {
                    setVisibility(8);
                    return true;
                }
                if (!TextUtils.equals(this.dms.AJB().NP(), "score-count") && !TextUtils.equals(this.dms.AJB().NP(), "score-count-type-2")) {
                    if (TextUtils.equals(this.dms.AJB().NP(), "text_star")) {
                        try {
                            d = Double.parseDouble(getText());
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.ypP.EW("DynamicStarView applyNativeStyle", e.toString());
                            d = -1.0d;
                        }
                        if (d < 0.0d || d > 5.0d) {
                            if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                                setVisibility(8);
                                return true;
                            }
                            this.Jjt.setVisibility(0);
                        }
                        ((TextView) this.Jjt).setIncludeFontPadding(false);
                        ((TextView) this.Jjt).setText(String.format("%.1f", Double.valueOf(d)));
                    } else if (TextUtils.equals("privacy-detail", this.dms.AJB().NP())) {
                        ((TextView) this.Jjt).setText("Permission list | Privacy policy");
                    } else if (TextUtils.equals(this.dms.AJB().NP(), "development-name")) {
                        ((TextView) this.Jjt).setText(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_text_privacy_development") + getText());
                    } else if (TextUtils.equals(this.dms.AJB().NP(), "app-version")) {
                        ((TextView) this.Jjt).setText(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_text_privacy_app_version") + getText());
                    } else {
                        ((TextView) this.Jjt).setText(getText());
                    }
                } else {
                    try {
                        try {
                            i = Integer.parseInt(getText());
                        } catch (NumberFormatException unused) {
                            i = -1;
                        }
                        if (i < 0) {
                            if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                                setVisibility(8);
                                return true;
                            }
                            this.Jjt.setVisibility(0);
                        }
                        if (TextUtils.equals(this.dms.AJB().NP(), "score-count-type-2")) {
                            ((TextView) this.Jjt).setText(String.format(new DecimalFormat("(###,###,###)").format(i), Integer.valueOf(i)));
                            ((TextView) this.Jjt).setGravity(17);
                            return true;
                        }
                        EW((TextView) this.Jjt, i, getContext(), "tt_comment_num");
                    } catch (Exception unused2) {
                    }
                }
                this.Jjt.setTextAlignment(this.ypP.dZO());
                ((TextView) this.Jjt).setGravity(this.ypP.seu());
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    AJB();
                }
            }
            return true;
        }
    }

    public void EW(TextView textView, int i, Context context, String str) {
        String format = String.format(com.bytedance.sdk.component.utils.du.EW(context, str), Integer.valueOf(i));
        textView.setText("(" + format + ")");
        if (i == -1) {
            textView.setVisibility(8);
        }
    }
}
