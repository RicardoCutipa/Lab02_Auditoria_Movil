package net.pubnative.mediation.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\f\u001a\u00020\t*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u0010\u001a\u0004\u0018\u00010\t*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u0004\u0018\u00010\t*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\u0004\u0018\u00010\t*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0013\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\u0015*\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/pubnative/mediation/config/BlockRule;", "", "dimensionValue", "", "shouldBlockByDimension", "(Lnet/pubnative/mediation/config/BlockRule;Ljava/lang/String;)Z", "isInBlockDuration", "(Lnet/pubnative/mediation/config/BlockRule;)Z", "", "Lnet/pubnative/mediation/config/UserTag;", "deviceId", "region", "getValidUserTag", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lnet/pubnative/mediation/config/UserTag;", "Lkotlin/Function1;", "predicate", "findUserTag", "(Ljava/util/List;Lo/vu2;)Lnet/pubnative/mediation/config/UserTag;", "getUserTagByRegion", "(Ljava/util/List;Ljava/lang/String;)Lnet/pubnative/mediation/config/UserTag;", "getUserTagByDeviceId", "Lnet/pubnative/mediation/config/UserAdAcceptance;", "userTag", "getUserAcceptanceTag", "(Ljava/util/List;Lnet/pubnative/mediation/config/UserTag;)Lnet/pubnative/mediation/config/UserAdAcceptance;", "getValidBlockRules", "(Ljava/util/List;Lnet/pubnative/mediation/config/UserAdAcceptance;)Ljava/util/List;", "mediation_release"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdBlockManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBlockManager.kt\nnet/pubnative/mediation/config/AdBlockManagerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n766#2:117\n857#2,2:118\n2333#2,14:120\n288#2,2:134\n766#2:136\n857#2,2:137\n*S KotlinDebug\n*F\n+ 1 AdBlockManager.kt\nnet/pubnative/mediation/config/AdBlockManagerKt\n*L\n91#1:117\n91#1:118,2\n91#1:120,14\n108#1:134,2\n112#1:136\n112#1:137,2\n*E\n"})
/* loaded from: classes5.dex */
public final class AdBlockManagerKt {
    private static final UserTag findUserTag(List<UserTag> list, vu2 vu2Var) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((Boolean) vu2Var.invoke((UserTag) obj2)).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                int tagType = ((UserTag) obj).getTagType();
                do {
                    Object next = it2.next();
                    int tagType2 = ((UserTag) next).getTagType();
                    if (tagType > tagType2) {
                        obj = next;
                        tagType = tagType2;
                    }
                } while (it2.hasNext());
            }
        }
        return (UserTag) obj;
    }

    @Nullable
    public static final UserAdAcceptance getUserAcceptanceTag(@Nullable List<UserAdAcceptance> list, @NotNull UserTag userTag) {
        cr3.f(userTag, "userTag");
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (cr3.a(((UserAdAcceptance) next).getUserTagName(), userTag.getUserTagName())) {
                obj = next;
                break;
            }
        }
        return (UserAdAcceptance) obj;
    }

    @Nullable
    public static final UserTag getUserTagByDeviceId(@Nullable List<UserTag> list, @NotNull final String str) {
        cr3.f(str, "deviceId");
        return findUserTag(list, new vu2() { // from class: net.pubnative.mediation.config.AdBlockManagerKt$getUserTagByDeviceId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
                if (r3.getTagCondition().getDeviceId().contains(r1) != false) goto L9;
             */
            @Override // o.vu2
            @org.jetbrains.annotations.NotNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull net.pubnative.mediation.config.UserTag r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "it"
                    o.cr3.f(r3, r0)
                    net.pubnative.mediation.config.TagCondition r0 = r3.getTagCondition()
                    if (r0 == 0) goto L2a
                    java.util.List r0 = r0.getDeviceId()
                    if (r0 == 0) goto L2a
                    boolean r0 = r0.isEmpty()
                    r1 = 1
                    r0 = r0 ^ r1
                    if (r0 != r1) goto L2a
                    net.pubnative.mediation.config.TagCondition r3 = r3.getTagCondition()
                    java.util.List r3 = r3.getDeviceId()
                    java.lang.String r0 = r1
                    boolean r3 = r3.contains(r0)
                    if (r3 == 0) goto L2a
                    goto L2b
                L2a:
                    r1 = 0
                L2b:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: net.pubnative.mediation.config.AdBlockManagerKt$getUserTagByDeviceId$1.invoke(net.pubnative.mediation.config.UserTag):java.lang.Boolean");
            }
        });
    }

    @Nullable
    public static final UserTag getUserTagByRegion(@Nullable List<UserTag> list, @NotNull final String str) {
        cr3.f(str, "region");
        return findUserTag(list, new vu2() { // from class: net.pubnative.mediation.config.AdBlockManagerKt$getUserTagByRegion$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
                if (r4.getTagCondition().getRegion().contains(net.pubnative.mediation.config.AdBlockRuleConfigKt.DEFAULT_ALL_REGION) != false) goto L11;
             */
            @Override // o.vu2
            @org.jetbrains.annotations.NotNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull net.pubnative.mediation.config.UserTag r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "it"
                    o.cr3.f(r4, r0)
                    net.pubnative.mediation.config.TagCondition r0 = r4.getTagCondition()
                    if (r0 == 0) goto L3a
                    java.util.List r0 = r0.getRegion()
                    if (r0 == 0) goto L3a
                    boolean r0 = r0.isEmpty()
                    r1 = 1
                    r0 = r0 ^ r1
                    if (r0 != r1) goto L3a
                    net.pubnative.mediation.config.TagCondition r0 = r4.getTagCondition()
                    java.util.List r0 = r0.getRegion()
                    java.lang.String r2 = r1
                    boolean r0 = r0.contains(r2)
                    if (r0 != 0) goto L3b
                    net.pubnative.mediation.config.TagCondition r4 = r4.getTagCondition()
                    java.util.List r4 = r4.getRegion()
                    java.lang.String r0 = "global"
                    boolean r4 = r4.contains(r0)
                    if (r4 == 0) goto L3a
                    goto L3b
                L3a:
                    r1 = 0
                L3b:
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: net.pubnative.mediation.config.AdBlockManagerKt$getUserTagByRegion$1.invoke(net.pubnative.mediation.config.UserTag):java.lang.Boolean");
            }
        });
    }

    @Nullable
    public static final List<BlockRule> getValidBlockRules(@Nullable List<BlockRule> list, @NotNull UserAdAcceptance userAdAcceptance) {
        cr3.f(userAdAcceptance, "userTag");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!userAdAcceptance.getAcceptableAdTags().contains(Integer.valueOf(((BlockRule) obj).getAdTag()))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserTag getValidUserTag(List<UserTag> list, String str, String str2) {
        UserTag userTag;
        UserTag userTag2 = null;
        if (list != null) {
            userTag = getUserTagByRegion(list, str2);
        } else {
            userTag = null;
        }
        if (list != null) {
            userTag2 = getUserTagByDeviceId(list, str);
        }
        if (userTag == null && userTag2 == null) {
            return AdBlockManager.INSTANCE.getDefaultUserTag();
        }
        if (userTag == null) {
            if (userTag2 == null) {
                return AdBlockManager.INSTANCE.getDefaultUserTag();
            }
        } else if (userTag2 == null || userTag.getTagType() < userTag2.getTagType()) {
            return userTag;
        }
        return userTag2;
    }

    private static final boolean isInBlockDuration(BlockRule blockRule) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        if (blockRule.getStartTime() <= 0 && blockRule.getEndTime() <= 0) {
            return true;
        }
        if (blockRule.getStartTime() <= 0) {
            if (seconds <= blockRule.getEndTime()) {
                return true;
            }
        } else if (blockRule.getEndTime() <= 0) {
            if (seconds >= blockRule.getStartTime()) {
                return true;
            }
        } else {
            long startTime = blockRule.getStartTime();
            if (seconds <= blockRule.getEndTime() && startTime <= seconds) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldBlockByDimension(BlockRule blockRule, String str) {
        List<String> dimensionDetails;
        if (str == null || str.length() == 0 || (dimensionDetails = blockRule.getDimensionDetails()) == null || dimensionDetails.isEmpty() || !blockRule.getDimensionDetails().contains(str) || !isInBlockDuration(blockRule)) {
            return false;
        }
        return true;
    }
}
