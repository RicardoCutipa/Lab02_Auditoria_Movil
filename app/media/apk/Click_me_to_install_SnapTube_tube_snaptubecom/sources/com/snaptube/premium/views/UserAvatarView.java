package com.snaptube.premium.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.views.UserAvatarView;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.i14;
import o.ih3;
import o.ln;
import o.nf1;
import o.qr7;
import o.rb7;
import o.tg8;
import o.tu2;
import o.yh;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\nR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#¨\u0006("}, d2 = {"Lcom/snaptube/premium/views/UserAvatarView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lo/dd8;", "e", "()V", f.c, "onFinishInflate", "onAttachedToWindow", "onDetachedFromWindow", "Lo/ih3;", "a", "Lo/i14;", "getUserManager", "()Lo/ih3;", "userManager", "Lo/qr7;", "b", "Lo/qr7;", "subscription", "", c.a, "I", "defaultAvatar", "", "d", "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "setFrom", "(Ljava/lang/String;)V", "from", "getLoginFrom", "setLoginFrom", "loginFrom", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class UserAvatarView extends AppCompatImageView {
    public final i14 a;
    public qr7 b;
    public final int c;
    public String d;
    public String e;

    /* loaded from: classes4.dex */
    public static final class a extends rb7 {
        public a() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            UserAvatarView.this.e();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UserAvatarView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (getUserManager().b()) {
            f();
        } else {
            setImageDrawable(ln.b(getContext(), this.c));
        }
    }

    private final void f() {
        ih3.b c = getUserManager().c();
        ImageLoaderWrapper.c().b(getContext()).d(true).j(R.drawable.svg_icon_default_avatar).o((c == null || (r0 = c.c()) == null) ? "" : "").g(this);
    }

    public static final void g(View view) {
    }

    private final ih3 getUserManager() {
        return (ih3) this.a.getValue();
    }

    @Nullable
    public final String getFrom() {
        return this.d;
    }

    @Nullable
    public final String getLoginFrom() {
        return this.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = RxBus.d().c(6, 7).W(yh.c()).v0(new a());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qr7 qr7Var = this.b;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        e();
        setOnClickListener(new View.OnClickListener() { // from class: o.rg8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserAvatarView.g(view);
            }
        });
    }

    public final void setFrom(@Nullable String str) {
        this.d = str;
    }

    public final void setLoginFrom(@Nullable String str) {
        this.e = str;
    }

    public /* synthetic */ UserAvatarView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public UserAvatarView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.snaptube.premium.views.UserAvatarView$userManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ih3 invoke() {
                return tg8.a(context);
            }
        });
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.UserAvatarView);
        cr3.e(obtainStyledAttributes, "context.obtainStyledAttr…styleable.UserAvatarView)");
        this.c = obtainStyledAttributes.getResourceId(0, R.drawable.svg_icon_default_avatar);
        obtainStyledAttributes.recycle();
    }
}
