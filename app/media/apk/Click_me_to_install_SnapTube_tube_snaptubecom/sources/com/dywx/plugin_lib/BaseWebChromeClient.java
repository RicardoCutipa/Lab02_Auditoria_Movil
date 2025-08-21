package com.dywx.plugin_lib;

import android.graphics.Bitmap;
import android.webkit.WebChromeClient;
/* loaded from: classes2.dex */
public class BaseWebChromeClient extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        Bitmap bitmap;
        try {
            bitmap = super.getDefaultVideoPoster();
        } catch (Exception unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
        }
        return bitmap;
    }
}
