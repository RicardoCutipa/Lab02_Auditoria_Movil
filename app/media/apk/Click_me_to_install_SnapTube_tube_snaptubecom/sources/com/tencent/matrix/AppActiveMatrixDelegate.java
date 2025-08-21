package com.tencent.matrix;

import android.app.Application;
import com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner;
import o.ij4;
import o.t83;
@Deprecated
/* loaded from: classes4.dex */
public enum AppActiveMatrixDelegate {
    INSTANCE;

    @Deprecated
    public static String getTopActivityName() {
        return ij4.d();
    }

    @Deprecated
    public void addListener(t83 t83Var) {
        ProcessUILifecycleOwner.y.e(t83Var);
    }

    public String getCurrentFragmentName() {
        return ProcessUILifecycleOwner.y.k();
    }

    public String getVisibleScene() {
        return ProcessUILifecycleOwner.y.m();
    }

    public void init(Application application) {
    }

    @Deprecated
    public boolean isAppForeground() {
        return ProcessUILifecycleOwner.y.p();
    }

    @Deprecated
    public void removeListener(t83 t83Var) {
        ProcessUILifecycleOwner.y.r(t83Var);
    }

    public void setCurrentFragmentName(String str) {
        ProcessUILifecycleOwner.y.s(str);
    }
}
