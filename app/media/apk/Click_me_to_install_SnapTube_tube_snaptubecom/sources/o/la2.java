package o;

import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class la2 {
    public Map a;

    public la2() {
    }

    public static la2 a(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", str);
        linkedHashMap.put("body", str2);
        la2 la2Var = new la2();
        la2Var.c(linkedHashMap);
        return la2Var;
    }

    public Map b() {
        return this.a;
    }

    public void c(Map map) {
        this.a = map;
    }

    public la2(Map map) {
        this.a = map;
    }
}
