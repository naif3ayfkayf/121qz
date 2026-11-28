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
import manthe.A5;
import manthe.CQ;
import manthe.DB;
import manthe.DF;
import manthe.DX;
import manthe.ac_1;
import manthe.ck_0;
import manthe.ds_0;
import manthe.ds_2;
import manthe.dx_1;
import manthe.e2;
import manthe.ef_0;
import manthe.fn_0;
import manthe.kO;
import manthe.kx_0;
import manthe.oC;
import manthe.pb_0;
import manthe.y5;
import org.lwjgl.opengl.GL11;

/*
 * Renamed from manthe.yv
 */
public class yv_0
extends y5 {
    private final List<oC> E = new CopyOnWriteArrayList<oC>();
    private final pb_0 z = new pb_0("Outgoing only");
    private final pb_0 C = new pb_0("Bi-directional");
    private final DX A = DX.a((Object)this, "Direction", "Outgoing only - only chokes packets that you're sending\nBi-directional - additionally chokes incoming packets from the server", this.z, this.z, this.C);
    private final pb_0 G = new pb_0("All");
    private final pb_0 L = new pb_0("Movement only");
    private final DX K = DX.a((Object)this, "Type", "All - chokes all packets of all types\nMovement only - Only chokes movement related packets", this.G, this.G, this.L);
    private final DB H = DB.a((Object)this, "Breadcrumbs", false, "Drops breadcrumbs in case you forgot where you came from.");
    private final DB y = DB.a((Object)this, "Spawn Fake", false, "Spawns a fake player where you started/are on the servers side.");
    private final DB x = DB.a((Object)this, "Auto send", false, "Automatically sends packets after a limit is reached");
    private final DF J = DF.a(this, "Send threshold", "#", "", 0.0, 50.0, 100.0, 1.0, "Allows you to choke your packets for a custom set limit.\nAfter the limit is reached, all packets will be sent.\nNOTE: 0 = No Limit");
    public ef_0 w;
    private int I;
    private e2 v;
    private final Queue<ck_0> F = new ArrayDeque<ck_0>();
    private boolean D = false;
    private boolean u = false;
    private boolean B = false;

    public yv_0() {
        super("Blink", 8919359, CQ.f, "Chokes packets until disabled.");
        this.w = ds_2.r();
        this.x.a(new ds_0[]{this.J});
        this.a(this.A, this.K, this.H, this.y, this.x, this.J);
    }

    @Override
    public boolean n() {
        return true;
    }

    @Override
    public void a(kO kO2) {
        dx_1 dX2 = kO2.getGuiScreen();
        if (dX2.a(A5.O) || dX2.a(A5.cn) || dX2.a(A5.B)) {
            super.d(false);
        }
    }

    @Override
    public void a(kx_0 kx2) {
        if (!this.H.u().booleanValue() || this.E.isEmpty()) {
            return;
        }
        ds_2.M().a(1.0);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.5f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDepthMask((boolean)false);
        double d3 = this.w.m();
        double d22 = this.w.n();
        double d32 = this.w.j();
        boolean bl = true;
        Iterator<oC> iterator = this.E.iterator();
        while (true) {
            if (!iterator.hasNext()) {
                GL11.glDepthMask((boolean)true);
                GL11.glEnable(2929);
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
                ds_2.M().b(1.0);
                return;
            }
            oC oC2 = iterator.next();
            Color color = Color.RED;
            if (bl) {
                color = Color.YELLOW;
                bl = false;
            }
            ac_1.a(oC2.b - 0.1, oC2.a, oC2.d - 0.1, 0.2, 0.0, 0.2, 1.0, Color.BLACK, color, d3, d22, d32);
        }
    }

    private boolean a(fn_0 fn2) {
        return fn2.a().getClass().toString().contains("play.server") || fn2.a().toString().contains("SPacket");
    }
}

