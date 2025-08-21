package com.bytedance.sdk.component.adexpress.oA;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.EW.XiW;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class Zd {
    private WeakReference<XiW> EW;

    public Zd(XiW xiW) {
        this.EW = new WeakReference<>(xiW);
    }

    public void EW(XiW xiW) {
        this.EW = new WeakReference<>(xiW);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<XiW> weakReference = this.EW;
        if (weakReference != null && weakReference.get() != null) {
            this.EW.get().invokeMethod(str);
        }
    }
}
