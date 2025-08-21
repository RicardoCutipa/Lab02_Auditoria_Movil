package com.github.luben.zstd;
/* loaded from: classes2.dex */
abstract class SharedDictBase extends AutoCloseBase {
    public void finalize() {
        close();
    }
}
