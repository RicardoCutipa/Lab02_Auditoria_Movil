package com.bytedance.adsdk.ugeno.oA;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
class Zd {
    static final /* synthetic */ boolean lc = true;
    int[] EW;
    long[] NP;
    private final com.bytedance.adsdk.ugeno.oA.EW Zd;
    private long[] bTk;
    private boolean[] oA;

    /* loaded from: classes.dex */
    public static class EW {
        List<lc> EW;
        int NP;

        public void EW() {
            this.EW = null;
            this.NP = 0;
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements Comparable<NP> {
        int EW;
        int NP;

        private NP() {
        }

        @Override // java.lang.Comparable
        /* renamed from: EW */
        public int compareTo(NP np) {
            int i = this.NP;
            int i2 = np.NP;
            if (i != i2) {
                return i - i2;
            }
            return this.EW - np.EW;
        }

        public String toString() {
            return "Order{order=" + this.NP + ", index=" + this.EW + '}';
        }
    }

    public Zd(com.bytedance.adsdk.ugeno.oA.EW ew) {
        this.Zd = ew;
    }

    private int Zd(boolean z) {
        if (z) {
            return this.Zd.getPaddingBottom();
        }
        return this.Zd.getPaddingEnd();
    }

    private int bTk(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.Mw();
        }
        return np.Jjt();
    }

    private int lc(boolean z) {
        if (z) {
            return this.Zd.getPaddingTop();
        }
        return this.Zd.getPaddingStart();
    }

    private int oA(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.Wd();
        }
        return np.dms();
    }

    public int EW(long j) {
        return (int) j;
    }

    public int NP(long j) {
        return (int) (j >> 32);
    }

    public int[] EW(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.Zd.getFlexItemCount();
        List<NP> NP2 = NP(flexItemCount);
        NP np = new NP();
        if (view != null && (layoutParams instanceof com.bytedance.adsdk.ugeno.oA.NP)) {
            np.NP = ((com.bytedance.adsdk.ugeno.oA.NP) layoutParams).lc();
        } else {
            np.NP = 1;
        }
        if (i != -1 && i != flexItemCount) {
            if (i < this.Zd.getFlexItemCount()) {
                np.EW = i;
                while (i < flexItemCount) {
                    NP2.get(i).EW++;
                    i++;
                }
            } else {
                np.EW = flexItemCount;
            }
        } else {
            np.EW = flexItemCount;
        }
        NP2.add(np);
        return EW(flexItemCount + 1, NP2, sparseIntArray);
    }

    public long NP(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    private List<NP> NP(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            NP np = new NP();
            np.NP = ((com.bytedance.adsdk.ugeno.oA.NP) this.Zd.EW(i2).getLayoutParams()).lc();
            np.EW = i2;
            arrayList.add(np);
        }
        return arrayList;
    }

