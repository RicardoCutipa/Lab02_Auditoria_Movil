package com.snaptube.premium.home;

import android.os.Bundle;
/* loaded from: classes4.dex */
public interface a {

    /* renamed from: com.snaptube.premium.home.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0412a {
        public static /* synthetic */ void a(a aVar, String str, Bundle bundle, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    bundle = null;
                }
                aVar.p1(str, bundle);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
    }

    void p1(String str, Bundle bundle);
}
