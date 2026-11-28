/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.Class106;
import manthe.Class1068;
import manthe.Class133;
import manthe.Class135;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class175;
import manthe.Class28;
import manthe.Class282;
import manthe.Class309;
import manthe.Class336;
import manthe.Class390;
import manthe.Class424;
import manthe.Class455;
import manthe.Class842;
import manthe.Class967;
import org.lwjgl.util.vector.Vector2f;

public class Class1475
extends Class1405 {
    private final Class967 field_0 = new Class967("Legit");
    private final Class967 field_1 = new Class967("Blatant");
    private final Class133 field_2 = Class133.a((Object)this, "Tower", false, "Builds a tower upwards when you're standing still.");
    private final Class133 field_3 = Class133.a((Object)this, "Block Count", false, "Renders your block count on\nthe center of your screen.\nBlatant counts inventory.");
    private final Class133 field_4 = Class133.a((Object)this, "Stop Motion", false, "Force stops your motion to tower.");
    private final Class133 field_5 = Class133.a((Object)this, "Stop Sprinting", false, "Stops you from sprinting when scaffolding.\nThis is required to bypass AAC/GWEN");
    private final Class133 field_6 = Class133.a((Object)this, "Whitelist Only", false, "Only activates scaffold when\nwhitelisted blocks are held.");
    private final Class133 field_7 = Class133.a((Object)this, "Use blacklist", true, "Scaffold will not use these blocks for scaffolding");
    private final Class137 field_8 = Class137.a(this, "Delay", "#", "ms", 0.0, 100.0, 500.0, 50.0, "Blatant scaffold place delay.");
    private final Class175 field_9 = Class175.a((Object)this, "Sneak delay", "#", "", 0.0, 100.0, 200.0, 500.0, 1.0, "Delay until standing after sneaking");
    private final Class135 field_10 = Class135.a((Object)this, "scaffold-allowedblocks", "Held whitelist", Class135.field_0, new Class842("blocks"));
    private final Class135 field_11 = Class135.a((Object)this, "scaffold-blacklist", "Block blacklist", Class135.field_2, new Class842[0]);
    private final Class150 field_12 = Class150.a((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge)\nBlatant - Automatically place blocks under you", this.field_0, this.field_0, this.field_1);
    private final Class28 field_13 = new Class28();
    private final Class28 field_14 = new Class28();
    private final Class28 field_15 = new Class28();
    private final List<Integer> field_16 = Arrays.asList(0, 6, 8, 9, 10, 11, 26, 27, 28, 31, 32, 37, 38, 39, 40, 51, 65, 66, 83, 92, 96, 120, 111, 131, 132, 171, 78, 146, 147, 148, 149, 150, 151, 154, 54, 50, 71, 64, 63, 69, 75, 76, 77, 143);
    private final List<Integer> field_17 = Arrays.asList(23, 25, 30, 46, 52, 116, 85, 84, 103, 137, 145, 102, 160, 101, 79, 174, 145, 152, 14, 15, 16, 21, 73, 74, 163, 72, 70, 138);
    private boolean field_18;
    private long field_19;
    private boolean field_20;
    private Vector2f field_21 = new Vector2f(-1337.0f, -1337.0f);
    private float field_22;
    private int field_23 = -1;

    public Class1475() {
        super("Bridge", 49630, Class106.field_4, "Edit Your Bridge module \n use /bm To start the module.");
        this.field_2.a(new Class169[]{this.field_4});
        this.field_6.a(new Class169[]{this.field_10});
        this.field_7.a(new Class169[]{this.field_11});
        this.field_1.a(true);
        this.field_12.a(this.field_2, this.field_5, this.field_8, this.field_9, this.field_7);
        this.field_12.a((Class169)this.field_2, this.field_1);
        this.field_12.a((Class169)this.field_5, this.field_1);
        this.field_12.a((Class169)this.field_8, this.field_1);
        this.field_12.a((Class169)this.field_7, this.field_1);
        this.field_12.a((Class169)this.field_9, this.field_0);
        this.a(this.field_12, this.field_9, this.field_2, this.field_4, this.field_5, this.field_8, this.field_3, this.field_6, this.field_10, this.field_7, this.field_11);
        ((Class1068)this.field_10.c()).b("Scaffold will not function unless you are currently holding an item whitelisted here");
        Iterator<Integer> iterator = this.field_17.iterator();
        while (iterator.hasNext()) {
            int n = iterator.next();
            this.field_11.b(new Class842(n));
        }
        return;
    }

    public boolean V() {
        return this.N() && this.field_5.u() != false && this.field_12.v() == this.field_1;
    }

    public boolean U() {
        return this.field_12.v().equals(this.field_0);
    }

    @Override
    public void t() {
        Object object;
        if (!this.field_3.u().booleanValue()) {
            return;
        }
        Class282 d02 = Class282.a(new Class336(), Class336.F(), Class336.H());
        float f10 = d02.g();
        float f22 = d02.h();
        Class309 dR2 = Class336.m();
        int n = 0;
        int n22 = new Color(255, 0, 0).getRGB();
        if (this.field_12.v().equals(this.field_1)) {
            if (n >= 128) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 64) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        } else {
            Class455 fk2;
            object = Class336.k();
            Class424 fG2 = ((Class390)object).aG();
            if (fG2.d() && (fk2 = fG2.k()).d() && fk2.a(Class15.field_86)) {
                n = fG2.n();
            }
            if (n >= 48) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 24) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        }
        object = String.valueOf(n);
        dR2.d((String)object, (double)(f10 / 2.0f - (float)dR2.c((String)object) / 2.0f), (double)(f22 / 2.0f - 20.0f), n22);
    }
}

