package com.snaptube.premium.download;

import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.premium.configs.Config;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum BOOST uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class StorageStatus$CleanEntranceType {
    private static final /* synthetic */ StorageStatus$CleanEntranceType[] $VALUES;
    public static final StorageStatus$CleanEntranceType APP_STORAGE;
    public static final StorageStatus$CleanEntranceType AVAILABLE_STORAGE;
    public static final StorageStatus$CleanEntranceType BOOST;
    public static final StorageStatus$CleanEntranceType CLEANER_UPGRADE;
    public static final StorageStatus$CleanEntranceType HAS_JUNK = new StorageStatus$CleanEntranceType("HAS_JUNK", 0, "junk_size", "clean_from_bottom_tab_has_junk", CleanBaseActivity.d, CleanBaseActivity.c, 5);
    public static final StorageStatus$CleanEntranceType WHATSAPP_CLEANER;
    private String actionTargetPage;
    private String entranceTargetPage;
    private String from;
    private int priority;
    private String type;

    static {
        String str = CleanBaseActivity.f;
        BOOST = new StorageStatus$CleanEntranceType("BOOST", 1, "phone_boost", "clean_from_bottom_tab_boost_up", str, str, 4);
        WHATSAPP_CLEANER = new StorageStatus$CleanEntranceType("WHATSAPP_CLEANER", 2, "whatsapp_cleaner", "myfiles_bottom", "WhatsAppListOrEnd", "WhatsAppListOrEnd", 3);
        String str2 = CleanBaseActivity.h;
        APP_STORAGE = new StorageStatus$CleanEntranceType("APP_STORAGE", 3, "app_used_storage", "myfiles_bottom", str2, str2, 2);
        String str3 = CleanBaseActivity.c;
        CLEANER_UPGRADE = new StorageStatus$CleanEntranceType("CLEANER_UPGRADE", 4, "cleaner_upgrade", "clean_from_bottom_tab_cleaner_upgrade", str3, str3, 1);
        String str4 = CleanBaseActivity.c;
        AVAILABLE_STORAGE = new StorageStatus$CleanEntranceType("AVAILABLE_STORAGE", 5, "cleaner", "clean_from_bottom_tab_available_storage", str4, str4, 0);
        $VALUES = a();
    }

    private StorageStatus$CleanEntranceType(String str, int i, String str2, String str3, String str4, String str5, int i2) {
        this.type = str2;
        this.from = str3;
        this.actionTargetPage = str4;
        this.entranceTargetPage = str5;
        this.priority = i2;
    }

    public static /* synthetic */ StorageStatus$CleanEntranceType[] a() {
        return new StorageStatus$CleanEntranceType[]{HAS_JUNK, BOOST, WHATSAPP_CLEANER, APP_STORAGE, CLEANER_UPGRADE, AVAILABLE_STORAGE};
    }

    public static StorageStatus$CleanEntranceType valueOf(String str) {
        return (StorageStatus$CleanEntranceType) Enum.valueOf(StorageStatus$CleanEntranceType.class, str);
    }

    public static StorageStatus$CleanEntranceType[] values() {
        return (StorageStatus$CleanEntranceType[]) $VALUES.clone();
    }

    public String getActionTargetPage() {
        return this.actionTargetPage;
    }

    public String getEntranceTargetPage() {
        return this.entranceTargetPage;
    }

    public String getFrom() {
        return this.from;
    }

    public String getType() {
        return this.type;
    }

    public boolean isEnabled() {
        if (System.currentTimeMillis() - Config.w(this) > Config.x(this)) {
            return true;
        }
        return false;
    }

    public void onHidden() {
        Config.b5(this);
    }
}
