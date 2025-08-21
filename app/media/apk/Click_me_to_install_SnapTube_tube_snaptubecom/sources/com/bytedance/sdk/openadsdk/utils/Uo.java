package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.List;
/* loaded from: classes2.dex */
public class Uo {

    /* loaded from: classes2.dex */
    public class EW implements ViewTreeObserver.OnGlobalLayoutListener {
        View EW = null;
        final /* synthetic */ ViewGroup NP;

        public EW(ViewGroup viewGroup) {
            this.NP = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                NP np = (NP) this.NP.getTag(520093765);
                if (this.EW != null) {
                    Rect rect = new Rect();
                    this.EW.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.NP.getGlobalVisibleRect(rect2);
                    if (rect.contains(rect2)) {
                        if (np != null) {
                            np.EW(this.NP, false);
                        }
                        this.NP.setTag(520093763, Boolean.FALSE);
                        return;
                    }
                    if (np != null) {
                        np.EW(this.NP, true);
                    }
                    this.NP.setTag(520093763, Boolean.TRUE);
                    return;
                }
                ViewGroup viewGroup = this.NP;
                Uo.NP(viewGroup, np, (Integer) viewGroup.getTag(520093766));
            } catch (Exception e) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.NP.getTag(520093765), "ViewUtils", e);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface NP {
        void EW();

        void EW(View view, boolean z);

        void EW(boolean z);

        void NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(View view, NP np, Integer num) {
        if (np == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        if (EW(view, num.intValue())) {
            np.EW(view, true);
        }
    }

    public static void EW(final ViewGroup viewGroup, boolean z, int i, NP np, List<ViewGroup> list) {
        viewGroup.setTag(520093765, np);
        viewGroup.setTag(520093766, Integer.valueOf(i));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final EW ew = new EW(viewGroup);
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                list.get(i2).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Uo.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        EW.this.EW = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        EW.this.EW = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(ew);
        if (z) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.Uo.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        ViewGroup viewGroup2 = viewGroup;
                        Uo.NP(viewGroup2, (NP) viewGroup.getTag(520093765), (Integer) viewGroup2.getTag(520093766));
                    } catch (Exception e) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Uo.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z2) {
                try {
                    NP np2 = (NP) viewGroup.getTag(520093765);
                    if (np2 != null) {
                        np2.EW(z2);
                        ViewGroup viewGroup2 = viewGroup;
                        Uo.NP(viewGroup2, np2, (Integer) viewGroup2.getTag(520093766));
                    }
                } catch (Exception e) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Uo.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                NP np2 = (NP) viewGroup.getTag(520093765);
                if (np2 != null) {
                    np2.EW();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                NP np2 = (NP) viewGroup.getTag(520093765);
                if (np2 != null) {
                    np2.NP();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean EW(View view, int i) {
        return com.bytedance.sdk.openadsdk.core.MP.EW(view, 20, i);
    }
}
