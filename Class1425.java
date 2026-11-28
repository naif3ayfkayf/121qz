/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import manthe.Class106;
import manthe.Class1086;
import manthe.Class1405;
import manthe.Class150;
import manthe.Class873;
import manthe.Class967;

public class Class1425
extends Class1405 {
    private final Class967 field_0 = new Class967("Packet");
    private final Class967 field_1 = new Class967("Jump");
    public Class967 field_2 = new Class967("Ground");
    public Class967 field_3 = new Class967("AntiCheat");
    public Class150 field_4 = Class150.a((Object)this, "Mode", "Criticals bypass method\nPacket - May not bypass anti-cheats.\nGround - Ground crits (Works with Switch)\nAntiCheat - Like Ground but bypasses various anti-cheats\nGround/AntiCheat mode does not work separate from Switch mode Killaura.", this.field_0, this.field_0, this.field_2, this.field_3);
    private boolean field_5;
    private boolean field_6;

    public Class1425() {
        super("Criticals", new Color(193, 183, 92).getRGB(), Class106.field_4, "Forces critical hit every attack\nMay not bypass anti-cheats");
        this.a(this.field_4);
        ((Class1086)this.field_4.c()).a(new Class873(this));
    }
}

