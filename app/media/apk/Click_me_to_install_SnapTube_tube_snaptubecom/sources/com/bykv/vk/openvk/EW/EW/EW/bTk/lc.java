package com.bykv.vk.openvk.EW.EW.EW.bTk;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.EW.EW.EW.bTk.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import o.h02;
import o.ig9;
/* loaded from: classes.dex */
public class lc extends oA implements SurfaceHolder.Callback, a {
    public static final ArrayList c = new ArrayList();
    public WeakReference a;
    public ig9 b;

    public lc(Context context) {
        super(context);
        b();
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
        this.a = new WeakReference(h02Var);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator it2 = c.iterator();
        while (it2.hasNext()) {
            ig9 ig9Var = (ig9) it2.next();
            if (ig9Var != null && ig9Var.a() == null) {
                holder.removeCallback(ig9Var);
                it2.remove();
            }
        }
        holder.addCallback(this.b);
    }

    public final void b() {
        ig9 ig9Var = new ig9(this);
        this.b = ig9Var;
        c.add(ig9Var);
    }

    @Override // com.bykv.vk.openvk.EW.EW.EW.bTk.a
    public View getView() {
        return this;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setWindowVisibilityChangedListener(a.InterfaceC0073a interfaceC0073a) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        WeakReference weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((h02) this.a.get()).EW(surfaceHolder, i, i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((h02) this.a.get()).EW(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.a;
        if (weakReference != null && weakReference.get() != null) {
            ((h02) this.a.get()).NP(surfaceHolder);
        }
    }
}
