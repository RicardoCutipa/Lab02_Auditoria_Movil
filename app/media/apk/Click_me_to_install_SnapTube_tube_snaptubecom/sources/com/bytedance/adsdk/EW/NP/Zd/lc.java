package com.bytedance.adsdk.EW.NP.Zd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public enum lc implements oA {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI("*", 4),
    DIVISION("/", 4),
    MOD("%", 4);
    
    private final String UtC;
    private final int du;
    private static final Map<String, lc> Mw = new HashMap(128);
    private static final Set<lc> PS = new HashSet();

    static {
        lc[] values;
        for (lc lcVar : values()) {
            Mw.put(lcVar.EW(), lcVar);
            PS.add(lcVar);
        }
    }

    lc(String str, int i) {
        this.UtC = str;
        this.du = i;
    }

    public static lc EW(String str) {
        return Mw.get(str);
    }

    public int NP() {
        return this.du;
    }

    public static boolean EW(oA oAVar) {
        return oAVar instanceof lc;
    }

    public String EW() {
        return this.UtC;
    }
}
