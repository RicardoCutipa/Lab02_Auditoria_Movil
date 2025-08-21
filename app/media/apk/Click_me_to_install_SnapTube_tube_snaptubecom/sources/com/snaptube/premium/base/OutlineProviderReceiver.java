package com.snaptube.premium.base;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.b;
import o.cr3;
import o.i14;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class OutlineProviderReceiver {
    public static final a a = new a(null);
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.base.OutlineProviderReceiver$Companion$sCardOutlineProvider$2

        /* loaded from: classes4.dex */
        public static final class a extends ViewOutlineProvider {
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(outline, "outline");
                Drawable background = view.getBackground();
                if (background != null) {
                    background.getOutline(outline);
                    outline.setAlpha(0.4f);
                    return;
                }
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
            }
        }

        @Override // o.tu2
        @NotNull
        public final a invoke() {
            return new a();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ViewOutlineProvider a() {
            return (ViewOutlineProvider) OutlineProviderReceiver.b.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
