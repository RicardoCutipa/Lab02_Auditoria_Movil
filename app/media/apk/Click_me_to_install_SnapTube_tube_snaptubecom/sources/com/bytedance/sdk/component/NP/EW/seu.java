package com.bytedance.sdk.component.NP.EW;

import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class seu {
    private String EW;
    private String NP;

    private seu(String str) {
        this.EW = str;
    }

    public static seu EW(String str) {
        return new seu(str);
    }

    public String EW() {
        return this.EW;
    }

    public Charset EW(Charset charset) {
        try {
            String str = this.NP;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
