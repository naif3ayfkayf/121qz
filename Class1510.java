/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1086;
import manthe.Class1249;
import manthe.Class1405;
import manthe.Class150;
import manthe.Class967;

public class Class1510
extends Class1405 {
    private final Class967 field_0 = new Class967("Normal");
    private final Class967 field_1 = new Class967("AntiCheat");
    private final Class150 field_2 = Class150.a((Object)this, "Mode", "NoFall method to prevent you from taking fall damage.\nNormal - Works on vanilla/some anti-cheats (Does not Bypass AntiCheat)\nAntiCheat - Works and bypasses on various anti-cheats", this.field_0, this.field_0, this.field_1);
    private float field_3;

    public Class1510() {
        super("NoFall", 8919359, Class106.field_4, "Prevents taking fall damage.\nThis may not bypass AntiCheats.");
        ((Class1086)this.field_2.c()).a(new Class1249(this));
        this.a(this.field_2);
    }
}

