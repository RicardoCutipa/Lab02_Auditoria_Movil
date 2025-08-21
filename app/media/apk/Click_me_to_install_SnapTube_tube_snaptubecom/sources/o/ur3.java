package o;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.dayuwuxian.safebox.R$id;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.view.SpectrumView;
/* loaded from: classes2.dex */
public final class ur3 implements es8 {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final ConstraintLayout c;
    public final View d;
    public final Group e;
    public final DownloadThumbView f;
    public final ImageView g;
    public final ImageView h;
    public final AppCompatImageView i;
    public final ImageView j;
    public final ImageView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;

    /* renamed from: o  reason: collision with root package name */
    public final SpectrumView f665o;

    public ur3(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, View view, Group group, DownloadThumbView downloadThumbView, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3, SpectrumView spectrumView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = constraintLayout3;
        this.d = view;
        this.e = group;
        this.f = downloadThumbView;
        this.g = imageView;
        this.h = imageView2;
        this.i = appCompatImageView;
        this.j = imageView3;
        this.k = imageView4;
        this.l = textView;
        this.m = textView2;
        this.n = textView3;
        this.f665o = spectrumView;
    }

    public static ur3 a(View view) {
        View a;
        int i = R$id.cl_meta_infos;
        ConstraintLayout constraintLayout = (ConstraintLayout) fs8.a(view, i);
        if (constraintLayout != null) {
            i = R$id.cl_spectrum;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) fs8.a(view, i);
            if (constraintLayout2 != null && (a = fs8.a(view, (i = R$id.click_view))) != null) {
                i = R$id.group_file_size;
                Group group = (Group) fs8.a(view, i);
                if (group != null) {
                    i = R$id.icon_layout;
                    DownloadThumbView downloadThumbView = (DownloadThumbView) fs8.a(view, i);
                    if (downloadThumbView != null) {
                        i = R$id.iv_divider_file_size;
                        ImageView imageView = (ImageView) fs8.a(view, i);
                        if (imageView != null) {
                            i = R$id.iv_media_check;
                            ImageView imageView2 = (ImageView) fs8.a(view, i);
                            if (imageView2 != null) {
                                i = R$id.iv_more;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) fs8.a(view, i);
                                if (appCompatImageView != null) {
                                    i = R$id.iv_spectrum_shadow;
                                    ImageView imageView3 = (ImageView) fs8.a(view, i);
                                    if (imageView3 != null) {
                                        i = R$id.iv_type;
                                        ImageView imageView4 = (ImageView) fs8.a(view, i);
                                        if (imageView4 != null) {
                                            i = R$id.tv_file_size;
                                            TextView textView = (TextView) fs8.a(view, i);
                                            if (textView != null) {
                                                i = R$id.tv_sub_title;
                                                TextView textView2 = (TextView) fs8.a(view, i);
                                                if (textView2 != null) {
                                                    i = R$id.tv_title;
                                                    TextView textView3 = (TextView) fs8.a(view, i);
                                                    if (textView3 != null) {
                                                        i = R$id.v_spectrum;
                                                        SpectrumView spectrumView = (SpectrumView) fs8.a(view, i);
                                                        if (spectrumView != null) {
                                                            return new ur3((ConstraintLayout) view, constraintLayout, constraintLayout2, a, group, downloadThumbView, imageView, imageView2, appCompatImageView, imageView3, imageView4, textView, textView2, textView3, spectrumView);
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
