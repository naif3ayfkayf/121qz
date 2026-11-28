/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class1086;
import manthe.Class137;
import manthe.Class1403;
import manthe.Class1405;
import manthe.Class1412;
import manthe.Class1439;
import manthe.Class1444;
import manthe.Class150;
import manthe.Class155;
import manthe.Class947;
import manthe.Class967;

public class Class1521
extends Class1405 {
    private final Class947 field_0 = new Class947("AntiCheat A", new Class1439(this, "AntiCheat A"));
    private final Class947 field_1 = new Class947("AntiCheat B", new Class1444(this, "AntiCheat B"));
    private final Class947 field_2 = new Class947("", new Class1412(this, ""));
    private final Class947 field_3 = new Class947("Y-Port", new Class1403(this, "Y-Port"));
    private final Class150 field_4 = Class150.a((Object)this, "Mode", "Speed mode to use.\nAntiCheat A/B works on various servers\nBhop - Bypasses Old NCP\nY-Port - Bypasses Old NCP", (Class967)this.field_0, this.field_0, this.field_1, this.field_3);
    public double field_5;
    public double field_6;
    public int field_7;
    public Class137 field_8 = Class137.a((Object)this, "Steps", "#.#", "", 20.0, 25.5, 30.0, "The amount of degrees to step by per tick.\nThe lower the number the smoother Speed rotates.");

    public Class1521() {
        super("Speed(legit)", 49630, Class106.field_4, "Increases your movement with various methods doesnt bypass main servers.");
        ((Class1086)this.field_4.c()).a(new Class155(this));
        this.field_4.a(this.field_0, this.field_8);
        this.a(this.field_4, this.field_8);
    }
}

