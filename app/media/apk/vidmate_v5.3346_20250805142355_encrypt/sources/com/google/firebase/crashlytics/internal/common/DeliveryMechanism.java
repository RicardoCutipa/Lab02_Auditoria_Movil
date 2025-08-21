package com.google.firebase.crashlytics.internal.common;
/* loaded from: classes.dex */
public enum DeliveryMechanism {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f644a;

    DeliveryMechanism(int i6) {
        this.f644a = i6;
    }

    public static DeliveryMechanism determineFrom(String str) {
        if (str != null) {
            return APP_STORE;
        }
        return DEVELOPER;
    }

    public int getId() {
        return this.f644a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f644a);
    }
}
