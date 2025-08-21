package com.dayuwuxian.clean.guide.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.guide.view.WindowSettingsGuideView;
import com.dayuwuxian.clean.guide.view.c;
import kotlin.Metadata;
import o.cr3;
import o.ds8;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes2.dex */
public abstract class WindowSettingsGuideView implements c {
    public final Context a;
    public final String b;
    public final int c;
    public final Bundle d;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/dayuwuxian/clean/guide/view/WindowSettingsGuideView$DispatchBackFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dispatchKeyEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class DispatchBackFrameLayout extends FrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DispatchBackFrameLayout(@NotNull Context context) {
            super(context);
            cr3.f(context, "context");
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                getContext().sendBroadcast(new Intent("com.snaptube.premium.ACTION.DISMISS_SETTINGS_GUIDE"));
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (motionEvent != null && motionEvent.getAction() == 4) {
                getContext().sendBroadcast(new Intent("com.snaptube.premium.ACTION.DISMISS_SETTINGS_GUIDE"));
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    public WindowSettingsGuideView(Context context, String str, int i, Bundle bundle) {
        cr3.f(context, "context");
        cr3.f(str, "title");
        this.a = context;
        this.b = str;
        this.c = i;
        this.d = bundle;
    }

    public static final void f(WindowSettingsGuideView windowSettingsGuideView, View view) {
        cr3.f(windowSettingsGuideView, "this$0");
        windowSettingsGuideView.a.sendBroadcast(new Intent("com.snaptube.premium.ACTION.DISMISS_SETTINGS_GUIDE"));
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean b() {
        return c.a.a(this);
    }

    public final Context d() {
        return this.a;
    }

    public final View e() {
        View inflate = LayoutInflater.from(this.a).inflate(this.c, new DispatchBackFrameLayout(this.a));
        ((TextView) inflate.findViewById(R$id.tv_guide_permission_title)).setText(this.b);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.iv_float_guide_close);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.j49
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WindowSettingsGuideView.f(WindowSettingsGuideView.this, view);
                }
            });
        }
        Bundle bundle = this.d;
        if (bundle != null) {
            ds8.b bVar = ds8.a;
            cr3.e(inflate, "contentView");
            bVar.a(inflate, bundle);
        }
        cr3.e(inflate, "contentView");
        return inflate;
    }
}
