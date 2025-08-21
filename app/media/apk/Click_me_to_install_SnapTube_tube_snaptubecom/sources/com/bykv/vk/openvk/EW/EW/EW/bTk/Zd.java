package com.bykv.vk.openvk.EW.EW.EW.bTk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.EW.EW.EW.bTk.a;
import o.h02;
/* loaded from: classes.dex */
public class Zd extends TextureView implements TextureView.SurfaceTextureListener, a {
    public h02 a;

    public Zd(Context context) {
        this(context, null);
    }

    @Override // com.bykv.vk.openvk.EW.EW.EW.bTk.a
    public void EW(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // com.bykv.vk.openvk.EW.EW.EW.bTk.a
    public void a(h02 h02Var) {
        this.a = h02Var;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.vk.openvk.EW.EW.EW.bTk.a
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.EW.EW.EW.bTk.a
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        h02 h02Var = this.a;
        if (h02Var != null) {
            h02Var.EW(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h02 h02Var = this.a;
        if (h02Var != null) {
            return h02Var.EW(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(a.InterfaceC0073a interfaceC0073a) {
    }

    public Zd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
