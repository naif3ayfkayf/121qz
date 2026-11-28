/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class106;
import manthe.Class116;
import manthe.Class133;
import manthe.Class137;
import manthe.Class1405;
import manthe.Class15;
import manthe.Class150;
import manthe.Class169;
import manthe.Class205;
import manthe.Class315;
import manthe.Class336;
import manthe.Class346;
import manthe.Class386;
import manthe.Class458;
import manthe.Class740;
import manthe.Class773;
import manthe.Class920;
import manthe.Class967;
import org.lwjgl.opengl.GL11;

public class Class1454
extends Class1405 {
    private final List<Class920> field_0 = new CopyOnWriteArrayList<Class920>();
    private final Class967 field_1 = new Class967("Outgoing only");
    private final Class967 field_2 = new Class967("Bi-directional");
    private final Class150 field_3 = Class150.a((Object)this, "Direction", "Outgoing only - only chokes packets that you're sending\nBi-directional - additionally chokes incoming packets from the server", this.field_1, this.field_1, this.field_2);
    private final Class967 field_4 = new Class967("All");
    private final Class967 field_5 = new Class967("Movement only");
    private final Class150 field_6 = Class150.a((Object)this, "Type", "All - chokes all packets of all types\nMovement only - Only chokes movement related packets", this.field_4, this.field_4, this.field_5);
    private final Class133 field_7 = Class133.a((Object)this, "Breadcrumbs", false, "Drops breadcrumbs in case you forgot where you came from.");
    private final Class133 field_8 = Class133.a((Object)this, "Spawn Fake", false, "Spawns a fake player where you started/are on the servers side.");
    private final Class133 field_9 = Class133.a((Object)this, "Auto send", false, "Automatically sends packets after a limit is reached");
    private final Class137 field_10 = Class137.a(this, "Send threshold", "#", "", 0.0, 50.0, 100.0, 1.0, "Allows you to choke your packets for a custom set limit.\nAfter the limit is reached, all packets will be sent.\nNOTE: 0 = No Limit");
    public Class386 field_11;
    private int field_12;
    private Class346 field_13;
    private final Queue<Class116> field_14 = new ArrayDeque<Class116>();
    private boolean field_15 = false;
    private boolean field_16 = false;
    private boolean field_17 = false;

    public Class1454() {
        super("Blink", 8919359, Class106.field_4, "Chokes packets until disabled.");
        this.field_11 = Class336.r();
        this.field_9.a(new Class169[]{this.field_10});
        this.a(this.field_3, this.field_6, this.field_7, this.field_8, this.field_9, this.field_10);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(Class740 kO2) {
        Class315 dX2 = kO2.getGuiScreen();
        if (dX2.a(Class15.field_261) || dX2.a(Class15.field_259) || dX2.a(Class15.field_260)) {
            super.d(false);
        }
    }

    @Override
    public void a(Class773 kx2) {
        if (!this.field_7.u().booleanValue() || this.field_0.isEmpty()) {
            return;
        }
        Class336.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d3 = this.field_11.m();
        double d22 = this.field_11.n();
        double d32 = this.field_11.j();
        boolean bl = true;
        Iterator<Class920> iterator = this.field_0.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                Class336.M().b(1.0);
                return;
            }
            Class920 oC2 = iterator.next();
            Color color = Color.RED;
            if (bl) {
                color = Color.YELLOW;
                bl = false;
            }
            Class205.a(oC2.field_0 - 0.1, oC2.field_1, oC2.field_2 - 0.1, 0.2, 0.0, 0.2, 1.0, Color.BLACK, color, d3, d22, d32);
        }
    }

    private boolean method_0(Class458 fn2) {
        return fn2.a().getClass().toString().contains("play.server") || fn2.a().toString().contains("SPacket");
    }
}

