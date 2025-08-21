package com.snaptube.premium.share;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.List;
import o.g77;
import o.hj3;
/* loaded from: classes4.dex */
public class b {
    public static int a;
    public static int b;

    static {
        WindowManager windowManager = (WindowManager) PhoenixApplication.y().getSystemService("window");
        if (windowManager != null) {
            int width = windowManager.getDefaultDisplay().getWidth() / 2;
            b = width;
            a = (width / 16) * 9;
        }
    }

    public static void a(View view, g77 g77Var) {
        b(view, g77Var, null, null);
    }

    public static void b(View view, g77 g77Var, List list, TabLayout.d dVar) {
        boolean z;
        if (list != null && list.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.icon);
        TextView textView = (TextView) view.findViewById(R.id.title);
        TextView textView2 = (TextView) view.findViewById(R.id.meta_details);
        c(g77Var, imageView);
        if (!TextUtils.isEmpty(g77Var.b)) {
            if (g77Var.a == 4) {
                hj3.h(imageView, g77Var.b, R.color.bg_image_default, true);
            } else {
                hj3.g(imageView, g77Var.b, R.color.bg_image_default);
            }
        } else {
            int i = g77Var.c;
            if (i != -1) {
                hj3.e(imageView, i);
            } else if (!TextUtils.isEmpty(g77Var.d)) {
                if (g77Var.a == 2) {
                    hj3.k(imageView, g77Var.d, R.drawable.ic_movie_video_placeholder);
                } else {
                    hj3.i(imageView, g77Var.d, R.drawable.ic_movie_video_placeholder);
                }
            }
        }
        textView.setText(g77Var.e);
        if (TextUtils.isEmpty(g77Var.f)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(g77Var.f);
        }
        if (!z) {
            d(view, g77Var);
        }
    }

    public static void c(g77 g77Var, ImageView imageView) {
        if (a == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i = g77Var.a;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    layoutParams.width = b;
                    layoutParams.height = a;
                } else {
                    int i2 = a;
                    layoutParams.width = i2;
                    layoutParams.height = i2;
                }
            } else {
                int i3 = a;
                layoutParams.width = i3;
                layoutParams.height = i3;
            }
        } else {
            int i4 = a;
            layoutParams.width = i4 / 2;
            layoutParams.height = i4 / 2;
        }
        imageView.setLayoutParams(layoutParams);
    }

    public static void d(View view, g77 g77Var) {
        TextView textView = (TextView) view.findViewById(R.id.share_indicator_text);
        if (textView != null) {
            textView.setText(g77Var.g);
        }
    }
}
