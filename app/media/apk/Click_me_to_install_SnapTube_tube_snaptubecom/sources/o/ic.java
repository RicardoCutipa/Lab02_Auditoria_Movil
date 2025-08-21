package o;

import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class ic {
    public final Owner a;
    public final Owner b;
    public final boolean c;
    public final CreativeType d;
    public final ImpressionType e;

    public ic(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        this.d = creativeType;
        this.e = impressionType;
        this.a = owner;
        if (owner2 == null) {
            this.b = Owner.NONE;
        } else {
            this.b = owner2;
        }
        this.c = z;
    }

    public static ic a(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        bi9.c(creativeType, "CreativeType is null");
        bi9.c(impressionType, "ImpressionType is null");
        bi9.c(owner, "Impression owner is null");
        bi9.b(owner, creativeType, impressionType);
        return new ic(creativeType, impressionType, owner, owner2, z);
    }

    public boolean b() {
        if (Owner.NATIVE == this.a) {
            return true;
        }
        return false;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        sg9.h(jSONObject, "impressionOwner", this.a);
        sg9.h(jSONObject, "mediaEventsOwner", this.b);
        sg9.h(jSONObject, "creativeType", this.d);
        sg9.h(jSONObject, "impressionType", this.e);
        sg9.h(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.c));
        return jSONObject;
    }
}
