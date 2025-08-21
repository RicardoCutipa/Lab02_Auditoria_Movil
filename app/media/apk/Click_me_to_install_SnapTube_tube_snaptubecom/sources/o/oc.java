package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.ads.R$id;
import com.snaptube.ads.nativead.AdProgressRoundTextView;
import com.snaptube.ads.nativead.AdSplashCoverImageView;
import com.snaptube.ads.view.CloseReportLayout;
import com.snaptube.ads.view.SplashAdView;
/* loaded from: classes3.dex */
public final class oc implements es8 {
    public final TextView A;
    public final AppCompatImageView B;
    public final SplashAdView a;
    public final AppCompatImageView b;
    public final TextView c;
    public final TextView d;
    public final AppCompatImageView e;
    public final AppCompatImageView f;
    public final CloseReportLayout g;
    public final SplashAdView h;
    public final AppCompatImageView i;
    public final TextView j;
    public final ImageView k;
    public final ConstraintLayout l;
    public final AppCompatImageView m;
    public final CloseReportLayout n;

    /* renamed from: o  reason: collision with root package name */
    public final CardView f617o;
    public final TextView p;
    public final ImageFilterView q;
    public final AdProgressRoundTextView r;
    public final TextView s;
    public final ConstraintLayout t;
    public final ConstraintLayout u;
    public final TextView v;
    public final AdProgressRoundTextView w;
    public final AdSplashCoverImageView x;
    public final CardView y;
    public final ImageFilterView z;

    public oc(SplashAdView splashAdView, AppCompatImageView appCompatImageView, TextView textView, TextView textView2, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, CloseReportLayout closeReportLayout, SplashAdView splashAdView2, AppCompatImageView appCompatImageView4, TextView textView3, ImageView imageView, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView5, CloseReportLayout closeReportLayout2, CardView cardView, TextView textView4, ImageFilterView imageFilterView, AdProgressRoundTextView adProgressRoundTextView, TextView textView5, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView6, AdProgressRoundTextView adProgressRoundTextView2, AdSplashCoverImageView adSplashCoverImageView, CardView cardView2, ImageFilterView imageFilterView2, TextView textView7, AppCompatImageView appCompatImageView6) {
        this.a = splashAdView;
        this.b = appCompatImageView;
        this.c = textView;
        this.d = textView2;
        this.e = appCompatImageView2;
        this.f = appCompatImageView3;
        this.g = closeReportLayout;
        this.h = splashAdView2;
        this.i = appCompatImageView4;
        this.j = textView3;
        this.k = imageView;
        this.l = constraintLayout;
        this.m = appCompatImageView5;
        this.n = closeReportLayout2;
        this.f617o = cardView;
        this.p = textView4;
        this.q = imageFilterView;
        this.r = adProgressRoundTextView;
        this.s = textView5;
        this.t = constraintLayout2;
        this.u = constraintLayout3;
        this.v = textView6;
        this.w = adProgressRoundTextView2;
        this.x = adSplashCoverImageView;
        this.y = cardView2;
        this.z = imageFilterView2;
        this.A = textView7;
        this.B = appCompatImageView6;
    }

