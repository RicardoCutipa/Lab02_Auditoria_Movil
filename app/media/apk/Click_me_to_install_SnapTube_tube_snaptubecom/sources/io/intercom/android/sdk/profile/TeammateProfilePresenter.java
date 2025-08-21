package io.intercom.android.sdk.profile;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.intercom.commons.utilities.ScreenUtils;
import com.intercom.commons.utilities.TimeProvider;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.models.LastParticipatingAdmin;
import io.intercom.android.sdk.models.Location;
import io.intercom.android.sdk.models.Participant;
import io.intercom.android.sdk.models.SocialAccount;
import io.intercom.android.sdk.profile.ProfilePresenter;
import io.intercom.android.sdk.utilities.AvatarUtils;
import io.intercom.android.sdk.utilities.BackgroundUtils;
import io.intercom.android.sdk.utilities.ColorUtils;
import io.intercom.android.sdk.utilities.GroupConversationTextFormatter;
import io.intercom.android.sdk.utilities.IntentUtils;
import io.intercom.android.sdk.utilities.LocationFormatter;
import io.intercom.android.sdk.utilities.WindowUtils;
import io.intercom.android.sdk.views.ActiveStatePresenter;
import java.util.Date;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class TeammateProfilePresenter {
    private static final int FADE_DURATION_MS = 150;
    private final ActiveStatePresenter activeStatePresenter;
    private final View activeStateView;
    private final Provider<AppConfig> appConfigProvider;
    private final LinearLayout avatarHolder;
    private final Drawable avatarStroke;
    private final ImageView avatarView1;
    private final ImageView avatarView2;
    private final ImageView avatarView3;
    private final ImageView bioImageView;
    private final LinearLayout bioLayout;
    private final TextView bioView;
    private final int borderSize;
    private final ViewGroup contentView;
    private final LinearLayout groupConversationBanner;
    private final TextView groupConversationTitle;
    private final View groupSeparator;
    Location lastAdminLocation;
    private final ImageView linkedInButton;
    private final ImageView locationImageView;
    private final LinearLayout locationLayout;
    final TextView locationView;
    private final ProfilePresenter profilePresenter;
    private final ImageView roleImageView;
    private final LinearLayout roleLayout;
    private final TextView roleView;
    private final ViewGroup rootLayout;
    @ColorInt
    private final int secondaryColor;
    private final LinearLayout socialLayout;
    private final TextView subtitleView;
    private final Runnable timeUpdate = new Runnable() { // from class: io.intercom.android.sdk.profile.TeammateProfilePresenter.3
        @Override // java.lang.Runnable
        public void run() {
            TeammateProfilePresenter.this.locationView.removeCallbacks(this);
            CharSequence locationString = LocationFormatter.getLocationString(TeammateProfilePresenter.this.locationView.getContext(), TeammateProfilePresenter.this.lastAdminLocation, new Date());
            TeammateProfilePresenter teammateProfilePresenter = TeammateProfilePresenter.this;
            teammateProfilePresenter.setTextAndVisibility(teammateProfilePresenter.locationView, teammateProfilePresenter.locationLayout, locationString);
            LocationFormatter.postOnNextMinute(TeammateProfilePresenter.this.locationView, this, TimeProvider.SYSTEM);
        }
    };
    private final TextView titleView;
    private final TextView titleViewNameOnly;
    private final ProfileToolbarBehavior toolbarBehavior;
    private final Space topSpacer;
    private final ImageView twitterButton;
    private final ImageView wallpaperImageView;

    public TeammateProfilePresenter(CoordinatorLayout coordinatorLayout, ProfilePresenter profilePresenter, Provider<AppConfig> provider) {
        this.profilePresenter = profilePresenter;
        this.appConfigProvider = provider;
        int secondaryColor = provider.get().getSecondaryColor();
        this.secondaryColor = secondaryColor;
        ViewGroup viewGroup = (ViewGroup) coordinatorLayout.findViewById(R.id.intercom_teammate_profile_container_view);
        this.rootLayout = viewGroup;
        viewGroup.setBackgroundColor(secondaryColor);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.toolbar_content_container);
        this.contentView = viewGroup2;
        this.topSpacer = (Space) viewGroup.findViewById(R.id.intercom_avatar_spacer);
        this.titleView = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_title);
        this.titleViewNameOnly = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_title_name_only);
        this.subtitleView = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_subtitle);
        this.roleView = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_role);
        this.locationView = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_location);
        this.bioView = (TextView) viewGroup.findViewById(R.id.intercom_collapsing_bio);
        this.roleLayout = (LinearLayout) viewGroup.findViewById(R.id.intercom_collapsing_role_layout);
        this.locationLayout = (LinearLayout) viewGroup.findViewById(R.id.intercom_collapsing_location_layout);
        this.bioLayout = (LinearLayout) viewGroup.findViewById(R.id.intercom_collapsing_bio_layout);
        this.roleImageView = (ImageView) viewGroup.findViewById(R.id.intercom_role_icon);
        this.locationImageView = (ImageView) viewGroup.findViewById(R.id.intercom_location_icon);
        this.bioImageView = (ImageView) viewGroup.findViewById(R.id.intercom_bio_icon);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.intercom_collapsing_teammate_avatar1);
        this.avatarView1 = imageView;
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.intercom_collapsing_teammate_avatar2);
        this.avatarView2 = imageView2;
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.intercom_collapsing_teammate_avatar3);
        this.avatarView3 = imageView3;
        this.activeStateView = viewGroup.findViewById(R.id.intercom_collapsing_teammate_active_state);
        this.twitterButton = (ImageView) viewGroup.findViewById(R.id.twitter_button);
        this.linkedInButton = (ImageView) viewGroup.findViewById(R.id.linkedin_button);
        ImageView imageView4 = (ImageView) coordinatorLayout.findViewById(R.id.teammate_wallpaper_image);
        this.wallpaperImageView = imageView4;
        this.socialLayout = (LinearLayout) coordinatorLayout.findViewById(R.id.social_button_layout);
        this.groupConversationBanner = (LinearLayout) coordinatorLayout.findViewById(R.id.intercom_group_conversations_banner);
        this.groupConversationTitle = (TextView) coordinatorLayout.findViewById(R.id.intercom_group_conversations_banner_title);
        this.groupSeparator = coordinatorLayout.findViewById(R.id.intercom_teammate_group_separator);
        this.avatarHolder = (LinearLayout) coordinatorLayout.findViewById(R.id.intercom_group_avatar_holder);
        this.toolbarBehavior = new TeammateProfileToolbarBehavior(viewGroup);
        this.activeStatePresenter = new ActiveStatePresenter();
        int dpToPx = ScreenUtils.dpToPx(2.0f, coordinatorLayout.getContext());
        this.borderSize = dpToPx;
        Drawable drawable = ContextCompat.getDrawable(coordinatorLayout.getContext(), R.drawable.intercom_solid_circle);
        this.avatarStroke = drawable;
        drawable.setColorFilter(secondaryColor, PorterDuff.Mode.MULTIPLY);
        drawable.setAlpha(100);
        BackgroundUtils.setBackground(imageView, drawable);
        BackgroundUtils.setBackground(imageView2, drawable);
        BackgroundUtils.setBackground(imageView3, drawable);
        imageView.setPadding(dpToPx, dpToPx, dpToPx, dpToPx);
        imageView2.setPadding(dpToPx, dpToPx, dpToPx, dpToPx);
        imageView3.setPadding(dpToPx, dpToPx, dpToPx, dpToPx);
        profilePresenter.loadWallpaperInto(imageView4);
        updateColors(provider.get().secondaryColorRenderDarkText());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup2.getLayoutParams();
        layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin + WindowUtils.getStatusBarHeight(viewGroup2.getResources()), layoutParams.rightMargin, layoutParams.bottomMargin);
        viewGroup2.setLayoutParams(layoutParams);
        viewGroup2.startAnimation(AnimationUtils.loadAnimation(viewGroup2.getContext(), R.anim.intercom_profile_slide_in));
    }

    private void setGroupConversationParticipants(List<Participant> list, int i) {
        if (list.size() > 0) {
            this.groupConversationBanner.setVisibility(0);
        } else {
            this.groupConversationBanner.setVisibility(8);
        }
        this.avatarHolder.removeAllViews();
        Context context = this.avatarHolder.getContext();
        int dpToPx = ScreenUtils.dpToPx(8.0f, context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.intercom_group_conversations_banner_padding);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.intercom_teammate_avatar_size);
        int i2 = (i - (dimensionPixelSize * 2)) / (dimensionPixelSize2 + dpToPx);
        if (i2 > list.size()) {
            i2 = list.size();
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 == i2 - 1 && i2 < list.size()) {
                TextView textView = new TextView(context);
                textView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setText("+" + ((list.size() - i2) + 1));
                this.avatarHolder.addView(textView);
            } else {
                Participant participant = list.get(i3);
                if (participant != Participant.NULL) {
                    ImageView imageView = new ImageView(context);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                    layoutParams.setMargins(0, 0, dpToPx, 0);
                    imageView.setLayoutParams(layoutParams);
                    AvatarUtils.loadAvatarIntoView(participant.getAvatar(), imageView, this.appConfigProvider.get());
                    this.avatarHolder.addView(imageView);
                }
            }
        }
    }

    private void setSocialAccounts(final SocialAccount socialAccount, final SocialAccount socialAccount2, final Context context) {
        SocialAccount socialAccount3 = SocialAccount.NULL;
        if (socialAccount == socialAccount3) {
            this.twitterButton.setVisibility(8);
        } else {
            this.twitterButton.setVisibility(0);
            this.twitterButton.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.profile.TeammateProfilePresenter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(socialAccount.getProfileUrl()));
                    IntentUtils.safelyOpenIntent(context, intent);
                }
            });
        }
        if (socialAccount2 == socialAccount3) {
            this.linkedInButton.setVisibility(8);
        } else {
            this.linkedInButton.setVisibility(0);
            this.linkedInButton.setOnClickListener(new View.OnClickListener() { // from class: io.intercom.android.sdk.profile.TeammateProfilePresenter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(socialAccount2.getProfileUrl()));
                    IntentUtils.safelyOpenIntent(context, intent);
                }
            });
        }
        if (this.linkedInButton.getVisibility() == 8 && this.twitterButton.getVisibility() == 8) {
            this.socialLayout.setVisibility(8);
        } else {
            this.socialLayout.setVisibility(0);
        }
    }

    private void updateColors(boolean z) {
        ColorUtils.setTextColorWhiteOrBlack(this.titleView, z);
        ColorUtils.setTextColorWhiteOrBlack(this.titleViewNameOnly, z);
        ColorUtils.setTextColorWhiteOrBlack(this.bioView, z);
        ColorUtils.setTextColorWhiteOrBlack(this.roleView, z);
        ColorUtils.setTextColorWhiteOrBlack(this.locationView, z);
        ColorUtils.setTextColorWhiteOrBlack(this.groupConversationTitle, z);
        ColorUtils.setImageColorWhiteOrBlack(this.roleImageView, z);
        ColorUtils.setImageColorWhiteOrBlack(this.locationImageView, z);
        ColorUtils.setImageColorWhiteOrBlack(this.bioImageView, z);
        Context context = this.rootLayout.getContext();
        this.groupSeparator.setBackgroundColor(ColorUtils.whiteOrDarkColor(context, z));
        int whiteOrBlackColor = ColorUtils.whiteOrBlackColor(context, this.appConfigProvider.get().secondaryColorRenderDarkText());
        this.twitterButton.setColorFilter(whiteOrBlackColor);
        this.linkedInButton.setColorFilter(whiteOrBlackColor);
        this.subtitleView.setTextColor(whiteOrBlackColor);
    }

    public ViewGroup getRootLayout() {
        return this.rootLayout;
    }

    public ProfileToolbarBehavior getToolbarBehavior() {
        return this.toolbarBehavior;
    }

    public void setPresence(LastParticipatingAdmin lastParticipatingAdmin, List<Participant> list, CharSequence charSequence, int i, AppBarLayout appBarLayout, ProfilePresenter.ProfileState profileState, View view, View view2) {
        boolean z;
        appBarLayout.p(this.toolbarBehavior);
        if (this.rootLayout.getAlpha() < 1.0f) {
            if (this.profilePresenter.isDidShowUnknown()) {
                this.rootLayout.setAlpha(1.0f);
                view.setAlpha(0.0f);
                if (profileState == ProfilePresenter.ProfileState.EXPANDED) {
                    z = true;
                } else {
                    z = false;
                }
                appBarLayout.setExpanded(z, true);
                this.profilePresenter.setDidShowUnknown(false);
            } else {
                this.rootLayout.animate().alpha(1.0f).setDuration(150L).start();
                view.animate().alpha(0.0f).setDuration(150L).start();
            }
        }
        Context context = this.rootLayout.getContext();
        this.titleView.setText(GroupConversationTextFormatter.groupConversationTitle(lastParticipatingAdmin.getFirstName(), list.size(), context));
        this.titleViewNameOnly.setText(lastParticipatingAdmin.getFirstName());
        setTeammateSubtitle(charSequence);
        int size = list.size();
        AvatarUtils.loadAvatarIntoView(lastParticipatingAdmin.getAvatar(), this.avatarView1, this.appConfigProvider.get());
        if (size > 0) {
            this.avatarView2.setVisibility(0);
            AvatarUtils.loadAvatarIntoView(list.get(size - 1).getAvatar(), this.avatarView2, this.appConfigProvider.get());
        } else {
            this.avatarView2.setVisibility(8);
        }
        if (size > 1) {
            this.avatarView3.setVisibility(0);
            AvatarUtils.loadAvatarIntoView(list.get(size - 2).getAvatar(), this.avatarView3, this.appConfigProvider.get());
        } else {
            this.avatarView3.setVisibility(8);
        }
        this.activeStateView.setVisibility(0);
        this.activeStatePresenter.presentStateDot(lastParticipatingAdmin.isActive(), this.activeStateView, this.appConfigProvider.get());
        setTextAndVisibility(this.roleView, this.roleLayout, lastParticipatingAdmin.getJobTitle());
        this.lastAdminLocation = lastParticipatingAdmin.getLocation();
        this.timeUpdate.run();
        setTextAndVisibility(this.bioView, this.bioLayout, lastParticipatingAdmin.getIntro());
        setSocialAccounts(lastParticipatingAdmin.getTwitter(), lastParticipatingAdmin.getLinkedIn(), context);
        if (i == 0) {
            i = ScreenUtils.getScreenDimensions(context).x;
        }
        setGroupConversationParticipants(list, i);
        this.rootLayout.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), 0);
        int measuredHeight = this.rootLayout.getMeasuredHeight();
        view2.getLayoutParams().height = measuredHeight;
        view2.requestLayout();
        this.wallpaperImageView.getLayoutParams().height = measuredHeight;
        Resources resources = context.getResources();
        this.rootLayout.getLayoutParams().height = resources.getDimensionPixelSize(R.dimen.intercom_toolbar_height);
        this.rootLayout.requestLayout();
        this.profilePresenter.applyOffsetChangedListener(this.toolbarBehavior);
    }

    public void setTeammateSubtitle(@Nullable CharSequence charSequence) {
        this.subtitleView.setText(charSequence);
    }

    public void setTextAndVisibility(TextView textView, LinearLayout linearLayout, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        textView.setText(charSequence);
        this.topSpacer.setVisibility(0);
    }

    public void stopUpdatingTime() {
        this.locationView.removeCallbacks(this.timeUpdate);
    }
}
