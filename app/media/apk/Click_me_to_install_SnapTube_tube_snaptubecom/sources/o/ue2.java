package o;

import com.snaptube.ads.feedback.AdFeedbackDataManager;
import o.iq3;
/* loaded from: classes3.dex */
public class ue2 implements iq3 {
    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        di6 request = aVar.request();
        return aVar.a(request.i().s(AdFeedbackDataManager.p().i(request.k().toString())).b());
    }
}
