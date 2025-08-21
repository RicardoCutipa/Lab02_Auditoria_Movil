package com.snaptube.exoplayer.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import com.snaptube.exoplayer.R$styleable;
import kotlin.Metadata;
import kotlin.b;
import o.cr3;
import o.gs8;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u000e\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/snaptube/exoplayer/view/BrightnessVolumeProgressView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", NotificationCompat.CATEGORY_PROGRESS, "Lo/dd8;", "setProgress", "(I)V", "iconRes", "setIcon", "Landroid/graphics/drawable/Drawable;", "icon", "(Landroid/graphics/drawable/Drawable;)V", "Lo/gs8;", "a", "Lo/i14;", "getBinding", "()Lo/gs8;", "binding", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class BrightnessVolumeProgressView extends LinearLayout {
    public final i14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessVolumeProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.exoplayer.view.BrightnessVolumeProgressView$binding$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final gs8 invoke() {
                return gs8.a(BrightnessVolumeProgressView.this);
            }
        });
        gs8.b(LayoutInflater.from(context), this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BrightnessVolumeProgressView);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.BrightnessVolumeProgressView_android_icon);
        if (drawable != null) {
            cr3.e(drawable, "icon");
            setIcon(drawable);
        }
        setProgress(obtainStyledAttributes.getInt(R$styleable.BrightnessVolumeProgressView_android_progress, 0));
        obtainStyledAttributes.recycle();
    }

    private final gs8 getBinding() {
        return (gs8) this.a.getValue();
    }

    public final void setIcon(int i) {
        getBinding().b.setImageResource(i);
    }

    public final void setProgress(int i) {
        getBinding().c.setProgress(i);
    }

    public final void setIcon(@NotNull Drawable drawable) {
        cr3.f(drawable, "icon");
        getBinding().b.setImageDrawable(drawable);
    }
}
