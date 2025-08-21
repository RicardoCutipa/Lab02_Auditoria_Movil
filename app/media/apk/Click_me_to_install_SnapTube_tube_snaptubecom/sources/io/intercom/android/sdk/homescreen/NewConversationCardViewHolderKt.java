package io.intercom.android.sdk.homescreen;

import android.widget.ImageView;
import com.google.android.material.imageview.ShapeableImageView;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.databinding.IntercomNewConversationCardAvatarsBinding;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.utilities.AvatarUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.vu0;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/intercom/android/sdk/databinding/IntercomNewConversationCardAvatarsBinding;", "Lio/intercom/android/sdk/models/TeamPresence;", "teamPresence", "Lo/dd8;", "renderTeamPresence", "(Lio/intercom/android/sdk/databinding/IntercomNewConversationCardAvatarsBinding;Lio/intercom/android/sdk/models/TeamPresence;)V", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class NewConversationCardViewHolderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderTeamPresence(IntercomNewConversationCardAvatarsBinding intercomNewConversationCardAvatarsBinding, TeamPresence teamPresence) {
        List m = vu0.m(intercomNewConversationCardAvatarsBinding.helpCenterArticleAvatar1, intercomNewConversationCardAvatarsBinding.helpCenterArticleAvatar2, intercomNewConversationCardAvatarsBinding.helpCenterArticleAvatar3);
        List<Participant> activeAdmins = teamPresence.getActiveAdmins();
        cr3.e(activeAdmins, "teamPresence.activeAdmins");
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.D0(activeAdmins, 3)) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            ((ShapeableImageView) m.get(i)).setVisibility(0);
            AvatarUtils.loadAvatarIntoView(((Participant) obj).getAvatar(), (ImageView) m.get(i), Injector.get().getAppConfigProvider().get());
            i = i2;
        }
    }
}
