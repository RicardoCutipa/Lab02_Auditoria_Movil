package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.b;
import o.dh;
/* loaded from: classes2.dex */
public abstract class ClientInfo {

    /* loaded from: classes2.dex */
    public enum ClientType {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);
        
        private final int value;

        ClientType(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract ClientInfo a();

        public abstract a b(dh dhVar);

        public abstract a c(ClientType clientType);
    }

    public static a a() {
        return new b.C0205b();
    }

    public abstract dh b();

    public abstract ClientType c();
}
