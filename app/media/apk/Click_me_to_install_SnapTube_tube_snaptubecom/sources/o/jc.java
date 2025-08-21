package o;

import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class jc {
    public final Owner a;
    public final Owner b;
    public final boolean c;
    public final CreativeType d;
    public final ImpressionType e;

    public jc(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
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

    public static jc a(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        zh9.c(creativeType, "CreativeType is null");
        zh9.c(impressionType, "ImpressionType is null");
        zh9.c(owner, "Impression owner is null");
        zh9.b(owner, creativeType, impressionType);
        return new jc(creativeType, impressionType, owner, owner2, z);
    }

    public boolean b() {
        if (Owner.NATIVE == this.a) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (Owner.NATIVE == this.b) {
            return true;
        }
        return false;
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, "impressionOwner", this.a);
        ng9.h(jSONObject, "mediaEventsOwner", this.b);
        ng9.h(jSONObject, "creativeType", this.d);
        ng9.h(jSONObject, "impressionType", this.e);
        ng9.h(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.c));
        return jSONObject;
    }
}
