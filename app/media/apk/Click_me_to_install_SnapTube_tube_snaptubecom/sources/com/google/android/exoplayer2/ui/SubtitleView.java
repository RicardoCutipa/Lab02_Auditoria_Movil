package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import java.util.ArrayList;
import java.util.List;
import o.ni8;
import o.ns7;
import o.zz7;
/* loaded from: classes2.dex */
public final class SubtitleView extends View implements zz7 {
    public final List a;
    public List b;
    public int c;
    public float d;
    public boolean e;
    public boolean f;
    public CaptionStyleCompat g;
    public float h;

    public SubtitleView(Context context) {
        this(context, null);
    }

    private void d(int i, float f) {
        if (this.c == i && this.d == f) {
            return;
        }
        this.c = i;
        this.d = f;
        invalidate();
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        return CaptionStyleCompat.a(((CaptioningManager) getContext().getSystemService("captioning")).getUserStyle());
    }

    public final boolean a() {
        return ((CaptioningManager) getContext().getSystemService("captioning")).isEnabled();
    }

    public final float b(Cue cue, int i, int i2) {
        int i3 = cue.m;
        if (i3 != Integer.MIN_VALUE) {
            float f = cue.n;
            if (f != -3.4028235E38f) {
                return Math.max(c(i3, f, i, i2), 0.0f);
            }
        }
        return 0.0f;
    }

    public final float c(int i, float f, int i2, int i3) {
        float f2;
        if (i == 0) {
            f2 = i3;
        } else if (i != 1) {
            if (i != 2) {
                return -3.4028235E38f;
            }
            return f;
        } else {
            f2 = i2;
        }
        return f * f2;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.b;
        if (list != null && !list.isEmpty()) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int paddingBottom = height - getPaddingBottom();
            if (paddingBottom > paddingTop && width > paddingLeft) {
                int i = paddingBottom - paddingTop;
                float c = c(this.c, this.d, height, i);
                if (c <= 0.0f) {
                    return;
                }
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    Cue cue = (Cue) list.get(i2);
                    int i3 = paddingBottom;
                    int i4 = width;
                    ((ns7) this.a.get(i2)).b(cue, this.e, this.f, this.g, c, b(cue, height, i), this.h, canvas, paddingLeft, paddingTop, i4, i3);
                    i2++;
                    size = size;
                    i = i;
                    paddingBottom = i3;
                    width = i4;
                    paddingTop = paddingTop;
                    paddingLeft = paddingLeft;
                }
            }
        }
    }

    @Override // o.zz7
    public void onCues(List list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        if (this.e == z && this.f == z) {
            return;
        }
        this.e = z;
        this.f = z;
        invalidate();
    }

    public void setBottomPaddingFraction(float f) {
        if (this.h == f) {
            return;
        }
        this.h = f;
        invalidate();
    }

    public void setCues(@Nullable List<Cue> list) {
        int size;
        if (this.b == list) {
            return;
        }
        this.b = list;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        while (this.a.size() < size) {
            this.a.add(new ns7(getContext()));
        }
        invalidate();
    }

    public void setFixedTextSize(int i, float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        d(2, TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    public void setFractionalTextSize(float f) {
        setFractionalTextSize(f, false);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat) {
        if (this.g == captionStyleCompat) {
            return;
        }
        this.g = captionStyleCompat;
        invalidate();
    }

    public void setUserDefaultStyle() {
        CaptionStyleCompat captionStyleCompat;
        if (ni8.a >= 19 && a() && !isInEditMode()) {
            captionStyleCompat = getUserCaptionStyleV19();
        } else {
            captionStyleCompat = CaptionStyleCompat.g;
        }
        setStyle(captionStyleCompat);
    }

    public void setUserDefaultTextSize() {
        float f;
        if (ni8.a >= 19 && !isInEditMode()) {
            f = getUserCaptionFontScaleV19();
        } else {
            f = 1.0f;
        }
        setFractionalTextSize(f * 0.0533f);
    }

    public SubtitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.c = 0;
        this.d = 0.0533f;
        this.e = true;
        this.f = true;
        this.g = CaptionStyleCompat.g;
        this.h = 0.08f;
    }

    public void setFractionalTextSize(float f, boolean z) {
        d(z ? 1 : 0, f);
    }
}
