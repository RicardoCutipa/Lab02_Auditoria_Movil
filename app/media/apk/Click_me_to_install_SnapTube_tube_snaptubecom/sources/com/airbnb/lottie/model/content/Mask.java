package com.airbnb.lottie.model.content;

import o.ii;
import o.ni;
/* loaded from: classes.dex */
public class Mask {
    public final MaskMode a;
    public final ni b;
    public final ii c;
    public final boolean d;

    /* loaded from: classes.dex */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, ni niVar, ii iiVar, boolean z) {
        this.a = maskMode;
        this.b = niVar;
        this.c = iiVar;
        this.d = z;
    }

    public MaskMode a() {
        return this.a;
    }

    public ni b() {
        return this.b;
    }

    public ii c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
