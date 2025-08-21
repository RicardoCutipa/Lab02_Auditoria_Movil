package io.intercom.android.sdk.homescreen;

import io.intercom.android.sdk.models.Conversation;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.wu0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a \u0010\u0006\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"THREE_DAYS_MILLISECONDS", "", "filterRecentConversations", "", "Lio/intercom/android/sdk/models/Conversation;", "currentTime", "hasOlderUnreadConversations", "", "unReadConversationIds", "", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class ConversationListExtensionsKt {
    private static final long THREE_DAYS_MILLISECONDS = 259200000;

    @NotNull
    public static final List<Conversation> filterRecentConversations(@NotNull List<? extends Conversation> list, long j) {
        cr3.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Conversation) obj).getLastPart().getCreatedAt() * 1000 > j - THREE_DAYS_MILLISECONDS) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.C0(arrayList, 3);
    }

    public static final boolean hasOlderUnreadConversations(@NotNull List<? extends Conversation> list, @NotNull List<String> list2) {
        cr3.f(list, "<this>");
        cr3.f(list2, "unReadConversationIds");
        Set O0 = CollectionsKt___CollectionsKt.O0(list2);
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (Conversation conversation : list) {
            arrayList.add(conversation.getId());
        }
        return !CollectionsKt___CollectionsKt.A0(O0, arrayList).isEmpty();
    }
}
