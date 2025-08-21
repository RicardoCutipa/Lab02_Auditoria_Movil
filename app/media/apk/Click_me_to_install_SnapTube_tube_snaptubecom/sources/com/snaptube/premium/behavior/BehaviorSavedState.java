package com.snaptube.premium.behavior;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import com.snaptube.player_guide.c;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/snaptube/premium/behavior/BehaviorSavedState;", "Landroidx/customview/view/AbsSavedState;", "Landroid/os/Parcel;", "source", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V", "dest", "", "flags", "Lo/dd8;", "writeToParcel", "(Landroid/os/Parcel;I)V", c.a, "I", "getTotalOffsets$snaptube_classicNormalRelease", "()I", "setTotalOffsets$snaptube_classicNormalRelease", "(I)V", "totalOffsets", "d", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class BehaviorSavedState extends AbsSavedState {
    public int c;
    public static final b d = new b(null);
    @JvmField
    @NotNull
    public static final Parcelable.ClassLoaderCreator<BehaviorSavedState> CREATOR = new a();

    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.ClassLoaderCreator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public BehaviorSavedState createFromParcel(Parcel parcel) {
            cr3.f(parcel, "source");
            return new BehaviorSavedState(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public BehaviorSavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            cr3.f(parcel, "source");
            cr3.f(classLoader, "loader");
            return new BehaviorSavedState(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public BehaviorSavedState[] newArray(int i) {
            return new BehaviorSavedState[i];
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BehaviorSavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        cr3.f(parcel, "source");
        this.c = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        cr3.f(parcel, "dest");
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.c);
    }
}
