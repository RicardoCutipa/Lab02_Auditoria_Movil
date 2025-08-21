package com.dywx.hybrid.event;

import android.content.Intent;
import o.nv3;
import o.wp3;
/* loaded from: classes2.dex */
public class ActivityEvent extends EventBase {
    public void onActivityResult(int i, int i2, Intent intent) {
        nv3 nv3Var = new nv3();
        nv3Var.s("requestCode", Integer.valueOf(i));
        nv3Var.s("resultCode", Integer.valueOf(i2));
        nv3Var.t("data", wp3.b(intent));
        onEvent(nv3Var);
    }

    public void onPause() {
        onEvent(Boolean.FALSE);
    }

    public void onResume() {
        onEvent(Boolean.TRUE);
    }
}
