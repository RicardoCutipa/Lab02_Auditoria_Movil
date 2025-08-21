package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public enum Jjt {
    STATIC(0, "static"),
    RELATIVE(1, "relative"),
    ABSOLUTE(2, "absolute");
    
    private final int Zd;
    private final String oA;

    Jjt(int i, String str) {
        this.Zd = i;
        this.oA = str;
    }

    public int EW() {
        return this.Zd;
    }

    public static Jjt EW(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return ABSOLUTE;
                }
                throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
            }
            return RELATIVE;
        }
        return STATIC;
    }

    public static Jjt EW(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -892481938:
                if (str.equals("static")) {
                    c = 0;
                    break;
                }
                break;
            case -554435892:
                if (str.equals("relative")) {
                    c = 1;
                    break;
                }
                break;
            case 1728122231:
                if (str.equals("absolute")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return STATIC;
            case 1:
                return RELATIVE;
            case 2:
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
