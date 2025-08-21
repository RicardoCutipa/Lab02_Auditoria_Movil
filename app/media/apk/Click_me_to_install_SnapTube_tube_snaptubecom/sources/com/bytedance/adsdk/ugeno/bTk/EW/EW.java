package com.bytedance.adsdk.ugeno.bTk.EW;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.bTk.Zd;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class EW extends LinearLayout {
    private List<View> EW;
    private int NP;
    private Context Zd;
    private int bTk;
    private boolean dZO;
    private int lc;
    private int oA;
    private int oIF;
    private int seu;

    public EW(Context context) {
        super(context);
        this.NP = -65536;
        this.lc = -16776961;
        this.oA = 5;
        this.bTk = 20;
        this.oIF = 20;
        this.Zd = context;
        this.EW = new ArrayList();
        EW();
    }

    public void EW(int i, int i2) {
        for (View view : this.EW) {
            view.setBackground(NP(this.lc));
        }
        i = (i < 0 || i >= this.EW.size()) ? 0 : 0;
        if (this.EW.size() > 0) {
            this.EW.get(i).setBackground(NP(this.NP));
            this.seu = i2;
        }
    }

    public void NP() {
        View view = new View(getContext());
        view.setClickable(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.bTk, this.oIF);
        int i = this.oA;
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        addView(view, layoutParams);
        view.setBackground(NP(this.lc));
        this.EW.add(view);
    }

    public int getSize() {
        return this.EW.size();
    }

    public void setLoop(boolean z) {
        this.dZO = z;
    }

    public void setSelectedColor(int i) {
        this.NP = i;
    }

    public void setUnSelectedColor(int i) {
        this.lc = i;
    }

    public void EW() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        setGravity(17);
        setOrientation(0);
        layoutParams.bottomMargin = (int) dZO.EW(this.Zd, 10.0f);
        setLayoutParams(layoutParams);
    }

    private GradientDrawable NP(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public void EW(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.bTk, this.oIF);
        int i2 = this.oA;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.bTk, this.oIF);
        int i3 = this.oA;
        layoutParams2.leftMargin = i3;
        layoutParams2.rightMargin = i3;
        int EW = Zd.EW(this.dZO, this.seu, this.EW.size());
        int EW2 = Zd.EW(this.dZO, i, this.EW.size());
        if (this.EW.size() == 0) {
            EW2 = 0;
        }
        if (!this.EW.isEmpty() && Zd.EW(EW, this.EW) && Zd.EW(EW2, this.EW)) {
            this.EW.get(EW).setBackground(NP(this.lc));
            this.EW.get(EW).setLayoutParams(layoutParams2);
            this.EW.get(EW2).setBackground(NP(this.NP));
            this.EW.get(EW2).setLayoutParams(layoutParams);
            this.seu = i;
        }
    }
}
