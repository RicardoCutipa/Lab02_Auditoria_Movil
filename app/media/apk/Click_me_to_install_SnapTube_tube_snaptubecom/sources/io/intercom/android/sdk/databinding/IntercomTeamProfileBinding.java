package io.intercom.android.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.views.OfficeHoursTextView;
import o.es8;
import o.fs8;
/* loaded from: classes5.dex */
public final class IntercomTeamProfileBinding implements es8 {
    @NonNull
    public final OfficeHoursTextView intercomCollapsingOfficeHours;
    @NonNull
    public final ImageView intercomCollapsingTeamAvatar1;
    @NonNull
    public final ImageView intercomCollapsingTeamAvatar2;
    @NonNull
    public final ImageView intercomCollapsingTeamAvatar3;
    @NonNull
    public final TextView intercomCollapsingTeamBio;
    @NonNull
    public final TextView intercomCollapsingTeamName1;
    @NonNull
    public final TextView intercomCollapsingTeamName2;
    @NonNull
    public final TextView intercomCollapsingTeamName3;
    @NonNull
    public final TextView intercomCollapsingTitle;
    @NonNull
    public final FrameLayout intercomTeamProfile;
    @NonNull
    public final LinearLayout intercomTeamProfilesLayout;
    @NonNull
    private final FrameLayout rootView;
    @NonNull
    public final ImageView teamWallpaperImage;
    @NonNull
    public final RelativeLayout toolbarContentContainer;

    private IntercomTeamProfileBinding(@NonNull FrameLayout frameLayout, @NonNull OfficeHoursTextView officeHoursTextView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView4, @NonNull RelativeLayout relativeLayout) {
        this.rootView = frameLayout;
        this.intercomCollapsingOfficeHours = officeHoursTextView;
        this.intercomCollapsingTeamAvatar1 = imageView;
        this.intercomCollapsingTeamAvatar2 = imageView2;
        this.intercomCollapsingTeamAvatar3 = imageView3;
        this.intercomCollapsingTeamBio = textView;
        this.intercomCollapsingTeamName1 = textView2;
        this.intercomCollapsingTeamName2 = textView3;
        this.intercomCollapsingTeamName3 = textView4;
        this.intercomCollapsingTitle = textView5;
        this.intercomTeamProfile = frameLayout2;
        this.intercomTeamProfilesLayout = linearLayout;
        this.teamWallpaperImage = imageView4;
        this.toolbarContentContainer = relativeLayout;
    }

    @NonNull
    public static IntercomTeamProfileBinding bind(@NonNull View view) {
        int i = R.id.intercom_collapsing_office_hours;
        OfficeHoursTextView officeHoursTextView = (OfficeHoursTextView) fs8.a(view, i);
        if (officeHoursTextView != null) {
            i = R.id.intercom_collapsing_team_avatar1;
            ImageView imageView = (ImageView) fs8.a(view, i);
            if (imageView != null) {
                i = R.id.intercom_collapsing_team_avatar2;
                ImageView imageView2 = (ImageView) fs8.a(view, i);
                if (imageView2 != null) {
                    i = R.id.intercom_collapsing_team_avatar3;
                    ImageView imageView3 = (ImageView) fs8.a(view, i);
                    if (imageView3 != null) {
                        i = R.id.intercom_collapsing_team_bio;
                        TextView textView = (TextView) fs8.a(view, i);
                        if (textView != null) {
                            i = R.id.intercom_collapsing_team_name_1;
                            TextView textView2 = (TextView) fs8.a(view, i);
                            if (textView2 != null) {
                                i = R.id.intercom_collapsing_team_name_2;
                                TextView textView3 = (TextView) fs8.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.intercom_collapsing_team_name_3;
                                    TextView textView4 = (TextView) fs8.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.intercom_collapsing_title;
                                        TextView textView5 = (TextView) fs8.a(view, i);
                                        if (textView5 != null) {
                                            FrameLayout frameLayout = (FrameLayout) view;
                                            i = R.id.intercom_team_profiles_layout;
                                            LinearLayout linearLayout = (LinearLayout) fs8.a(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.team_wallpaper_image;
                                                ImageView imageView4 = (ImageView) fs8.a(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.toolbar_content_container;
                                                    RelativeLayout relativeLayout = (RelativeLayout) fs8.a(view, i);
                                                    if (relativeLayout != null) {
                                                        return new IntercomTeamProfileBinding(frameLayout, officeHoursTextView, imageView, imageView2, imageView3, textView, textView2, textView3, textView4, textView5, frameLayout, linearLayout, imageView4, relativeLayout);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static IntercomTeamProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IntercomTeamProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.intercom_team_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
