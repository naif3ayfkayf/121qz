/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import manthe.Class106;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class28;

public class Class1429
extends Class1405 {
    private final Class133 field_0 = Class133.a((Object)this, "Speed Check", false, "Ignore falling when Speed is enabled.");
    private final Class137 field_1 = Class137.a((Object)this, "Fall Dist", "#.#", "m", 0.1, 2.0, 5.0, "The amount of blocks to fall before attempting to lag back.");
    private final Class28 field_2 = new Class28();
    private boolean field_3;

    public Class1429() {
        super("AntiFall", 16028225, Class106.field_4, "Helps you with your Parkinson's\nPrevents you from falling into the void.");
        this.a(this.field_0, this.field_1);
    }
}

