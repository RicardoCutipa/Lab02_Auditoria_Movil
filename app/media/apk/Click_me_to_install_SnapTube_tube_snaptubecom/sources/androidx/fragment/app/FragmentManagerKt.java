package androidx.fragment.app;

import kotlin.Deprecated;
import kotlin.Metadata;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a:\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a:\u0010\n\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001aD\u0010\f\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "allowStateLoss", "Lkotlin/Function1;", "Landroidx/fragment/app/FragmentTransaction;", "Lo/dd8;", "Lkotlin/ExtensionFunctionType;", "body", "commit", "(Landroidx/fragment/app/FragmentManager;ZLo/vu2;)V", "commitNow", "now", "transaction", "(Landroidx/fragment/app/FragmentManager;ZZLo/vu2;)V", "fragment-ktx_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class FragmentManagerKt {
    public static final void commit(@NotNull FragmentManager fragmentManager, boolean z, @NotNull vu2 vu2Var) {
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static /* synthetic */ void commit$default(FragmentManager fragmentManager, boolean z, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static final void commitNow(@NotNull FragmentManager fragmentManager, boolean z, @NotNull vu2 vu2Var) {
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitNowAllowingStateLoss();
        } else {
            beginTransaction.commitNow();
        }
    }

    public static /* synthetic */ void commitNow$default(FragmentManager fragmentManager, boolean z, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitNowAllowingStateLoss();
        } else {
            beginTransaction.commitNow();
        }
    }

    @Deprecated(message = "Use commit { .. } or commitNow { .. } extensions")
    public static final void transaction(@NotNull FragmentManager fragmentManager, boolean z, boolean z2, @NotNull vu2 vu2Var) {
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            if (z2) {
                beginTransaction.commitNowAllowingStateLoss();
            } else {
                beginTransaction.commitNow();
            }
        } else if (z2) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static /* synthetic */ void transaction$default(FragmentManager fragmentManager, boolean z, boolean z2, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        cr3.f(fragmentManager, "<this>");
        cr3.f(vu2Var, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        cr3.e(beginTransaction, "beginTransaction()");
        vu2Var.invoke(beginTransaction);
        if (z) {
            if (z2) {
                beginTransaction.commitNowAllowingStateLoss();
            } else {
                beginTransaction.commitNow();
            }
        } else if (z2) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }
}
