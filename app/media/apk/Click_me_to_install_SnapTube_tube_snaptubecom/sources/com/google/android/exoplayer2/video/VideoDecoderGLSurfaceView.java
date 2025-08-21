package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import o.pm8;
import o.qm8;
/* loaded from: classes2.dex */
public class VideoDecoderGLSurfaceView extends GLSurfaceView {
    public final qm8 a;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public pm8 getVideoDecoderOutputBufferRenderer() {
        return this.a;
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        qm8 qm8Var = new qm8(this);
        this.a = qm8Var;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(qm8Var);
        setRenderMode(0);
    }
}
