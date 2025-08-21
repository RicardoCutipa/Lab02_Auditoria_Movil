package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$deleteItemByList$1", f = "PhotoScanViewModel.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$deleteItemByList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,754:1\n1477#2:755\n1502#2,3:756\n1505#2,3:766\n372#3,7:759\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$deleteItemByList$1\n*L\n382#1:755\n382#1:756,3\n382#1:766,3\n382#1:759,7\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$deleteItemByList$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<PhotoInfo> $deletedList;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$deleteItemByList$1(PhotoScanViewModel photoScanViewModel, List<PhotoInfo> list, Continuation<? super PhotoScanViewModel$deleteItemByList$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$deletedList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$deleteItemByList$1(this.this$0, this.$deletedList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        List list2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            list = this.this$0.r;
            list.clear();
            List<PhotoInfo> list3 = this.$deletedList;
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list3) {
                String parentTag = ((PhotoInfo) obj2).getParentTag();
                Object obj3 = linkedHashMap.get(parentTag);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    linkedHashMap.put(parentTag, obj3);
                }
                ((List) obj3).add(obj2);
            }
            ArrayList arrayList = new ArrayList();
            for (final PhotoHeader photoHeader : (List) this.this$0.f.getValue()) {
                PhotoHeader copyValue = photoHeader.copyValue();
                PhotoHeader copyValueWithPhotoInfo = photoHeader.copyValueWithPhotoInfo();
                tu2 tu2Var = new tu2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$deleteItemByList$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @NotNull
                    public final Boolean invoke() {
                        Object obj4;
                        Set<String> keySet = linkedHashMap.keySet();
                        PhotoHeader photoHeader2 = photoHeader;
                        Iterator<T> it2 = keySet.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj4 = null;
                                break;
                            }
                            obj4 = it2.next();
                            if (cr3.a((String) obj4, photoHeader2.getTag())) {
                                break;
                            }
                        }
                        return Boolean.valueOf(obj4 != null);
                    }
                };
                final List<PhotoInfo> list4 = this.$deletedList;
                copyValue.deleteChild(tu2Var, new vu2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$deleteItemByList$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    @NotNull
                    public final Boolean invoke(@NotNull PhotoInfo photoInfo) {
                        cr3.f(photoInfo, "info");
                        Iterator<PhotoInfo> it2 = list4.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i2 = -1;
                                break;
                            } else if (cr3.a(photoInfo.getUri(), it2.next().getUri())) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        return Boolean.valueOf(i2 >= 0);
                    }
                });
                arrayList.add(copyValue);
                list2 = this.this$0.r;
                list2.add(copyValueWithPhotoInfo);
            }
            this.this$0.s = CollectionsKt___CollectionsKt.M0(this.$deletedList);
            hz4 hz4Var = this.this$0.f;
            this.label = 1;
            if (hz4Var.emit(arrayList, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$deleteItemByList$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
