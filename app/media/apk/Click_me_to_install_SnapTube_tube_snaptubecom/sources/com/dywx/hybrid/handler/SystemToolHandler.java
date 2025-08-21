package com.dywx.hybrid.handler;

import android.content.ClipboardManager;
import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
import com.dywx.hybrid.handler.base.BaseUrlHandler;
/* loaded from: classes2.dex */
public class SystemToolHandler extends BaseUrlHandler {
    @HandlerMethod
    public void copyToClipboard(@Parameter("content") String str) {
        ((ClipboardManager) this.a.getSystemService("clipboard")).setText(str);
    }
}
