package com.bytedance.adsdk.NP.lc.lc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.NP.AJB;
import com.bytedance.adsdk.NP.fg;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class lc extends Zd {
    private final List<String> AJB;
    private final List<TextView> YB;
    private LinearLayout dZO;
    private final LinearLayout.LayoutParams seu;
    private String ypP;

    public lc(com.bytedance.adsdk.NP.seu seuVar, oA oAVar, Context context) {
        super(seuVar, oAVar);
        List<AJB.EW> lc;
        String str;
        this.seu = new LinearLayout.LayoutParams(-2, -2);
        this.AJB = new ArrayList();
        this.YB = new ArrayList();
        AJB ajb = ((Zd) this).oIF;
        if (ajb != null && (lc = ajb.lc()) != null && lc.size() > 0) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.dZO = linearLayout;
            linearLayout.setOrientation(0);
            this.dZO.setGravity(17);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(80);
            this.dZO.addView(linearLayout2);
            List<String> ypP = ypP();
            for (int i = 0; i < lc.size(); i++) {
                AJB.EW ew = lc.get(i);
                TextView textView = new TextView(context);
                if (ypP != null && i < ypP.size()) {
                    str = ypP.get(i);
                } else {
                    str = "";
                }
                EW(textView, ew, str);
                int i2 = ew.bTk;
                if (i2 != 0) {
                    this.seu.bottomMargin = (int) (i2 * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    linearLayout2.addView(textView, this.seu);
                } else {
                    linearLayout2.addView(textView);
                }
            }
            float EW = com.bytedance.adsdk.NP.bTk.bTk.EW();
            EW(this.dZO, (int) (((Zd) this).oIF.EW() * EW), (int) (((Zd) this).oIF.NP() * EW));
        }
    }

    private void EW(TextView textView, AJB.EW ew, String str) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            textView.setText("");
        }
        if (!TextUtils.isEmpty(ew.lc)) {
            textView.setTextColor(Color.parseColor(ew.lc));
        }
        if (!TextUtils.isEmpty(ew.Zd)) {
            textView.setBackgroundColor(Color.parseColor(ew.Zd));
        }
        textView.setTextAlignment(4);
        textView.setTextSize(ew.oA);
    }

    private void lc(float f) {
        List<AJB.EW> lc;
        String str;
        AJB ajb = ((Zd) this).oIF;
        if (ajb != null && (lc = ajb.lc()) != null && lc.size() > 0) {
            this.dZO.setOrientation(0);
            this.dZO.setGravity(17);
            if (this.dZO.getChildCount() <= 0) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) this.dZO.getChildAt(0);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(80);
            this.dZO.removeAllViews();
            if (linearLayout.getChildCount() != lc.size()) {
                return;
            }
            List<String> ypP = ypP();
            this.YB.clear();
            for (int i = 0; i < lc.size(); i++) {
                AJB.EW ew = lc.get(i);
                TextView textView = (TextView) linearLayout.getChildAt(i);
                this.YB.add(textView);
                if (ypP != null && i < ypP.size()) {
                    str = ypP.get(i);
                } else {
                    str = "";
                }
                EW(textView, ew, str);
            }
            linearLayout.removeAllViews();
            for (int i2 = 0; i2 < lc.size(); i2++) {
                TextView textView2 = this.YB.get(i2);
                textView2.setAlpha(f);
                linearLayout.setAlpha(f);
                int i3 = lc.get(i2).bTk;
                if (i3 != 0) {
                    this.seu.bottomMargin = (int) (i3 * com.bytedance.adsdk.NP.bTk.bTk.EW());
                    linearLayout.addView(textView2, this.seu);
                } else {
                    linearLayout.addView(textView2);
                }
            }
            this.dZO.setAlpha(f);
            this.dZO.addView(linearLayout);
            float EW = com.bytedance.adsdk.NP.bTk.bTk.EW();
            EW(this.dZO, (int) (((Zd) this).oIF.EW() * EW), (int) (((Zd) this).oIF.NP() * EW));
        }
    }

    private List<String> ypP() {
        com.bytedance.adsdk.NP.seu seuVar;
        fg Ps;
        List<AJB.EW> lc;
        int i;
        if (((Zd) this).oIF == null || (seuVar = this.NP) == null || (Ps = seuVar.Ps()) == null) {
            return null;
        }
        String Zd = ((Zd) this).oIF.Zd();
        if ((!TextUtils.isEmpty(Zd) || !TextUtils.isEmpty(this.ypP)) && (lc = ((Zd) this).oIF.lc()) != null) {
            String str = this.ypP;
            if (TextUtils.isEmpty(str)) {
                str = Ps.EW(Zd);
            }
            if (!TextUtils.isEmpty(str)) {
                this.AJB.clear();
                for (int i2 = 0; i2 < lc.size(); i2++) {
                    AJB.EW ew = lc.get(i2);
                    int i3 = ew.EW;
                    int i4 = ew.NP;
                    if (i4 == 0) {
                        this.AJB.add(str);
                    } else {
                        if (i3 < 0) {
                            i3 += str.length();
                        }
                        if (i4 < 0) {
                            i = str.length() + i4;
                        } else {
                            i = i3 + i4;
                        }
                        if (i > str.length()) {
                            i = str.length();
                        }
                        if (i3 >= 0 && i3 < str.length() && i > i3) {
                            this.AJB.add(str.substring(i3, i));
                        } else {
                            this.AJB.add("");
                        }
                    }
                }
                return this.AJB;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.Zd, com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        if (this.dZO != null) {
            canvas.save();
            canvas.concat(matrix);
            EW(i);
            lc(bTk());
            this.dZO.draw(canvas);
            canvas.restore();
            return;
        }
        super.NP(canvas, matrix, i);
    }

    private static void EW(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void EW(String str) {
        this.ypP = str;
    }
}