    private int Zd(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.Jjt();
        }
        return np.Mw();
    }

    private int lc(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.dms();
        }
        return np.Wd();
    }

    private void lc(int i) {
        boolean[] zArr = this.oA;
        if (zArr == null) {
            this.oA = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.oA = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean NP(SparseIntArray sparseIntArray) {
        int flexItemCount = this.Zd.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View EW2 = this.Zd.EW(i);
            if (EW2 != null && ((com.bytedance.adsdk.ugeno.oA.NP) EW2.getLayoutParams()).lc() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void NP(EW ew, int i, int i2) {
        EW(ew, i2, i, Integer.MAX_VALUE, 0, -1, (List<lc>) null);
    }

    private int NP(boolean z) {
        if (z) {
            return this.Zd.getPaddingEnd();
        }
        return this.Zd.getPaddingBottom();
    }

    public int[] EW(SparseIntArray sparseIntArray) {
        int flexItemCount = this.Zd.getFlexItemCount();
        return EW(flexItemCount, NP(flexItemCount), sparseIntArray);
    }

    private int NP(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] EW(int i, List<NP> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (NP np : list) {
            int i3 = np.EW;
            iArr[i2] = i3;
            sparseIntArray.append(i3, np.NP);
            i2++;
        }
        return iArr;
    }

    private int NP(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.NP();
        }
        return np.EW();
    }

    private void NP(int i, int i2, lc lcVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = lcVar.oA;
        float f = lcVar.YB;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i8) {
            return;
        }
        float f3 = (i8 - i3) / f;
        lcVar.oA = i4 + lcVar.bTk;
        if (!z) {
            lcVar.oIF = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < lcVar.dZO) {
            int i11 = lcVar.Jjt + i9;
            View NP2 = this.Zd.NP(i11);
            if (NP2 == null || NP2.getVisibility() == 8) {
                i5 = i8;
                i6 = i9;
            } else {
                com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) NP2.getLayoutParams();
                int flexDirection = this.Zd.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = NP2.getMeasuredHeight();
                    long[] jArr = this.bTk;
                    if (jArr != null) {
                        measuredHeight = NP(jArr[i11]);
                    }
                    int measuredWidth = NP2.getMeasuredWidth();
                    long[] jArr2 = this.bTk;
                    if (jArr2 != null) {
                        measuredWidth = EW(jArr2[i11]);
                    }
                    if (this.oA[i11] || np.oA() <= f2) {
                        i5 = i8;
                        i6 = i9;
                    } else {
                        float oA = measuredHeight - (np.oA() * f3);
                        if (i9 == lcVar.dZO - 1) {
                            oA += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(oA);
                        if (round < np.dZO()) {
                            round = np.dZO();
                            this.oA[i11] = true;
                            lcVar.YB -= np.oA();
                            i5 = i8;
                            i6 = i9;
                            z2 = true;
                        } else {
                            f4 += oA - round;
                            i5 = i8;
                            i6 = i9;
                            double d = f4;
                            if (d > 1.0d) {
                                round++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f4 += 1.0f;
                            }
                        }
                        int EW2 = EW(i, np, lcVar.dms);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        NP2.measure(EW2, makeMeasureSpec);
                        measuredWidth = NP2.getMeasuredWidth();
                        int measuredHeight2 = NP2.getMeasuredHeight();
                        EW(i11, EW2, makeMeasureSpec, NP2);
                        measuredHeight = measuredHeight2;
                    }
                    i7 = Math.max(i10, measuredWidth + np.dms() + np.Jjt() + this.Zd.EW(NP2));
                    lcVar.oA += measuredHeight + np.Wd() + np.Mw();
                } else {
                    i5 = i8;
                    int i12 = i9;
                    int measuredWidth2 = NP2.getMeasuredWidth();
                    long[] jArr3 = this.bTk;
                    if (jArr3 != null) {
                        measuredWidth2 = EW(jArr3[i11]);
                    }
                    int measuredHeight3 = NP2.getMeasuredHeight();
                    long[] jArr4 = this.bTk;
                    if (jArr4 != null) {
                        measuredHeight3 = NP(jArr4[i11]);
                    }
                    if (this.oA[i11] || np.oA() <= 0.0f) {
                        i6 = i12;
                    } else {
                        float oA2 = measuredWidth2 - (np.oA() * f3);
                        i6 = i12;
                        if (i6 == lcVar.dZO - 1) {
                            oA2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(oA2);
                        if (round2 < np.oIF()) {
                            round2 = np.oIF();
                            this.oA[i11] = true;
                            lcVar.YB -= np.oA();
                            z2 = true;
                        } else {
                            f4 += oA2 - round2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                round2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                round2--;
                                f4 += 1.0f;
                            }
                        }
                        int NP3 = NP(i2, np, lcVar.dms);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        NP2.measure(makeMeasureSpec2, NP3);
                        int measuredWidth3 = NP2.getMeasuredWidth();
                        int measuredHeight4 = NP2.getMeasuredHeight();
                        EW(i11, makeMeasureSpec2, NP3, NP2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i10, measuredHeight3 + np.Wd() + np.Mw() + this.Zd.EW(NP2));
                    lcVar.oA += measuredWidth2 + np.dms() + np.Jjt();
                    i7 = max;
                }
                lcVar.oIF = Math.max(lcVar.oIF, i7);
                i10 = i7;
            }
            i9 = i6 + 1;
            i8 = i5;
            f2 = 0.0f;
        }
        int i13 = i8;
        if (!z2 || i13 == lcVar.oA) {
            return;
        }
        NP(i, i2, lcVar, i3, i4, true);
    }

    public void EW(EW ew, int i, int i2) {
        EW(ew, i, i2, Integer.MAX_VALUE, 0, -1, (List<lc>) null);
    }

    public void EW(EW ew, int i, int i2, int i3, int i4, int i5, List<lc> list) {
        int i6;
        EW ew2;
        int i7;
        int i8;
        int i9;
        List<lc> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        lc lcVar;
        int i19;
        int i20 = i;
        int i21 = i2;
        int i22 = i5;
        boolean EW2 = this.Zd.EW();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        ew.EW = arrayList;
        boolean z = i22 == -1;
        int EW3 = EW(EW2);
        int NP2 = NP(EW2);
        int lc2 = lc(EW2);
        int Zd = Zd(EW2);
        lc lcVar2 = new lc();
        int i23 = i4;
        lcVar2.Jjt = i23;
        int i24 = NP2 + EW3;
        lcVar2.oA = i24;
        int flexItemCount = this.Zd.getFlexItemCount();
        boolean z2 = z;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = Integer.MIN_VALUE;
        while (true) {
            if (i23 >= flexItemCount) {
                i6 = i26;
                ew2 = ew;
                break;
            }
            View NP3 = this.Zd.NP(i23);
            if (NP3 == null) {
                if (EW(i23, flexItemCount, lcVar2)) {
                    EW(arrayList, lcVar2, i23, i25);
                }
            } else if (NP3.getVisibility() == 8) {
                lcVar2.seu++;
                lcVar2.dZO++;
                if (EW(i23, flexItemCount, lcVar2)) {
                    EW(arrayList, lcVar2, i23, i25);
                }
            } else {
                if (NP3 instanceof CompoundButton) {
                    EW((CompoundButton) NP3);
                }
                com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) NP3.getLayoutParams();
                int i29 = flexItemCount;
                if (np.bTk() == 4) {
                    lcVar2.Wd.add(Integer.valueOf(i23));
                }
                int EW4 = EW(np, EW2);
                if (np.ypP() != -1.0f && mode == 1073741824) {
                    EW4 = Math.round(size * np.ypP());
                }
                if (EW2) {
                    int EW5 = this.Zd.EW(i20, i24 + lc(np, true) + Zd(np, true), EW4);
                    i7 = size;
                    i8 = mode;
                    int NP4 = this.Zd.NP(i21, lc2 + Zd + oA(np, true) + bTk(np, true) + i25, NP(np, true));
                    NP3.measure(EW5, NP4);
                    EW(i23, EW5, NP4, NP3);
                    i9 = EW5;
                } else {
                    i7 = size;
                    i8 = mode;
                    int EW6 = this.Zd.EW(i21, lc2 + Zd + oA(np, false) + bTk(np, false) + i25, NP(np, false));
                    int NP5 = this.Zd.NP(i20, lc(np, false) + i24 + Zd(np, false), EW4);
                    NP3.measure(EW6, NP5);
                    EW(i23, EW6, NP5, NP3);
                    i9 = NP5;
                }
                EW(NP3, i23);
                i26 = View.combineMeasuredStates(i26, NP3.getMeasuredState());
                int i30 = i25;
                int i31 = i24;
                lc lcVar3 = lcVar2;
                int i32 = i23;
                list2 = arrayList;
                int i33 = i9;
                if (EW(NP3, i8, i7, lcVar2.oA, Zd(np, EW2) + EW(NP3, EW2) + lc(np, EW2), np, i32, i27, arrayList.size())) {
                    i23 = i32;
                    if (lcVar3.NP() > 0) {
                        if (i23 > 0) {
                            i19 = i23 - 1;
                            lcVar = lcVar3;
                        } else {
                            lcVar = lcVar3;
                            i19 = 0;
                        }
                        EW(list2, lcVar, i19, i30);
                        i25 = lcVar.oIF + i30;
                    } else {
                        i25 = i30;
                    }
                    if (EW2) {
                        if (np.NP() == -1) {
                            com.bytedance.adsdk.ugeno.oA.EW ew3 = this.Zd;
                            i10 = i2;
                            i13 = -1;
                            view = NP3;
                            view.measure(i33, ew3.NP(i10, ew3.getPaddingTop() + this.Zd.getPaddingBottom() + np.Wd() + np.Mw() + i25, np.NP()));
                            EW(view, i23);
                        } else {
                            i10 = i2;
                            view = NP3;
                            i13 = -1;
                        }
                    } else {
                        i10 = i2;
                        view = NP3;
                        i13 = -1;
                        if (np.EW() == -1) {
                            com.bytedance.adsdk.ugeno.oA.EW ew4 = this.Zd;
                            view.measure(ew4.EW(i10, ew4.getPaddingLeft() + this.Zd.getPaddingRight() + np.dms() + np.Jjt() + i25, np.EW()), i33);
                            EW(view, i23);
                        }
                    }
                    lcVar2 = new lc();
                    i12 = 1;
                    lcVar2.dZO = 1;
                    i11 = i31;
                    lcVar2.oA = i11;
                    lcVar2.Jjt = i23;
                    i14 = 0;
                    i15 = Integer.MIN_VALUE;
                } else {
                    i10 = i2;
                    i23 = i32;
                    view = NP3;
                    lcVar2 = lcVar3;
                    i11 = i31;
                    i12 = 1;
                    i13 = -1;
                    lcVar2.dZO++;
                    i14 = i27 + 1;
                    i25 = i30;
                    i15 = i28;
                }
                lcVar2.PS |= np.Zd() != 0.0f;
                lcVar2.UtC |= np.oA() != 0.0f;
                int[] iArr = this.EW;
                if (iArr != null) {
                    iArr[i23] = list2.size();
                }
                lcVar2.oA += EW(view, EW2) + lc(np, EW2) + Zd(np, EW2);
                lcVar2.AJB += np.Zd();
                lcVar2.YB += np.oA();
                this.Zd.EW(view, i23, i14, lcVar2);
                int max = Math.max(i15, NP(view, EW2) + oA(np, EW2) + bTk(np, EW2) + this.Zd.EW(view));
                lcVar2.oIF = Math.max(lcVar2.oIF, max);
                if (EW2) {
                    if (this.Zd.getFlexWrap() != 2) {
                        lcVar2.ypP = Math.max(lcVar2.ypP, view.getBaseline() + np.Wd());
                    } else {
                        lcVar2.ypP = Math.max(lcVar2.ypP, (view.getMeasuredHeight() - view.getBaseline()) + np.Mw());
                    }
                }
                i16 = i29;
                if (EW(i23, i16, lcVar2)) {
                    EW(list2, lcVar2, i23, i25);
                    i25 += lcVar2.oIF;
                }
                i17 = i5;
                if (i17 == i13 || list2.size() <= 0 || list2.get(list2.size() - i12).Mw < i17 || i23 < i17 || z2) {
                    i18 = i3;
                } else {
                    i25 = -lcVar2.EW();
                    i18 = i3;
                    z2 = true;
                }
                if (i25 > i18 && z2) {
                    ew2 = ew;
                    i6 = i26;
                    break;
                }
                i27 = i14;
                i28 = max;
                i23++;
                i20 = i;
                flexItemCount = i16;
                i21 = i10;
                i24 = i11;
                arrayList = list2;
                size = i7;
                mode = i8;
                i22 = i17;
            }
            i7 = size;
            i8 = mode;
            i10 = i21;
            i17 = i22;
            i11 = i24;
            list2 = arrayList;
            i16 = flexItemCount;
            i23++;
            i20 = i;
            flexItemCount = i16;
            i21 = i10;
            i24 = i11;
            arrayList = list2;
            size = i7;
            mode = i8;
            i22 = i17;
        }
        ew2.NP = i6;
    }

    private int NP(int i, com.bytedance.adsdk.ugeno.oA.NP np, int i2) {
        com.bytedance.adsdk.ugeno.oA.EW ew = this.Zd;
        int NP2 = ew.NP(i, ew.getPaddingTop() + this.Zd.getPaddingBottom() + np.Wd() + np.Mw() + i2, np.NP());
        int size = View.MeasureSpec.getSize(NP2);
        if (size > np.AJB()) {
            return View.MeasureSpec.makeMeasureSpec(np.AJB(), View.MeasureSpec.getMode(NP2));
        }
        return size < np.dZO() ? View.MeasureSpec.makeMeasureSpec(np.dZO(), View.MeasureSpec.getMode(NP2)) : NP2;
    }

    public void NP(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.Zd.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            i4 = mode;
            i5 = size;
        } else if (flexDirection != 2 && flexDirection != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        } else {
            i4 = View.MeasureSpec.getMode(i);
            i5 = View.MeasureSpec.getSize(i);
        }
        List<lc> flexLinesInternal = this.Zd.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.Zd.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).oIF = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.Zd.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    lc lcVar = new lc();
                    lcVar.oIF = i7;
                    flexLinesInternal.add(0, lcVar);
                } else if (alignContent == 2) {
                    this.Zd.setFlexLines(EW(flexLinesInternal, i5, sumOfCrossSize));
                } else if (alignContent == 3) {
                    if (sumOfCrossSize < i5) {
                        float size2 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size3 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i6 < size3) {
                            arrayList.add(flexLinesInternal.get(i6));
                            if (i6 != flexLinesInternal.size() - 1) {
                                lc lcVar2 = new lc();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    lcVar2.oIF = Math.round(f + size2);
                                    f = 0.0f;
                                } else {
                                    lcVar2.oIF = Math.round(size2);
                                }
                                int i8 = lcVar2.oIF;
                                f += size2 - i8;
                                if (f > 1.0f) {
                                    lcVar2.oIF = i8 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    lcVar2.oIF = i8 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(lcVar2);
                            }
                            i6++;
                        }
                        this.Zd.setFlexLines(arrayList);
                    }
                } else if (alignContent == 4) {
                    if (sumOfCrossSize >= i5) {
                        this.Zd.setFlexLines(EW(flexLinesInternal, i5, sumOfCrossSize));
                        return;
                    }
                    int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    lc lcVar3 = new lc();
                    lcVar3.oIF = size4;
                    for (lc lcVar4 : flexLinesInternal) {
                        arrayList2.add(lcVar3);
                        arrayList2.add(lcVar4);
                        arrayList2.add(lcVar3);
                    }
                    this.Zd.setFlexLines(arrayList2);
                } else if (alignContent == 5 && sumOfCrossSize < i5) {
                    float size5 = (i5 - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i6 < size6) {
                        lc lcVar5 = flexLinesInternal.get(i6);
                        float f3 = lcVar5.oIF + size5;
                        if (i6 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int round = Math.round(f3);
                        f2 += f3 - round;
                        if (f2 > 1.0f) {
                            round++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            round--;
                            f2 += 1.0f;
                        }
                        lcVar5.oIF = round;
                        i6++;
                    }
                }
            }
        }
    }

    private void EW(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) compoundButton.getLayoutParams();
        int oIF = np.oIF();
        int dZO = np.dZO();
        Drawable EW2 = com.bytedance.adsdk.ugeno.oIF.oA.EW(compoundButton);
        int minimumWidth = EW2 == null ? 0 : EW2.getMinimumWidth();
        int minimumHeight = EW2 != null ? EW2.getMinimumHeight() : 0;
        if (oIF == -1) {
            oIF = minimumWidth;
        }
        np.EW(oIF);
        if (dZO == -1) {
            dZO = minimumHeight;
        }
        np.NP(dZO);
    }

    private int EW(boolean z) {
        if (z) {
            return this.Zd.getPaddingStart();
        }
        return this.Zd.getPaddingTop();
    }

    private int EW(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void NP(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) view.getLayoutParams();
        int min = Math.min(Math.max(((i - np.dms()) - np.Jjt()) - this.Zd.EW(view), np.oIF()), np.seu());
        long[] jArr = this.bTk;
        if (jArr != null) {
            measuredHeight = NP(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        EW(i2, makeMeasureSpec2, makeMeasureSpec, view);
    }

    private int EW(com.bytedance.adsdk.ugeno.oA.NP np, boolean z) {
        if (z) {
            return np.EW();
        }
        return np.NP();
    }

    private boolean EW(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.oA.NP np, int i5, int i6, int i7) {
        if (this.Zd.getFlexWrap() == 0) {
            return false;
        }
        if (np.YB()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.Zd.getMaxLine();
        if (maxLine == -1 || maxLine > i7 + 1) {
            int EW2 = this.Zd.EW(view, i5, i6);
            if (EW2 > 0) {
                i4 += EW2;
            }
            return i2 < i3 + i4;
        }
        return false;
    }

    private boolean EW(int i, int i2, lc lcVar) {
        return i == i2 - 1 && lcVar.NP() != 0;
    }

    private void EW(List<lc> list, lc lcVar, int i, int i2) {
        lcVar.dms = i2;
        this.Zd.EW(lcVar);
        lcVar.Mw = i;
        list.add(lcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.oA.NP r0 = (com.bytedance.adsdk.ugeno.oA.NP) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.oIF()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.oIF()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.seu()
            if (r1 <= r3) goto L26
            int r1 = r0.seu()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.dZO()
            if (r2 >= r5) goto L32
            int r2 = r0.dZO()
            goto L3e
        L32:
            int r5 = r0.AJB()
            if (r2 <= r5) goto L3d
            int r2 = r0.AJB()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.EW(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.oA.Zd.EW(android.view.View, int):void");
    }

    public void EW(int i, int i2) {
        EW(i, i2, 0);
    }

    public void EW(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        lc(this.Zd.getFlexItemCount());
        if (i3 >= this.Zd.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.Zd.getFlexDirection();
        int flexDirection2 = this.Zd.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.Zd.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.Zd.getPaddingLeft();
            paddingRight = this.Zd.getPaddingRight();
        } else if (flexDirection2 != 2 && flexDirection2 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.Zd.getLargestMainSize();
            }
            paddingLeft = this.Zd.getPaddingTop();
            paddingRight = this.Zd.getPaddingBottom();
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.EW;
        List<lc> flexLinesInternal = this.Zd.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            lc lcVar = flexLinesInternal.get(i5);
            int i6 = lcVar.oA;
            if (i6 < size && lcVar.PS) {
                EW(i, i2, lcVar, size, i4, false);
            } else if (i6 > size && lcVar.UtC) {
                NP(i, i2, lcVar, size, i4, false);
            }
        }
    }

    private void EW(int i, int i2, lc lcVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = lcVar.AJB;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = lcVar.oA)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        lcVar.oA = i4 + lcVar.bTk;
        if (!z) {
            lcVar.oIF = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < lcVar.dZO) {
            int i11 = lcVar.Jjt + i9;
            View NP2 = this.Zd.NP(i11);
            if (NP2 == null || NP2.getVisibility() == 8) {
                i6 = i5;
            } else {
                com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) NP2.getLayoutParams();
                int flexDirection = this.Zd.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = NP2.getMeasuredHeight();
                    long[] jArr = this.bTk;
                    if (jArr != null) {
                        measuredHeight = NP(jArr[i11]);
                    }
                    int measuredWidth = NP2.getMeasuredWidth();
                    long[] jArr2 = this.bTk;
                    if (jArr2 != null) {
                        measuredWidth = EW(jArr2[i11]);
                    }
                    if (this.oA[i11] || np.Zd() <= f2) {
                        i8 = i5;
                    } else {
                        float Zd = measuredHeight + (np.Zd() * f3);
                        if (i9 == lcVar.dZO - 1) {
                            Zd += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(Zd);
                        if (round > np.AJB()) {
                            round = np.AJB();
                            this.oA[i11] = true;
                            lcVar.AJB -= np.Zd();
                            i8 = i5;
                            z2 = true;
                        } else {
                            f4 += Zd - round;
                            i8 = i5;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                round++;
                                d2 = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                round--;
                                d2 = d3 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int EW2 = EW(i, np, lcVar.dms);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        NP2.measure(EW2, makeMeasureSpec);
                        measuredWidth = NP2.getMeasuredWidth();
                        int measuredHeight2 = NP2.getMeasuredHeight();
                        EW(i11, EW2, makeMeasureSpec, NP2);
                        measuredHeight = measuredHeight2;
                    }
                    i7 = Math.max(i10, measuredWidth + np.dms() + np.Jjt() + this.Zd.EW(NP2));
                    lcVar.oA += measuredHeight + np.Wd() + np.Mw();
                    i6 = i8;
                } else {
                    int i12 = i5;
                    int measuredWidth2 = NP2.getMeasuredWidth();
                    long[] jArr3 = this.bTk;
                    if (jArr3 != null) {
                        measuredWidth2 = EW(jArr3[i11]);
                    }
                    int measuredHeight3 = NP2.getMeasuredHeight();
                    long[] jArr4 = this.bTk;
                    i6 = i12;
                    if (jArr4 != null) {
                        measuredHeight3 = NP(jArr4[i11]);
                    }
                    if (!this.oA[i11] && np.Zd() > 0.0f) {
                        float Zd2 = measuredWidth2 + (np.Zd() * f3);
                        if (i9 == lcVar.dZO - 1) {
                            Zd2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(Zd2);
                        if (round2 > np.seu()) {
                            round2 = np.seu();
                            this.oA[i11] = true;
                            lcVar.AJB -= np.Zd();
                            z2 = true;
                        } else {
                            f4 += Zd2 - round2;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                round2++;
                                d = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                round2--;
                                d = d4 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int NP3 = NP(i2, np, lcVar.dms);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        NP2.measure(makeMeasureSpec2, NP3);
                        int measuredWidth3 = NP2.getMeasuredWidth();
                        int measuredHeight4 = NP2.getMeasuredHeight();
                        EW(i11, makeMeasureSpec2, NP3, NP2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i10, measuredHeight3 + np.Wd() + np.Mw() + this.Zd.EW(NP2));
                    lcVar.oA += measuredWidth2 + np.dms() + np.Jjt();
                    i7 = max;
                }
                lcVar.oIF = Math.max(lcVar.oIF, i7);
                i10 = i7;
            }
            i9++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i13 = i5;
        if (!z2 || i13 == lcVar.oA) {
            return;
        }
        EW(i, i2, lcVar, i3, i4, true);
    }

    private int EW(int i, com.bytedance.adsdk.ugeno.oA.NP np, int i2) {
        com.bytedance.adsdk.ugeno.oA.EW ew = this.Zd;
        int EW2 = ew.EW(i, ew.getPaddingLeft() + this.Zd.getPaddingRight() + np.dms() + np.Jjt() + i2, np.EW());
        int size = View.MeasureSpec.getSize(EW2);
        if (size > np.seu()) {
            return View.MeasureSpec.makeMeasureSpec(np.seu(), View.MeasureSpec.getMode(EW2));
        }
        return size < np.oIF() ? View.MeasureSpec.makeMeasureSpec(np.oIF(), View.MeasureSpec.getMode(EW2)) : EW2;
    }

    private List<lc> EW(List<lc> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        lc lcVar = new lc();
        lcVar.oIF = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(lcVar);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(lcVar);
            }
        }
        return arrayList;
    }

    public void EW() {
        EW(0);
    }

    public void EW(int i) {
        View NP2;
        if (i >= this.Zd.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.Zd.getFlexDirection();
        if (this.Zd.getAlignItems() == 4) {
            int[] iArr = this.EW;
            List<lc> flexLinesInternal = this.Zd.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                lc lcVar = flexLinesInternal.get(i2);
                int i3 = lcVar.dZO;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = lcVar.Jjt + i4;
                    if (i4 < this.Zd.getFlexItemCount() && (NP2 = this.Zd.NP(i5)) != null && NP2.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) NP2.getLayoutParams();
                        if (np.bTk() == -1 || np.bTk() == 4) {
                            if (flexDirection == 0 || flexDirection == 1) {
                                EW(NP2, lcVar.oIF, i5);
                            } else if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                            } else {
                                NP(NP2, lcVar.oIF, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (lc lcVar2 : this.Zd.getFlexLinesInternal()) {
            for (Integer num : lcVar2.Wd) {
                View NP3 = this.Zd.NP(num.intValue());
                if (flexDirection == 0 || flexDirection == 1) {
                    EW(NP3, lcVar2.oIF, num.intValue());
                } else if (flexDirection != 2 && flexDirection != 3) {
                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                } else {
                    NP(NP3, lcVar2.oIF, num.intValue());
                }
            }
        }
    }

    private void EW(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) view.getLayoutParams();
        int min = Math.min(Math.max(((i - np.Wd()) - np.Mw()) - this.Zd.EW(view), np.dZO()), np.AJB());
        long[] jArr = this.bTk;
        if (jArr != null) {
            measuredWidth = EW(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        EW(i2, makeMeasureSpec, makeMeasureSpec2, view);
    }

    public void EW(View view, lc lcVar, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) view.getLayoutParams();
        int alignItems = this.Zd.getAlignItems();
        if (np.bTk() != -1) {
            alignItems = np.bTk();
        }
        int i5 = lcVar.oIF;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.Zd.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - np.Mw(), i3, i6 - np.Mw());
                    return;
                }
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + np.Wd(), i3, (i4 - i5) + view.getMeasuredHeight() + np.Wd());
                return;
            } else if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + np.Wd()) - np.Mw()) / 2;
                if (this.Zd.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                }
                int i8 = i2 - measuredHeight;
                view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                return;
            } else if (alignItems == 3) {
                if (this.Zd.getFlexWrap() != 2) {
                    int max = Math.max(lcVar.ypP - view.getBaseline(), np.Wd());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                }
                int max2 = Math.max((lcVar.ypP - view.getMeasuredHeight()) + view.getBaseline(), np.Mw());
                view.layout(i, i2 - max2, i3, i4 - max2);
                return;
            } else if (alignItems != 4) {
                return;
            }
        }
        if (this.Zd.getFlexWrap() != 2) {
            view.layout(i, i2 + np.Wd(), i3, i4 + np.Wd());
        } else {
            view.layout(i, i2 - np.Mw(), i3, i4 - np.Mw());
        }
    }

    public void EW(View view, lc lcVar, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.oA.NP np = (com.bytedance.adsdk.ugeno.oA.NP) view.getLayoutParams();
        int alignItems = this.Zd.getAlignItems();
        if (np.bTk() != -1) {
            alignItems = np.bTk();
        }
        int i5 = lcVar.oIF;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - np.Jjt(), i2, ((i3 + i5) - view.getMeasuredWidth()) - np.Jjt(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + np.dms(), i2, (i3 - i5) + view.getMeasuredWidth() + np.dms(), i4);
                    return;
                }
            } else if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.oIF.bTk.EW(marginLayoutParams)) - com.bytedance.adsdk.ugeno.oIF.bTk.NP(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            } else if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + np.dms(), i2, i3 + np.dms(), i4);
        } else {
            view.layout(i - np.Jjt(), i2, i3 - np.Jjt(), i4);
        }
    }

    private void EW(int i, int i2, int i3, View view) {
        long[] jArr = this.NP;
        if (jArr != null) {
            jArr[i] = NP(i2, i3);
        }
        long[] jArr2 = this.bTk;
        if (jArr2 != null) {
            jArr2[i] = NP(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
