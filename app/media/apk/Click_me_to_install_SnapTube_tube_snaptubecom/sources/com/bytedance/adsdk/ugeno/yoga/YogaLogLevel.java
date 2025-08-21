package com.bytedance.adsdk.ugeno.yoga;
@com.bytedance.adsdk.ugeno.yoga.EW.EW
/* loaded from: classes.dex */
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);
    
    private final int oIF;

    YogaLogLevel(int i) {
        this.oIF = i;
    }

    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    public static YogaLogLevel fromInt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return FATAL;
                            }
                            throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
                        }
                        return VERBOSE;
                    }
                    return DEBUG;
                }
                return INFO;
            }
            return WARN;
        }
        return ERROR;
    }
}
