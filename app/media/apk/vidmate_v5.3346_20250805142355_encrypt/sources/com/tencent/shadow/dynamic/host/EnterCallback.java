package com.tencent.shadow.dynamic.host;

import android.view.View;
/* loaded from: classes.dex */
public interface EnterCallback {
    void onBeforeEnter();

    void onCloseLoadingView();

    void onEnterComplete();

    void onShowLoadingView(View view);
}
