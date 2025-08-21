package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.lc.AJB;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.openadsdk.core.oA.oA implements View.OnClickListener, AJB.lc {
    private FilterWord bTk;
    private final int dZO;
    private final AJB oA;
    private StateListDrawable oIF;
    public static FilterWord EW = new FilterWord("100:1", "GOOD");
    public static FilterWord NP = new FilterWord("100:2", "NOT_BAD");
    public static FilterWord lc = new FilterWord("100:3", "BAD");
    public static List<oA> Zd = new ArrayList(3);

    public oA(@NonNull Context context, int i, AJB ajb) {
        super(context);
        this.dZO = i;
        this.oA = ajb;
        if (ajb != null) {
            ajb.EW(this);
        }
        EW(i);
        EW();
        NP();
        Zd.add(this);
    }

    private void EW(int i) {
        if (i == 1) {
            this.bTk = EW;
        } else if (i == 2) {
            this.bTk = NP;
        } else if (i != 3) {
        } else {
            this.bTk = lc;
        }
    }

    private void NP() {
        int i;
        float f;
        int i2;
        com.bytedance.sdk.openadsdk.core.oA.dZO dzo = new com.bytedance.sdk.openadsdk.core.oA.dZO(getContext());
        if (this.oA.seu()) {
            i = 40;
        } else {
            i = 30;
        }
        dzo.setTextSize(i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        Context context = getContext();
        if (this.oA.seu()) {
            f = 8.0f;
        } else {
            f = 4.0f;
        }
        layoutParams.setMargins(0, jio.lc(getContext(), 12.0f), 0, jio.lc(context, f));
        addView(dzo, layoutParams);
        EW ew = new EW(getContext());
        if (this.oA.seu()) {
            i2 = 17;
        } else {
            i2 = 12;
        }
        ew.setTextSize(i2);
        ew.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        ew.setMaxLines(1);
        ew.setSingleLine();
        ew.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, jio.lc(getContext(), 12.0f));
        addView(ew, layoutParams2);
        int i3 = this.dZO;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    ew.setText(du.EW(getContext(), "tt_bad"));
                    dzo.setText("😡");
                    return;
                }
                return;
            }
            ew.setText(du.EW(getContext(), "tt_not_bad"));
            dzo.setText("😐");
            return;
        }
        dzo.setText("😍");
        ew.setText(du.EW(getContext(), "tt_good"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isSelected()) {
            this.oA.EW(AJB.EW);
        } else {
            this.oA.EW(this.bTk);
        }
    }

    private void EW() {
        if (this.oIF == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(jio.lc(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(jio.lc(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius(jio.lc(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.oIF = stateListDrawable;
            stateListDrawable.addState(new int[]{16842913}, gradientDrawable2);
            this.oIF.addState(new int[0], gradientDrawable);
        }
        setBackground(this.oIF);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.lc.AJB.lc
    public void EW(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord == null || (filterWord2 = this.bTk) == null) {
            return;
        }
        setSelected(filterWord.equals(filterWord2));
    }
}
