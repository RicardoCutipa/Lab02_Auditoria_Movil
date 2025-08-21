package com.snaptube.premium.views.playback;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.R;
import o.w92;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public class VideoPlaylistHeadPanel extends ConstraintLayout {
    public float A;
    public float B;
    public int[] C;
    public int[] D;
    public w92 z;

    public VideoPlaylistHeadPanel(@NonNull @NotNull Context context) {
        super(context);
        this.C = new int[2];
        this.D = new int[2];
    }

    public boolean m0(int i, int i2, int[] iArr, int[] iArr2) {
        if (this.z == null) {
            return false;
        }
        getLocationInWindow(iArr2);
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        this.z.b(null, null, this, i, i2, iArr, 0);
        getLocationInWindow(iArr2);
        iArr2[0] = iArr2[0] - i3;
        iArr2[1] = iArr2[1] - i4;
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public void n0(int i) {
        w92 p0 = p0(this);
        if (p0 != null && p0.a(null, this, this, this, i, 0)) {
            this.z = p0;
        }
    }

    public void o0(int i) {
        w92 w92Var = this.z;
        if (w92Var != null) {
            w92Var.c(null, null, this, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int[] iArr = this.C;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    m0((int) (this.A - x), (int) (this.B - y), iArr, this.D);
                    int[] iArr2 = this.D;
                    this.A = x - iArr2[0];
                    this.B = y - iArr2[1];
                }
            } else {
                o0(2);
            }
        } else {
            this.A = x;
            this.B = y;
            n0(2);
        }
        return super.onTouchEvent(motionEvent);
    }

    public w92 p0(View view) {
        if (this.z == null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                View findViewById = ((Activity) context).findViewById(R.id.animate_wrapper);
                if (findViewById instanceof w92) {
                    return (w92) findViewById;
                }
            }
        }
        return this.z;
    }

    public VideoPlaylistHeadPanel(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.C = new int[2];
        this.D = new int[2];
    }

    public VideoPlaylistHeadPanel(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.C = new int[2];
        this.D = new int[2];
    }
}
