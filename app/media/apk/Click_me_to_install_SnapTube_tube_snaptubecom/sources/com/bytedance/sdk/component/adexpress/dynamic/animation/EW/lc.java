package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public class lc {
    private static volatile lc EW;

    private lc() {
    }

    public static lc EW() {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public Zd EW(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        if (ew == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(ew.seu())) {
            return new YB(view, ew);
        }
        if ("translate".equals(ew.seu())) {
            return new Jjt(view, ew);
        }
        if ("ripple".equals(ew.seu())) {
            return new dZO(view, ew);
        }
        if ("marquee".equals(ew.seu())) {
            return new oIF(view, ew);
        }
        if ("waggle".equals(ew.seu())) {
            return new Mw(view, ew);
        }
        if ("shine".equals(ew.seu())) {
            return new ypP(view, ew);
        }
        if ("swing".equals(ew.seu())) {
            return new Wd(view, ew);
        }
        if ("fade".equals(ew.seu())) {
            return new EW(view, ew);
        }
        if ("rubIn".equals(ew.seu())) {
            return new AJB(view, ew);
        }
        if ("rotate".equals(ew.seu())) {
            return new seu(view, ew);
        }
        if ("cutIn".equals(ew.seu())) {
            return new bTk(view, ew);
        }
        if ("stretch".equals(ew.seu())) {
            return new dms(view, ew);
        }
        if ("bounce".equals(ew.seu())) {
            return new oA(view, ew);
        }
        return null;
    }
}
