package o;

import java.util.HashSet;
import o.vf9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public abstract class ze9 extends vf9 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;

    public ze9(vf9.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }
}
