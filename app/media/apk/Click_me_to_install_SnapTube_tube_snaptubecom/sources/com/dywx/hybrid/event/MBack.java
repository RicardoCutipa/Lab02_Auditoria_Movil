package com.dywx.hybrid.event;

import com.dywx.hybrid.bridge.HandlerMethod;
import com.dywx.hybrid.bridge.Parameter;
/* loaded from: classes2.dex */
public class MBack extends EventBase {
    @HandlerMethod
    public void back(@Parameter("value") int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.a.finish();
                    return;
                }
                return;
            }
            this.a.onBackPressed();
        } else if (this.b.canGoBack()) {
            this.b.goBack();
        } else {
            this.a.onBackPressed();
        }
    }

    public boolean onBackPressed() {
        if (onEvent(null)) {
            return true;
        }
        if (this.b.canGoBack()) {
            this.b.goBack();
            return true;
        }
        return false;
    }
}
