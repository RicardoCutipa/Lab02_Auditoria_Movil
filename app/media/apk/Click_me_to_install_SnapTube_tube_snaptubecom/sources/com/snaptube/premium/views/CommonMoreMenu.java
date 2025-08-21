package com.snaptube.premium.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.views.CommonMoreMenu;
import com.snaptube.premium.views.a;
import com.wandoujia.base.view.EventListPopupWindow;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.ik3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, d2 = {"Lcom/snaptube/premium/views/CommonMoreMenu;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "resId", TtmlNode.ATTR_TTS_COLOR, "Lo/dd8;", "setMenuIcon", "(II)V", "e", "()V", "Landroid/widget/AdapterView$OnItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnItemClickListener", "(Landroid/widget/AdapterView$OnItemClickListener;)V", "", "Lcom/snaptube/premium/views/a$c;", "a", "Ljava/util/List;", "menuItems", "b", "Landroid/widget/AdapterView$OnItemClickListener;", "itemClickListener", "Lcom/wandoujia/base/view/EventListPopupWindow;", c.a, "Lcom/wandoujia/base/view/EventListPopupWindow;", "popupMenu", "d", "internalClickListener", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CommonMoreMenu extends FrameLayout {
    public final List a;
    public AdapterView.OnItemClickListener b;
    public EventListPopupWindow c;
    public final AdapterView.OnItemClickListener d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonMoreMenu(@NotNull Context context) {
        this(context, null, 0, 6, null);
        cr3.f(context, "context");
    }

    public static final void c(CommonMoreMenu commonMoreMenu, View view) {
        cr3.f(commonMoreMenu, "this$0");
        commonMoreMenu.e();
    }

    public static final void d(CommonMoreMenu commonMoreMenu, AdapterView adapterView, View view, int i, long j) {
        cr3.f(commonMoreMenu, "this$0");
        AdapterView.OnItemClickListener onItemClickListener = commonMoreMenu.b;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i, j);
        }
        EventListPopupWindow eventListPopupWindow = commonMoreMenu.c;
        if (eventListPopupWindow != null) {
            eventListPopupWindow.dismiss();
        }
    }

    public final void e() {
        a.C0442a c0442a = a.a;
        Context context = getContext();
        cr3.e(context, "context");
        EventListPopupWindow a = c0442a.a(context, this.a);
        a.t0(this.d);
        a.k0(this);
        a.a();
        this.c = a;
    }

    public final void setMenuIcon(@DrawableRes int i, @ColorRes int i2) {
        View findViewById = findViewById(R.id.menu_icon);
        cr3.e(findViewById, "findViewById<ImageView>(R.id.menu_icon)");
        ik3.b((ImageView) findViewById, i, i2);
    }

    public final void setOnItemClickListener(@NotNull AdapterView.OnItemClickListener onItemClickListener) {
        cr3.f(onItemClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b = onItemClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonMoreMenu(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        cr3.f(context, "context");
    }

    public /* synthetic */ CommonMoreMenu(Context context, AttributeSet attributeSet, int i, int i2, nf1 nf1Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommonMoreMenu(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        this.a = new LinkedList();
        this.d = new AdapterView.OnItemClickListener() { // from class: o.lw0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                CommonMoreMenu.d(CommonMoreMenu.this, adapterView, view, i2, j);
            }
        };
        View.inflate(context, R.layout.menu_common_more, this);
        setOnClickListener(new View.OnClickListener() { // from class: o.mw0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommonMoreMenu.c(CommonMoreMenu.this, view);
            }
        });
    }
}
