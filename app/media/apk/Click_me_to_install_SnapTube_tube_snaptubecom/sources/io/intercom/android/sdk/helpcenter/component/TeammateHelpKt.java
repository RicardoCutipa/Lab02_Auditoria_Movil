package io.intercom.android.sdk.helpcenter.component;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import io.intercom.android.sdk.Injector;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.activities.IntercomMessengerActivity;
import io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpAvatarsBinding;
import io.intercom.android.sdk.databinding.IntercomViewHelpCenterTeamHelpBinding;
import io.intercom.android.sdk.helpcenter.articles.ArticleStatsArguments;
import io.intercom.android.sdk.helpcenter.articles.ArticleViewState;
import io.intercom.android.sdk.helpcenter.component.TeammateHelpKt;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.models.TeamPresence;
import io.intercom.android.sdk.utilities.AvatarUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.vu0;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;", "Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$TeamPresenceState;", "teamPresenceState", "Lo/dd8;", "renderTeamPresence", "(Lio/intercom/android/sdk/databinding/IntercomViewHelpCenterTeamHelpBinding;Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$TeamPresenceState;)V", "", "articleId", "currentState", "Lio/intercom/android/sdk/identity/AppConfig;", "appConfig", "Lio/intercom/android/sdk/models/TeamPresence;", "teamPresence", "metricPlace", "", "isFromSearchBrowse", "computeViewState", "(Ljava/lang/String;Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$TeamPresenceState;Lio/intercom/android/sdk/identity/AppConfig;Lio/intercom/android/sdk/models/TeamPresence;Ljava/lang/String;Z)Lio/intercom/android/sdk/helpcenter/articles/ArticleViewState$TeamPresenceState;", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class TeammateHelpKt {
    @NotNull
    public static final ArticleViewState.TeamPresenceState computeViewState(@NotNull String str, @NotNull ArticleViewState.TeamPresenceState teamPresenceState, @NotNull AppConfig appConfig, @NotNull TeamPresence teamPresence, @NotNull String str2, boolean z) {
        int i;
        String str3;
        cr3.f(str, "articleId");
        cr3.f(teamPresenceState, "currentState");
        cr3.f(appConfig, "appConfig");
        cr3.f(teamPresence, "teamPresence");
        cr3.f(str2, "metricPlace");
        int messageButtonText = teamPresenceState.getMessageButtonText();
        int messageButtonIcon = teamPresenceState.getMessageButtonIcon();
        int messageTitleText = teamPresenceState.getMessageTitleText();
        if (!appConfig.isAccessToTeammateEnabled()) {
            messageButtonText = R.string.intercom_ask_a_question;
            messageButtonIcon = R.drawable.intercom_conversation_card_question;
            messageTitleText = R.string.intercom_bot_expectation_text;
            i = 8;
            str3 = MetricTracker.Context.STYLE_BOT;
        } else {
            i = 0;
            str3 = MetricTracker.Context.STYLE_HUMAN;
        }
        String str4 = str3;
        ArticleViewState.Companion companion = ArticleViewState.Companion;
        List<Participant> activeAdmins = teamPresence.getActiveAdmins();
        cr3.e(activeAdmins, "teamPresence.activeAdmins");
        List<ArticleViewState.AvatarState> computeAvatarState = companion.computeAvatarState(activeAdmins);
        return teamPresenceState.copy(str, messageTitleText, messageButtonText, messageButtonIcon, appConfig.getPrimaryColor(), i, computeAvatarState, str2, str4, z);
    }

    public static final void renderTeamPresence(@NotNull IntercomViewHelpCenterTeamHelpBinding intercomViewHelpCenterTeamHelpBinding, @NotNull final ArticleViewState.TeamPresenceState teamPresenceState) {
        cr3.f(intercomViewHelpCenterTeamHelpBinding, "<this>");
        cr3.f(teamPresenceState, "teamPresenceState");
        intercomViewHelpCenterTeamHelpBinding.helpCenterArticleContactTitle.setText(teamPresenceState.getMessageTitleText());
        IntercomViewHelpCenterTeamHelpAvatarsBinding intercomViewHelpCenterTeamHelpAvatarsBinding = intercomViewHelpCenterTeamHelpBinding.helpCenterArticleAvatars;
        int i = 0;
        List m = vu0.m(intercomViewHelpCenterTeamHelpAvatarsBinding.helpCenterArticleAvatar1, intercomViewHelpCenterTeamHelpAvatarsBinding.helpCenterArticleAvatar2, intercomViewHelpCenterTeamHelpAvatarsBinding.helpCenterArticleAvatar3);
        intercomViewHelpCenterTeamHelpBinding.helpCenterArticleAvatars.getRoot().setVisibility(teamPresenceState.getAvatarComponentVisibility());
        for (Object obj : CollectionsKt___CollectionsKt.D0(teamPresenceState.getAvatars(), 3)) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            ArticleViewState.AvatarState avatarState = (ArticleViewState.AvatarState) obj;
            ((ShapeableImageView) m.get(i)).setVisibility(avatarState.getVisibility());
            AvatarUtils.loadAvatarIntoView(avatarState.getAvatar(), (ImageView) m.get(i), Injector.get().getAppConfigProvider().get());
            i = i2;
        }
        ColorStateList valueOf = ColorStateList.valueOf(teamPresenceState.getMessageButtonColor());
        cr3.e(valueOf, "valueOf(teamPresenceState.messageButtonColor)");
        final MaterialButton materialButton = intercomViewHelpCenterTeamHelpBinding.helpCenterArticleSendMessage;
        materialButton.setText(teamPresenceState.getMessageButtonText());
        materialButton.setIconResource(teamPresenceState.getMessageButtonIcon());
        materialButton.setIconTint(valueOf);
        materialButton.setRippleColor(valueOf);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: o.cz7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TeammateHelpKt.m491renderTeamPresence$lambda2$lambda1(ArticleViewState.TeamPresenceState.this, materialButton, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderTeamPresence$lambda-2$lambda-1  reason: not valid java name */
    public static final void m491renderTeamPresence$lambda2$lambda1(ArticleViewState.TeamPresenceState teamPresenceState, MaterialButton materialButton, View view) {
        cr3.f(teamPresenceState, "$teamPresenceState");
        cr3.f(materialButton, "$this_apply");
        Injector.get().getMetricTracker().clickedNewConversation(teamPresenceState.getMetricPlace(), teamPresenceState.getMetricContext(), teamPresenceState.isFromSearchBrowse());
        if (teamPresenceState.getArticleId().length() == 0) {
            materialButton.getContext().startActivity(IntercomMessengerActivity.openComposer(materialButton.getContext(), ""));
        } else {
            materialButton.getContext().startActivity(IntercomMessengerActivity.openComposerFromArticle(materialButton.getContext(), new ArticleStatsArguments(teamPresenceState.getArticleId(), teamPresenceState.isFromSearchBrowse())));
        }
    }
}
