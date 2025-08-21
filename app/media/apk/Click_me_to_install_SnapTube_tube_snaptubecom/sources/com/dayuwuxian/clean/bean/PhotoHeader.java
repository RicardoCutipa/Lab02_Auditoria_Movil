package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.tu2;
import o.vu0;
import o.vu2;
import o.wu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Keep
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b3\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0000¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0000¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010%J\u001d\u0010+\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u0019J\u001d\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b+\u0010-J\u001d\u0010/\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0016¢\u0006\u0004\b/\u0010\u0019J/\u00100\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u001c¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0016¢\u0006\u0004\b2\u0010#J\u0019\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020403¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000e¢\u0006\u0004\b7\u0010%J\r\u00108\u001a\u00020\u0016¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0002¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b@\u0010?J\u0010\u0010A\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bA\u0010?J\u0010\u0010B\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bB\u0010?J\u0010\u0010C\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bC\u0010?J\u0010\u0010D\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bF\u0010GJL\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bJ\u0010EJ\u0010\u0010K\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bK\u0010?J\u001a\u0010M\u001a\u00020\u00162\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bM\u0010NR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010?\"\u0004\bQ\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010O\u001a\u0004\bR\u0010?\"\u0004\bS\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010O\u001a\u0004\bT\u0010?\"\u0004\bU\u0010\u0010R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010O\u001a\u0004\bV\u0010?\"\u0004\bW\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010X\u001a\u0004\bY\u0010ER\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010Z\u001a\u0004\b[\u0010GR\"\u0010\\\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bb\u00109\"\u0004\bd\u0010#R\"\u0010e\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010]\u001a\u0004\bf\u0010_\"\u0004\bg\u0010aR(\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00110h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010=\"\u0004\bl\u0010mR.\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010u\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010]\u001a\u0004\bv\u0010_\"\u0004\bw\u0010aR\"\u0010x\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010]\u001a\u0004\by\u0010_\"\u0004\bz\u0010a¨\u0006{"}, d2 = {"Lcom/dayuwuxian/clean/bean/PhotoHeader;", "", "", "allAmount", "selectAmount", "keepAmount", "childIndex", "", Format.Fields.TAG, "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "type", "<init>", "(IIIILjava/lang/String;Lsnap/clean/boost/fast/security/master/data/GarbageType;)V", "attr", "Lo/dd8;", "changeChildAttr", "(I)V", "Lcom/dayuwuxian/clean/bean/PhotoInfo;", "photoInfo1", "changeSingleAttr", "(Lcom/dayuwuxian/clean/bean/PhotoInfo;I)V", "photoInfo", "", "checked", "innerUpdateSelectState", "(Lcom/dayuwuxian/clean/bean/PhotoInfo;Z)V", "Lkotlin/Function0;", "needAutoKeep", "Lkotlin/Function1;", "needRemove", "", "removeChild", "(Lo/tu2;Lo/vu2;)Ljava/util/List;", "value", "innerUpdateSelectAllState", "(Z)V", "updateAttrState", "()V", "copyValue", "()Lcom/dayuwuxian/clean/bean/PhotoHeader;", "copyValueWithPhotoInfo", "filterNormal", "keepAllPhoto", "updateSelectState", "photoHeader", "(Lcom/dayuwuxian/clean/bean/PhotoHeader;Z)V", "keep", "updateKeepState", "deleteChild", "(Lo/tu2;Lo/vu2;)V", "updateSelectAllState", "Lkotlin/Pair;", "", "getKeepInfo", "()Lkotlin/Pair;", "initChildState", "isNotEmptyChild", "()Z", "hideDeletedChild", "(Ljava/util/List;)Z", "filterUpdateList", "()Ljava/util/List;", "getTrackSize", "()I", "component1", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "copy", "(IIIILjava/lang/String;Lsnap/clean/boost/fast/security/master/data/GarbageType;)Lcom/dayuwuxian/clean/bean/PhotoHeader;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getAllAmount", "setAllAmount", "getSelectAmount", "setSelectAmount", "getKeepAmount", "setKeepAmount", "getChildIndex", "setChildIndex", "Ljava/lang/String;", "getTag", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "getType", "selectedSize", "J", "getSelectedSize", "()J", "setSelectedSize", "(J)V", "isSelectAll", "Z", "setSelectAll", Format.Fields.LAST_MODIFIED, "getLastModified", "setLastModified", "", "child", "Ljava/util/List;", "getChild", "setChild", "(Ljava/util/List;)V", "", "updateChildMap", "Ljava/util/Map;", "getUpdateChildMap", "()Ljava/util/Map;", "setUpdateChildMap", "(Ljava/util/Map;)V", "allSize", "getAllSize", "setAllSize", "groupID", "getGroupID", "setGroupID", "clean_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPhotoHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoHeader.kt\ncom/dayuwuxian/clean/bean/PhotoHeader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,294:1\n1855#2,2:295\n766#2:299\n857#2,2:300\n1559#2:302\n1590#2,4:303\n1855#2,2:307\n1855#2,2:309\n766#2:311\n857#2,2:312\n766#2:314\n857#2,2:315\n215#3,2:297\n*S KotlinDebug\n*F\n+ 1 PhotoHeader.kt\ncom/dayuwuxian/clean/bean/PhotoHeader\n*L\n60#1:295,2\n76#1:299\n76#1:300,2\n77#1:302\n77#1:303,4\n198#1:307,2\n223#1:309,2\n287#1:311\n287#1:312,2\n291#1:314\n291#1:315,2\n63#1:297,2\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoHeader {
    private int allAmount;
    private long allSize;
    @NotNull
    private List<PhotoInfo> child;
    private int childIndex;
    private long groupID;
    private boolean isSelectAll;
    private int keepAmount;
    private long lastModified;
    private int selectAmount;
    private long selectedSize;
    @NotNull
    private final String tag;
    @NotNull
    private final GarbageType type;
    @NotNull
    private Map<String, PhotoInfo> updateChildMap;

    public PhotoHeader(int i, int i2, int i3, int i4, @NotNull String str, @NotNull GarbageType garbageType) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(garbageType, "type");
        this.allAmount = i;
        this.selectAmount = i2;
        this.keepAmount = i3;
        this.childIndex = i4;
        this.tag = str;
        this.type = garbageType;
        this.child = new ArrayList();
        this.updateChildMap = new LinkedHashMap();
    }

    private final void changeChildAttr(int i) {
        for (PhotoInfo photoInfo : this.child) {
            photoInfo.setClassify(i);
            this.updateChildMap.put(photoInfo.getUri(), photoInfo);
        }
    }

    private final void changeSingleAttr(PhotoInfo photoInfo, int i) {
        for (PhotoInfo photoInfo2 : this.child) {
            if (cr3.a(photoInfo2.getUri(), photoInfo.getUri())) {
                photoInfo2.setClassify(i);
                if (i == 48 || i == 64) {
                    photoInfo2.setCheck(false);
                }
                this.updateChildMap.put(photoInfo2.getUri(), photoInfo2);
                return;
            }
        }
    }

    public static /* synthetic */ PhotoHeader copy$default(PhotoHeader photoHeader, int i, int i2, int i3, int i4, String str, GarbageType garbageType, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = photoHeader.allAmount;
        }
        if ((i5 & 2) != 0) {
            i2 = photoHeader.selectAmount;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = photoHeader.keepAmount;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = photoHeader.childIndex;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            str = photoHeader.tag;
        }
        String str2 = str;
        if ((i5 & 32) != 0) {
            garbageType = photoHeader.type;
        }
        return photoHeader.copy(i, i6, i7, i8, str2, garbageType);
    }

    private final void innerUpdateSelectAllState(boolean z) {
        for (PhotoInfo photoInfo : this.child) {
            if (z && !photoInfo.isBest()) {
                photoInfo.setCheck(true);
            } else if (!z) {
                photoInfo.setCanAutoKeep(false);
                photoInfo.setCheck(false);
            }
            this.updateChildMap.put(photoInfo.getUri(), photoInfo);
        }
    }

    private final void innerUpdateSelectState(PhotoInfo photoInfo, boolean z) {
        for (PhotoInfo photoInfo2 : this.child) {
            if (cr3.a(photoInfo2, photoInfo)) {
                photoInfo2.setCanAutoKeep(!z);
                photoInfo2.setCheck(z);
                this.updateChildMap.put(photoInfo.getUri(), photoInfo);
            }
        }
    }

    private final List<PhotoInfo> removeChild(tu2 tu2Var, vu2 vu2Var) {
        Iterator<PhotoInfo> it2 = this.child.iterator();
        ArrayList arrayList = new ArrayList();
        while (it2.hasNext()) {
            PhotoInfo next = it2.next();
            if (((Boolean) vu2Var.invoke(next)).booleanValue()) {
                arrayList.add(next);
                it2.remove();
            } else if (((Boolean) tu2Var.invoke()).booleanValue() && next.canAutoKeep()) {
                changeSingleAttr(next, 48);
            }
        }
        return arrayList;
    }

    private final void updateAttrState() {
        long j = 0;
        long j2 = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (PhotoInfo photoInfo : this.child) {
            if (!photoInfo.isBest() && !photoInfo.isChecked()) {
                z = false;
            }
            if (photoInfo.isTransfer()) {
                j2 += photoInfo.getPhotoSize();
                i2++;
            }
            if (photoInfo.isKeep() || photoInfo.isAutoKeep()) {
                i3++;
            }
            j += photoInfo.getPhotoSize();
            i++;
        }
        this.allSize = j;
        this.allAmount = i;
        this.isSelectAll = z;
        this.selectAmount = i2;
        this.selectedSize = j2;
        this.keepAmount = i3;
    }

    public final int component1() {
        return this.allAmount;
    }

    public final int component2() {
        return this.selectAmount;
    }

    public final int component3() {
        return this.keepAmount;
    }

    public final int component4() {
        return this.childIndex;
    }

    @NotNull
    public final String component5() {
        return this.tag;
    }

    @NotNull
    public final GarbageType component6() {
        return this.type;
    }

    @NotNull
    public final PhotoHeader copy(int i, int i2, int i3, int i4, @NotNull String str, @NotNull GarbageType garbageType) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(garbageType, "type");
        return new PhotoHeader(i, i2, i3, i4, str, garbageType);
    }

    @NotNull
    public final PhotoHeader copyValue() {
        PhotoHeader photoHeader = new PhotoHeader(this.allAmount, this.selectAmount, this.keepAmount, this.childIndex, this.tag, this.type);
        photoHeader.isSelectAll = this.isSelectAll;
        photoHeader.selectedSize = this.selectedSize;
        photoHeader.child.addAll(this.child);
        photoHeader.updateChildMap.putAll(this.updateChildMap);
        photoHeader.lastModified = this.lastModified;
        photoHeader.allSize = this.allSize;
        photoHeader.allAmount = this.allAmount;
        photoHeader.groupID = this.groupID;
        return photoHeader;
    }

    @NotNull
    public final PhotoHeader copyValueWithPhotoInfo() {
        PhotoHeader photoHeader = new PhotoHeader(this.allAmount, this.selectAmount, this.keepAmount, this.childIndex, this.tag, this.type);
        photoHeader.isSelectAll = this.isSelectAll;
        photoHeader.selectedSize = this.selectedSize;
        for (PhotoInfo photoInfo : this.child) {
            photoHeader.child.add(PhotoInfo.copyValue$default(photoInfo, 0, 1, null));
        }
        for (Map.Entry<String, PhotoInfo> entry : this.updateChildMap.entrySet()) {
            photoHeader.updateChildMap.put(entry.getKey(), PhotoInfo.copyValue$default(entry.getValue(), 0, 1, null));
        }
        photoHeader.lastModified = this.lastModified;
        photoHeader.allSize = this.allSize;
        photoHeader.allAmount = this.allAmount;
        photoHeader.groupID = this.groupID;
        return photoHeader;
    }

    public final void deleteChild(@NotNull tu2 tu2Var, @NotNull vu2 vu2Var) {
        cr3.f(tu2Var, "needAutoKeep");
        cr3.f(vu2Var, "needRemove");
        hideDeletedChild(removeChild(tu2Var, vu2Var));
        updateAttrState();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PhotoHeader) {
            PhotoHeader photoHeader = (PhotoHeader) obj;
            return this.allAmount == photoHeader.allAmount && this.selectAmount == photoHeader.selectAmount && this.keepAmount == photoHeader.keepAmount && this.childIndex == photoHeader.childIndex && cr3.a(this.tag, photoHeader.tag) && this.type == photoHeader.type;
        }
        return false;
    }

    @NotNull
    public final PhotoHeader filterNormal() {
        boolean z;
        PhotoHeader copyValue = copyValue();
        List<PhotoInfo> list = copyValue.child;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PhotoInfo) obj).isNormal()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            PhotoInfo photoInfo = (PhotoInfo) obj2;
            if (photoInfo.getPhotoType() != GarbageType.TYPE_SCREENSHOTS_JUNK) {
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                photoInfo.setBest(z);
            }
            arrayList2.add(photoInfo);
            i = i2;
        }
        copyValue.child.clear();
        copyValue.child.addAll(arrayList2);
        copyValue.initChildState();
        return copyValue;
    }

    @NotNull
    public final List<PhotoInfo> filterUpdateList() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PhotoInfo photoInfo : this.child) {
            linkedHashMap.put(photoInfo.getUri(), photoInfo);
        }
        Collection<PhotoInfo> values = this.updateChildMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (linkedHashMap.get(((PhotoInfo) obj).getUri()) != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getAllAmount() {
        return this.allAmount;
    }

    public final long getAllSize() {
        return this.allSize;
    }

    @NotNull
    public final List<PhotoInfo> getChild() {
        return this.child;
    }

    public final int getChildIndex() {
        return this.childIndex;
    }

    public final long getGroupID() {
        return this.groupID;
    }

    public final int getKeepAmount() {
        return this.keepAmount;
    }

    @NotNull
    public final Pair<Integer, Long> getKeepInfo() {
        long j = 0;
        int i = 0;
        for (PhotoInfo photoInfo : this.child) {
            if (photoInfo.isKeep()) {
                j += photoInfo.getPhotoSize();
                i++;
            }
        }
        return new Pair<>(Integer.valueOf(i), Long.valueOf(j));
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    public final int getSelectAmount() {
        return this.selectAmount;
    }

    public final long getSelectedSize() {
        return this.selectedSize;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public final int getTrackSize() {
        List<PhotoInfo> list = this.child;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PhotoInfo) obj).canShowInHome()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @NotNull
    public final GarbageType getType() {
        return this.type;
    }

    @NotNull
    public final Map<String, PhotoInfo> getUpdateChildMap() {
        return this.updateChildMap;
    }

    public int hashCode() {
        return (((((((((this.allAmount * 31) + this.selectAmount) * 31) + this.keepAmount) * 31) + this.childIndex) * 31) + this.tag.hashCode()) * 31) + this.type.hashCode();
    }

    public final boolean hideDeletedChild(@NotNull List<PhotoInfo> list) {
        cr3.f(list, "deleteChild");
        if (list.isEmpty()) {
            return false;
        }
        GarbageType garbageType = this.type;
        if ((garbageType == GarbageType.TYPE_DUPLICATE_PHOTO_JUNK || garbageType == GarbageType.TYPE_SIMILAR_PHOTO_JUNK) && this.child.size() == 1) {
            changeChildAttr(240);
        }
        return false;
    }

    public final void initChildState() {
        boolean z = true;
        long j = 0;
        long j2 = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (PhotoInfo photoInfo : this.child) {
            if (!photoInfo.isBest() && !photoInfo.isChecked()) {
                z = false;
            }
            if (photoInfo.isTransfer()) {
                j2 += photoInfo.getPhotoSize();
                i3++;
            }
            j += photoInfo.getPhotoSize();
            i++;
            if (photoInfo.isKeep()) {
                i2++;
            }
        }
        this.allSize = j;
        this.allAmount = i;
        this.keepAmount = i2;
        this.isSelectAll = z;
        this.selectAmount = i3;
        this.selectedSize = j2;
    }

    public final boolean isNotEmptyChild() {
        GarbageType garbageType = this.type;
        if (garbageType != GarbageType.TYPE_DUPLICATE_PHOTO_JUNK && garbageType != GarbageType.TYPE_SIMILAR_PHOTO_JUNK) {
            if (this.child.size() <= 0) {
                return false;
            }
        } else if (this.child.size() <= 1) {
            return false;
        }
        return true;
    }

    public final boolean isSelectAll() {
        return this.isSelectAll;
    }

    public final void keepAllPhoto() {
        changeChildAttr(64);
        innerUpdateSelectAllState(false);
        updateAttrState();
    }

    public final void setAllAmount(int i) {
        this.allAmount = i;
    }

    public final void setAllSize(long j) {
        this.allSize = j;
    }

    public final void setChild(@NotNull List<PhotoInfo> list) {
        cr3.f(list, "<set-?>");
        this.child = list;
    }

    public final void setChildIndex(int i) {
        this.childIndex = i;
    }

    public final void setGroupID(long j) {
        this.groupID = j;
    }

    public final void setKeepAmount(int i) {
        this.keepAmount = i;
    }

    public final void setLastModified(long j) {
        this.lastModified = j;
    }

    public final void setSelectAll(boolean z) {
        this.isSelectAll = z;
    }

    public final void setSelectAmount(int i) {
        this.selectAmount = i;
    }

    public final void setSelectedSize(long j) {
        this.selectedSize = j;
    }

    public final void setUpdateChildMap(@NotNull Map<String, PhotoInfo> map) {
        cr3.f(map, "<set-?>");
        this.updateChildMap = map;
    }

    @NotNull
    public String toString() {
        int i = this.allAmount;
        int i2 = this.selectAmount;
        int i3 = this.keepAmount;
        int i4 = this.childIndex;
        String str = this.tag;
        GarbageType garbageType = this.type;
        return "PhotoHeader(allAmount=" + i + ", selectAmount=" + i2 + ", keepAmount=" + i3 + ", childIndex=" + i4 + ", tag=" + str + ", type=" + garbageType + ")";
    }

    public final void updateKeepState(@NotNull PhotoInfo photoInfo, boolean z) {
        int i;
        cr3.f(photoInfo, "photoInfo1");
        if (z) {
            i = 64;
        } else {
            i = 16;
        }
        changeSingleAttr(photoInfo, i);
        updateAttrState();
    }

    public final void updateSelectAllState(boolean z) {
        innerUpdateSelectAllState(z);
        updateAttrState();
    }

    public final void updateSelectState(@NotNull PhotoInfo photoInfo, boolean z) {
        cr3.f(photoInfo, "photoInfo");
        innerUpdateSelectState(photoInfo, z);
        updateAttrState();
    }

    public final void updateSelectState(@NotNull PhotoHeader photoHeader, boolean z) {
        cr3.f(photoHeader, "photoHeader");
        for (PhotoInfo photoInfo : photoHeader.child) {
            photoInfo.setCheck(z);
            photoInfo.setCanAutoKeep(false);
            this.updateChildMap.put(photoInfo.getUri(), photoInfo);
        }
        updateAttrState();
    }
}
