package com.tencent.shadow.core.runtime;

import android.content.Context;
import android.view.LayoutInflater;
/* loaded from: classes.dex */
public class ShadowLayoutInflater extends ShadowWebViewLayoutInflater {

    /* loaded from: classes.dex */
    public static class InnerInflater extends ShadowLayoutInflater {
        private InnerInflater(LayoutInflater layoutInflater, Context context, String str) {
            super(layoutInflater, context, str);
            setFactory2(new ShadowFactory2(str, this));
        }
    }

    public static ShadowLayoutInflater build(LayoutInflater layoutInflater, Context context, String str) {
        return new ShadowLayoutInflater(new InnerInflater(layoutInflater, context, str), context, str);
    }

    private ShadowLayoutInflater(LayoutInflater layoutInflater, Context context, String str) {
        super(layoutInflater, context);
    }
}
