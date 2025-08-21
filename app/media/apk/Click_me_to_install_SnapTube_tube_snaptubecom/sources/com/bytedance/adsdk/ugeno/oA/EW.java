package com.bytedance.adsdk.ugeno.oA;

import android.view.View;
import java.util.List;
/* loaded from: classes.dex */
interface EW {
    int EW(int i, int i2, int i3);

    int EW(View view);

    int EW(View view, int i, int i2);

    View EW(int i);

    void EW(View view, int i, int i2, lc lcVar);

    void EW(lc lcVar);

    boolean EW();

    int NP(int i, int i2, int i3);

    View NP(int i);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<lc> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void setFlexLines(List<lc> list);
}
