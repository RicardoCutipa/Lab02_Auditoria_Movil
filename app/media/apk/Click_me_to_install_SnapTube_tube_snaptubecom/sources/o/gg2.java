package o;

import android.os.Bundle;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.feedback.model.CustomField;
import com.wandoujia.feedback.model.FeedbackCustomId;
import com.wandoujia.feedback.model.Requester;
import com.wandoujia.feedback.model.Ticket;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public abstract class gg2 {
    public static final void a(Ticket ticket, long j, String str) {
        cr3.f(ticket, "<this>");
        if (ticket.getCustomFields() == null) {
            ticket.setCustomFields(new ArrayList());
        }
        List<CustomField> customFields = ticket.getCustomFields();
        cr3.d(customFields, "null cannot be cast to non-null type kotlin.collections.MutableList<com.wandoujia.feedback.model.CustomField>");
        ma8.c(customFields).add(new CustomField(j, str));
    }

    public static final void b(Ticket ticket) {
        cr3.f(ticket, "<this>");
        Requester requester = new Requester(null, null, 3, null);
        String g = eb8.g(GlobalConfig.getAppContext());
        requester.setEmail(g + "@dayuwuxian.com");
        requester.setName(g);
        ticket.setRequester(requester);
    }

    public static final void c(Ticket ticket, Bundle bundle) {
        cr3.f(ticket, "<this>");
        cr3.f(bundle, "bundle");
        for (Map.Entry entry : FeedbackCustomId.a.a().entrySet()) {
            Object obj = bundle.get((String) entry.getKey());
            if (obj != null) {
                a(ticket, ((Number) entry.getValue()).longValue(), obj.toString());
            }
        }
    }
}