    public static oc a(View view) {
        int i = R$id.ad_text_label;
        AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
        if (appCompatImageView != null) {
            i = R$id.auto_close_timer;
            TextView textView = (TextView) fs8.a(view, i);
            if (textView != null) {
                i = R$id.btn_remove_ad;
                TextView textView2 = (TextView) fs8.a(view, i);
                if (textView2 != null) {
                    i = R$id.btn_voice;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) fs8.a(view, i);
                    if (appCompatImageView2 != null) {
                        i = R$id.close_icon;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) fs8.a(view, i);
                        if (appCompatImageView3 != null) {
                            i = R$id.close_layout;
                            CloseReportLayout closeReportLayout = (CloseReportLayout) fs8.a(view, i);
                            if (closeReportLayout != null) {
                                SplashAdView splashAdView = (SplashAdView) view;
                                i = R$id.end_card_ad_text_label;
                                AppCompatImageView appCompatImageView4 = (AppCompatImageView) fs8.a(view, i);
                                if (appCompatImageView4 != null) {
                                    i = R$id.end_card_auto_close_timer;
                                    TextView textView3 = (TextView) fs8.a(view, i);
                                    if (textView3 != null) {
                                        i = R$id.end_card_background;
                                        ImageView imageView = (ImageView) fs8.a(view, i);
                                        if (imageView != null) {
                                            i = R$id.end_card_btn_remove_ad;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
                                            if (constraintLayout != null) {
                                                i = R$id.end_card_close_icon;
                                                AppCompatImageView appCompatImageView5 = (AppCompatImageView) fs8.a(view, i);
                                                if (appCompatImageView5 != null) {
                                                    i = R$id.end_card_close_layout;
                                                    CloseReportLayout closeReportLayout2 = (CloseReportLayout) fs8.a(view, i);
                                                    if (closeReportLayout2 != null) {
                                                        i = R$id.end_card_container;
                                                        CardView cardView = (CardView) fs8.a(view, i);
                                                        if (cardView != null) {
                                                            i = R$id.end_card_description;
                                                            TextView textView4 = (TextView) fs8.a(view, i);
                                                            if (textView4 != null) {
                                                                i = R$id.end_card_icon;
                                                                ImageFilterView imageFilterView = (ImageFilterView) fs8.a(view, i);
                                                                if (imageFilterView != null) {
                                                                    i = R$id.end_card_nativeAdCallToAction;
                                                                    AdProgressRoundTextView adProgressRoundTextView = (AdProgressRoundTextView) fs8.a(view, i);
                                                                    if (adProgressRoundTextView != null) {
                                                                        i = R$id.end_card_title;
                                                                        TextView textView5 = (TextView) fs8.a(view, i);
                                                                        if (textView5 != null) {
                                                                            i = R$id.feedback_layout;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, i);
                                                                            if (constraintLayout2 != null) {
                                                                                i = R$id.main_container;
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) fs8.a(view, i);
                                                                                if (constraintLayout3 != null) {
                                                                                    i = R$id.nativeAdBody;
                                                                                    TextView textView6 = (TextView) fs8.a(view, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R$id.nativeAdCallToAction;
                                                                                        AdProgressRoundTextView adProgressRoundTextView2 = (AdProgressRoundTextView) fs8.a(view, i);
                                                                                        if (adProgressRoundTextView2 != null) {
                                                                                            i = R$id.nativeAdCover;
                                                                                            AdSplashCoverImageView adSplashCoverImageView = (AdSplashCoverImageView) fs8.a(view, i);
                                                                                            if (adSplashCoverImageView != null) {
                                                                                                i = R$id.nativeAdCoverContainer;
                                                                                                CardView cardView2 = (CardView) fs8.a(view, i);
                                                                                                if (cardView2 != null) {
                                                                                                    i = R$id.nativeAdIcon;
                                                                                                    ImageFilterView imageFilterView2 = (ImageFilterView) fs8.a(view, i);
                                                                                                    if (imageFilterView2 != null) {
                                                                                                        i = R$id.nativeAdTitle;
                                                                                                        TextView textView7 = (TextView) fs8.a(view, i);
                                                                                                        if (textView7 != null) {
                                                                                                            i = R$id.splash_background;
                                                                                                            AppCompatImageView appCompatImageView6 = (AppCompatImageView) fs8.a(view, i);
                                                                                                            if (appCompatImageView6 != null) {
                                                                                                                return new oc(splashAdView, appCompatImageView, textView, textView2, appCompatImageView2, appCompatImageView3, closeReportLayout, splashAdView, appCompatImageView4, textView3, imageView, constraintLayout, appCompatImageView5, closeReportLayout2, cardView, textView4, imageFilterView, adProgressRoundTextView, textView5, constraintLayout2, constraintLayout3, textView6, adProgressRoundTextView2, adSplashCoverImageView, cardView2, imageFilterView2, textView7, appCompatImageView6);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
