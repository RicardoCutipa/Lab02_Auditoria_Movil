package o;

import java.util.Map;
/* loaded from: classes5.dex */
public class kl1 {
    public String a;
    public byte[] b;

    public kl1(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public void a(Map map, String str, byte[] bArr) {
        ic1 ic1Var = new ic1(this.a, this.b);
        map.put("X-Goog-Device-Auth", String.format("device_id=%s,data=%s,content=%s", ic1Var.b(), ic1Var.a(fj9.b(str.getBytes(), str.getBytes().length + 1), 4), ic1Var.a(bArr, 20)));
    }
}
