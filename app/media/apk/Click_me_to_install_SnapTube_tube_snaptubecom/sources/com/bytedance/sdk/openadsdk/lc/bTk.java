package com.bytedance.sdk.openadsdk.lc;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class bTk extends ScrollView {
    private final AJB EW;
    private final com.bytedance.sdk.openadsdk.core.oA.oA NP;

    public bTk(Context context, AJB ajb) {
        super(context);
        this.EW = ajb;
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        this.NP = oAVar;
        oAVar.setOrientation(1);
        addView(oAVar, new FrameLayout.LayoutParams(-1, -2));
        if (ajb.dZO() == 0) {
            EW();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    private void EW() {
        if (this.EW.dZO() != 0) {
            return;
        }
        this.EW.EW(jio.lc(getContext()), jio.Zd(getContext()));
    }

    private void NP(List<FilterWord> list) {
        float f;
        this.NP.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            FilterWord filterWord = list.get(i);
            if (filterWord != null) {
                this.NP.addView(new oIF(getContext(), filterWord, this.EW));
            }
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                Context context = getContext();
                if (this.EW.seu()) {
                    f = 16.0f;
                } else {
                    f = 8.0f;
                }
                int lc = jio.lc(context, f);
                layoutParams.topMargin = lc;
                layoutParams.bottomMargin = lc;
                this.NP.addView(new YB(getContext()), layoutParams);
            }
        }
    }

    private static List<FilterWord> lc(List<FilterWord> list) {
        if (list != null && !list.isEmpty()) {
            int i = 0;
            int i2 = -1;
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (list.get(i3).hasSecondOptions()) {
                    i2 = i3;
                }
            }
            if (i2 != -1 && i2 <= list.size()) {
                i = i2;
            }
            FilterWord filterWord = list.get(i);
            Iterator<FilterWord> it2 = list.iterator();
            while (it2.hasNext()) {
                FilterWord next = it2.next();
                if (!next.hasSecondOptions()) {
                    filterWord.addOption(next);
                    it2.remove();
                }
            }
            return list;
        }
        return null;
    }

    public void EW(List<FilterWord> list) {
        List<FilterWord> lc = lc(list);
        if (lc == null) {
            return;
        }
        NP(lc);
    }
}
