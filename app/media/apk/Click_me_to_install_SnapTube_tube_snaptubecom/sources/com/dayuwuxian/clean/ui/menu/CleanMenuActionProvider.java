package com.dayuwuxian.clean.ui.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.menu.CleanMenuActionProvider;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i58;
import o.n4;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R?\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b\u0010\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/dayuwuxian/clean/ui/menu/CleanMenuActionProvider;", "Lo/n4;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "onCreateActionView", "()Landroid/view/View;", "Lo/dd8;", "d", "()V", "a", "Landroid/view/View;", "menuContainer", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "ivDot", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, c.a, "Lo/vu2;", "getMenuClickedListener", "()Lo/vu2;", "e", "(Lo/vu2;)V", "menuClickedListener", "", "Z", "()Z", "setShowDot", "(Z)V", "isShowDot", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCleanMenuActionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanMenuActionProvider.kt\ncom/dayuwuxian/clean/ui/menu/CleanMenuActionProvider\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,40:1\n262#2,2:41\n262#2,2:43\n*S KotlinDebug\n*F\n+ 1 CleanMenuActionProvider.kt\ncom/dayuwuxian/clean/ui/menu/CleanMenuActionProvider\n*L\n26#1:41,2\n36#1:43,2\n*E\n"})
/* loaded from: classes2.dex */
public class CleanMenuActionProvider extends n4 {
    public View a;
    public ImageView b;
    public vu2 c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanMenuActionProvider(@NotNull Context context) {
        super(context);
        cr3.f(context, "context");
        this.d = i58.j();
    }

    public static final void c(CleanMenuActionProvider cleanMenuActionProvider, View view) {
        cr3.f(cleanMenuActionProvider, "this$0");
        vu2 vu2Var = cleanMenuActionProvider.c;
        if (vu2Var != null) {
            cr3.e(view, "it");
            vu2Var.invoke(view);
        }
    }

    public final boolean b() {
        return this.d;
    }

    public final void d() {
        this.d = false;
        i58.l(false);
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void e(vu2 vu2Var) {
        this.c = vu2Var;
    }

    @Override // o.n4
    public View onCreateActionView() {
        int i;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.action_menu_clean, (ViewGroup) null);
        this.a = inflate.findViewById(R$id.iv_clean_menu);
        this.b = (ImageView) inflate.findViewById(R$id.iv_dot);
        View view = this.a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.yq0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CleanMenuActionProvider.c(CleanMenuActionProvider.this, view2);
                }
            });
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            if (this.d) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
        cr3.e(inflate, "actionView");
        return inflate;
    }
}
