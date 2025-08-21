package com.bytedance.adsdk.EW.NP.Zd;

import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public enum Zd implements oA {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(RequestTimeModel.DELIMITER);
    
    private static final Map<String, Zd> bTk;
    private final String oIF;

    static {
        HashMap hashMap = new HashMap(128);
        bTk = hashMap;
        for (Zd zd : hashMap.values()) {
            bTk.put(zd.EW(), zd);
        }
    }

    Zd(String str) {
        this.oIF = str;
    }

    public static boolean EW(oA oAVar) {
        return oAVar instanceof Zd;
    }

    public String EW() {
        return this.oIF;
    }
}
