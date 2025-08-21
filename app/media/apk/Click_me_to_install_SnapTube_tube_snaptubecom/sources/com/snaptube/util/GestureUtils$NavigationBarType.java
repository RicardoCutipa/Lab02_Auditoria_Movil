package com.snaptube.util;
/* loaded from: classes4.dex */
public enum GestureUtils$NavigationBarType {
    CLASSIC(0),
    GESTURES(1),
    GESTURES_THREE_STAGE(2),
    DOUBLE(3),
    UNKNOWN(-1);
    
    private final int type;

    GestureUtils$NavigationBarType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
