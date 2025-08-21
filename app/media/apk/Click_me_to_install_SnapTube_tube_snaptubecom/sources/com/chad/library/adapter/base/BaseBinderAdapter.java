package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001>B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JM\u0010\u000f\u001a\u00020\u0000\"\b\b\u0000\u0010\b*\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JU\u0010\u000f\u001a\u00020\u0000\"\b\b\u0000\u0010\b*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t2\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0013J@\u0010\u000f\u001a\u00020\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u00022\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0014JH\u0010\u000f\u001a\u00020\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0010\u0010\f\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0014¢\u0006\u0004\b\u001e\u0010\"J#\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010-J\u0017\u00100\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\u00112\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0004¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u0003H\u0014¢\u0006\u0004\b4\u0010-J\u001f\u00105\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0011H\u0014¢\u0006\u0004\b5\u0010+RH\u00108\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r06j\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R8\u0010:\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u001106j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0011`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R$\u0010<\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Landroidx/recyclerview/widget/BaseViewHolder;", "", "list", "<init>", "(Ljava/util/List;)V", "T", "Ljava/lang/Class;", "clazz", "Lcom/chad/library/adapter/base/binder/BaseItemBinder;", "baseItemBinder", "Landroidx/recyclerview/widget/g$f;", "callback", "addItemBinder", "(Ljava/lang/Class;Lcom/chad/library/adapter/base/binder/BaseItemBinder;Landroidx/recyclerview/widget/g$f;)Lcom/chad/library/adapter/base/BaseBinderAdapter;", "", "itemType", "(ILjava/lang/Class;Lcom/chad/library/adapter/base/binder/BaseItemBinder;Landroidx/recyclerview/widget/g$f;)Lcom/chad/library/adapter/base/BaseBinderAdapter;", "(Lcom/chad/library/adapter/base/binder/BaseItemBinder;Landroidx/recyclerview/widget/g$f;)Lcom/chad/library/adapter/base/BaseBinderAdapter;", "(ILcom/chad/library/adapter/base/binder/BaseItemBinder;Landroidx/recyclerview/widget/g$f;)Lcom/chad/library/adapter/base/BaseBinderAdapter;", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateDefViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/BaseViewHolder;", "holder", "item", "Lo/dd8;", "convert", "(Landroidx/recyclerview/widget/BaseViewHolder;Ljava/lang/Object;)V", "", "payloads", "(Landroidx/recyclerview/widget/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getItemBinder", "(I)Lcom/chad/library/adapter/base/binder/BaseItemBinder;", "getItemBinderOrNull", "position", "getDefItemViewType", "(I)I", "viewHolder", "bindViewClickListener", "(Landroidx/recyclerview/widget/BaseViewHolder;I)V", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/BaseViewHolder;)V", "onViewDetachedFromWindow", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/BaseViewHolder;)Z", "findViewType", "(Ljava/lang/Class;)I", "bindClick", "bindChildClick", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "classDiffMap", "Ljava/util/HashMap;", "mTypeMap", "Landroid/util/SparseArray;", "mBinderArray", "Landroid/util/SparseArray;", "ItemCallback", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseBinderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBinderAdapter.kt\ncom/chad/library/adapter/base/BaseBinderAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1#2:252\n1855#3,2:253\n1855#3,2:255\n*S KotlinDebug\n*F\n+ 1 BaseBinderAdapter.kt\ncom/chad/library/adapter/base/BaseBinderAdapter\n*L\n179#1:253,2\n198#1:255,2\n*E\n"})
/* loaded from: classes2.dex */
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {
    @NotNull
    private final HashMap<Class<?>, g.f> classDiffMap;
    @NotNull
    private final SparseArray<BaseItemBinder<Object, ?>> mBinderArray;
    @NotNull
    private final HashMap<Class<?>, Integer> mTypeMap;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter$ItemCallback;", "Landroidx/recyclerview/widget/g$f;", "", "<init>", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "oldItem", "newItem", "", "areItemsTheSame", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "areContentsTheSame", "getChangePayload", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com.github.CymChad.brvah"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes2.dex */
    public final class ItemCallback extends g.f {
        public ItemCallback() {
        }

        @Override // androidx.recyclerview.widget.g.f
        @SuppressLint({"DiffUtilEquals"})
        public boolean areContentsTheSame(@NotNull Object obj, @NotNull Object obj2) {
            g.f fVar;
            cr3.f(obj, "oldItem");
            cr3.f(obj2, "newItem");
            if (cr3.a(obj.getClass(), obj2.getClass()) && (fVar = (g.f) BaseBinderAdapter.this.classDiffMap.get(obj.getClass())) != null) {
                return fVar.areContentsTheSame(obj, obj2);
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.g.f
        public boolean areItemsTheSame(@NotNull Object obj, @NotNull Object obj2) {
            g.f fVar;
            cr3.f(obj, "oldItem");
            cr3.f(obj2, "newItem");
            if (cr3.a(obj.getClass(), obj2.getClass()) && (fVar = (g.f) BaseBinderAdapter.this.classDiffMap.get(obj.getClass())) != null) {
                return fVar.areItemsTheSame(obj, obj2);
            }
            return cr3.a(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.g.f
        @Nullable
        public Object getChangePayload(@NotNull Object obj, @NotNull Object obj2) {
            g.f fVar;
            cr3.f(obj, "oldItem");
            cr3.f(obj2, "newItem");
            if (!cr3.a(obj.getClass(), obj2.getClass()) || (fVar = (g.f) BaseBinderAdapter.this.classDiffMap.get(obj.getClass())) == null) {
                return null;
            }
            return fVar.getChangePayload(obj, obj2);
        }
    }

    public BaseBinderAdapter() {
        this(null, 1, null);
    }

    public static /* synthetic */ BaseBinderAdapter addItemBinder$default(BaseBinderAdapter baseBinderAdapter, Class cls, BaseItemBinder baseItemBinder, g.f fVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                fVar = null;
            }
            return baseBinderAdapter.addItemBinder(cls, baseItemBinder, fVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindChildClick$lambda$11$lambda$10$lambda$9(BaseViewHolder baseViewHolder, BaseBinderAdapter baseBinderAdapter, BaseItemBinder baseItemBinder, View view) {
        cr3.f(baseViewHolder, "$viewHolder");
        cr3.f(baseBinderAdapter, "this$0");
        cr3.f(baseItemBinder, "$provider");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return false;
        }
        int headerLayoutCount = adapterPosition - baseBinderAdapter.getHeaderLayoutCount();
        cr3.e(view, "v");
        return baseItemBinder.onChildLongClick(baseViewHolder, view, baseBinderAdapter.getData().get(headerLayoutCount), headerLayoutCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindChildClick$lambda$8$lambda$7$lambda$6(BaseViewHolder baseViewHolder, BaseBinderAdapter baseBinderAdapter, BaseItemBinder baseItemBinder, View view) {
        cr3.f(baseViewHolder, "$viewHolder");
        cr3.f(baseBinderAdapter, "this$0");
        cr3.f(baseItemBinder, "$provider");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return;
        }
        int headerLayoutCount = adapterPosition - baseBinderAdapter.getHeaderLayoutCount();
        cr3.e(view, "v");
        baseItemBinder.onChildClick(baseViewHolder, view, baseBinderAdapter.getData().get(headerLayoutCount), headerLayoutCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindClick$lambda$4(BaseViewHolder baseViewHolder, BaseBinderAdapter baseBinderAdapter, View view) {
        cr3.f(baseViewHolder, "$viewHolder");
        cr3.f(baseBinderAdapter, "this$0");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return;
        }
        int headerLayoutCount = adapterPosition - baseBinderAdapter.getHeaderLayoutCount();
        BaseItemBinder<Object, BaseViewHolder> itemBinder = baseBinderAdapter.getItemBinder(baseViewHolder.getItemViewType());
        cr3.e(view, "it");
        itemBinder.onClick(baseViewHolder, view, baseBinderAdapter.getData().get(headerLayoutCount), headerLayoutCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindClick$lambda$5(BaseViewHolder baseViewHolder, BaseBinderAdapter baseBinderAdapter, View view) {
        cr3.f(baseViewHolder, "$viewHolder");
        cr3.f(baseBinderAdapter, "this$0");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition == -1) {
            return false;
        }
        int headerLayoutCount = adapterPosition - baseBinderAdapter.getHeaderLayoutCount();
        BaseItemBinder<Object, BaseViewHolder> itemBinder = baseBinderAdapter.getItemBinder(baseViewHolder.getItemViewType());
        cr3.e(view, "it");
        return itemBinder.onLongClick(baseViewHolder, view, baseBinderAdapter.getData().get(headerLayoutCount), headerLayoutCount);
    }

    @JvmOverloads
    @NotNull
    public final <T> BaseBinderAdapter addItemBinder(int i, @NotNull Class<? extends T> cls, @NotNull BaseItemBinder<T, ?> baseItemBinder) {
        cr3.f(cls, "clazz");
        cr3.f(baseItemBinder, "baseItemBinder");
        return addItemBinder$default(this, i, cls, baseItemBinder, null, 8, null);
    }

    public void bindChildClick(@NotNull final BaseViewHolder baseViewHolder, int i) {
        cr3.f(baseViewHolder, "viewHolder");
        if (getOnItemChildClickListener() == null) {
            final BaseItemBinder<Object, BaseViewHolder> itemBinder = getItemBinder(i);
            for (Number number : itemBinder.getChildClickViewIds()) {
                View findViewById = baseViewHolder.itemView.findViewById(number.intValue());
                if (findViewById != null) {
                    cr3.e(findViewById, "findViewById<View>(id)");
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.u10
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BaseBinderAdapter.bindChildClick$lambda$8$lambda$7$lambda$6(BaseViewHolder.this, this, itemBinder, view);
                        }
                    });
                }
            }
        }
        if (getOnItemChildLongClickListener() == null) {
            final BaseItemBinder<Object, BaseViewHolder> itemBinder2 = getItemBinder(i);
            for (Number number2 : itemBinder2.getChildLongClickViewIds()) {
                View findViewById2 = baseViewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    cr3.e(findViewById2, "findViewById<View>(id)");
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.v10
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            boolean bindChildClick$lambda$11$lambda$10$lambda$9;
                            bindChildClick$lambda$11$lambda$10$lambda$9 = BaseBinderAdapter.bindChildClick$lambda$11$lambda$10$lambda$9(BaseViewHolder.this, this, itemBinder2, view);
                            return bindChildClick$lambda$11$lambda$10$lambda$9;
                        }
                    });
                }
            }
        }
    }

    public void bindClick(@NotNull final BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "viewHolder");
        if (getOnItemClickListener() == null) {
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.s10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseBinderAdapter.bindClick$lambda$4(BaseViewHolder.this, this, view);
                }
            });
        }
        if (getOnItemLongClickListener() == null) {
            baseViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.t10
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean bindClick$lambda$5;
                    bindClick$lambda$5 = BaseBinderAdapter.bindClick$lambda$5(BaseViewHolder.this, this, view);
                    return bindClick$lambda$5;
                }
            });
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void bindViewClickListener(@NotNull BaseViewHolder baseViewHolder, int i) {
        cr3.f(baseViewHolder, "viewHolder");
        super.bindViewClickListener(baseViewHolder, i);
        bindClick(baseViewHolder);
        bindChildClick(baseViewHolder, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder baseViewHolder, @NotNull Object obj) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(obj, "item");
        getItemBinder(baseViewHolder.getItemViewType()).convert(baseViewHolder, obj);
    }

    public final int findViewType(@NotNull Class<?> cls) {
        cr3.f(cls, "clazz");
        Integer num = this.mTypeMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + cls + " Not Find!").toString());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        return findViewType(getData().get(i).getClass());
    }

    @NotNull
    public BaseItemBinder<Object, BaseViewHolder> getItemBinder(int i) {
        BaseItemBinder baseItemBinder = this.mBinderArray.get(i);
        if (baseItemBinder != null) {
            return baseItemBinder;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @Nullable
    public BaseItemBinder<Object, BaseViewHolder> getItemBinderOrNull(int i) {
        BaseItemBinder baseItemBinder = this.mBinderArray.get(i);
        if (baseItemBinder == null) {
            return null;
        }
        return baseItemBinder;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    public BaseViewHolder onCreateDefViewHolder(@NotNull ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        BaseItemBinder<Object, BaseViewHolder> itemBinder = getItemBinder(i);
        itemBinder.set_context$com_github_CymChad_brvah(getContext());
        return itemBinder.onCreateViewHolder(viewGroup, i);
    }

    public BaseBinderAdapter(@Nullable List<Object> list) {
        super(0, list);
        this.classDiffMap = new HashMap<>();
        this.mTypeMap = new HashMap<>();
        this.mBinderArray = new SparseArray<>();
        setDiffCallback(new ItemCallback());
    }

    public static /* synthetic */ BaseBinderAdapter addItemBinder$default(BaseBinderAdapter baseBinderAdapter, int i, Class cls, BaseItemBinder baseItemBinder, g.f fVar, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 8) != 0) {
                fVar = null;
            }
            return baseBinderAdapter.addItemBinder(i, cls, baseItemBinder, fVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    @JvmOverloads
    @NotNull
    public final <T> BaseBinderAdapter addItemBinder(@NotNull Class<? extends T> cls, @NotNull BaseItemBinder<T, ?> baseItemBinder) {
        cr3.f(cls, "clazz");
        cr3.f(baseItemBinder, "baseItemBinder");
        return addItemBinder$default(this, cls, baseItemBinder, (g.f) null, 4, (Object) null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder baseViewHolder, @NotNull Object obj, @NotNull List<? extends Object> list) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(obj, "item");
        cr3.f(list, "payloads");
        getItemBinder(baseViewHolder.getItemViewType()).convert(baseViewHolder, obj, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NotNull BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "holder");
        BaseItemBinder<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            return itemBinderOrNull.onFailedToRecycleView(baseViewHolder);
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "holder");
        super.onViewAttachedToWindow((BaseBinderAdapter) baseViewHolder);
        BaseItemBinder<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            itemBinderOrNull.onViewAttachedToWindow(baseViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "holder");
        super.onViewDetachedFromWindow((RecyclerView.a0) baseViewHolder);
        BaseItemBinder<Object, BaseViewHolder> itemBinderOrNull = getItemBinderOrNull(baseViewHolder.getItemViewType());
        if (itemBinderOrNull != null) {
            itemBinderOrNull.onViewDetachedFromWindow(baseViewHolder);
        }
    }

    public static /* synthetic */ BaseBinderAdapter addItemBinder$default(BaseBinderAdapter baseBinderAdapter, BaseItemBinder baseItemBinder, g.f fVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                fVar = null;
            }
            cr3.f(baseItemBinder, "baseItemBinder");
            cr3.l(4, "T");
            baseBinderAdapter.addItemBinder(Object.class, baseItemBinder, fVar);
            return baseBinderAdapter;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    @JvmOverloads
    @NotNull
    public final <T> BaseBinderAdapter addItemBinder(@NotNull Class<? extends T> cls, @NotNull BaseItemBinder<T, ?> baseItemBinder, @Nullable g.f fVar) {
        cr3.f(cls, "clazz");
        cr3.f(baseItemBinder, "baseItemBinder");
        addItemBinder(this.mTypeMap.size() + 1, cls, baseItemBinder, fVar);
        return this;
    }

    @JvmOverloads
    @NotNull
    public final <T> BaseBinderAdapter addItemBinder(int i, @NotNull Class<? extends T> cls, @NotNull BaseItemBinder<T, ?> baseItemBinder, @Nullable g.f fVar) {
        cr3.f(cls, "clazz");
        cr3.f(baseItemBinder, "baseItemBinder");
        this.mTypeMap.put(cls, Integer.valueOf(i));
        this.mBinderArray.append(i, baseItemBinder);
        baseItemBinder.set_adapter$com_github_CymChad_brvah(this);
        if (fVar != null) {
            this.classDiffMap.put(cls, fVar);
        }
        return this;
    }

    public static /* synthetic */ BaseBinderAdapter addItemBinder$default(BaseBinderAdapter baseBinderAdapter, int i, BaseItemBinder baseItemBinder, g.f fVar, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                fVar = null;
            }
            cr3.f(baseItemBinder, "baseItemBinder");
            cr3.l(4, "T");
            baseBinderAdapter.addItemBinder(i, Object.class, baseItemBinder, fVar);
            return baseBinderAdapter;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    public /* synthetic */ BaseBinderAdapter(List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : list);
    }

    public final /* synthetic */ <T> BaseBinderAdapter addItemBinder(BaseItemBinder<T, ?> baseItemBinder, g.f fVar) {
        cr3.f(baseItemBinder, "baseItemBinder");
        cr3.l(4, "T");
        addItemBinder(Object.class, baseItemBinder, fVar);
        return this;
    }

    public final /* synthetic */ <T> BaseBinderAdapter addItemBinder(int i, BaseItemBinder<T, ?> baseItemBinder, g.f fVar) {
        cr3.f(baseItemBinder, "baseItemBinder");
        cr3.l(4, "T");
        addItemBinder(i, Object.class, baseItemBinder, fVar);
        return this;
    }
}
