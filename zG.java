/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.awt.Color;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import manthe.A5;
import manthe.AO;
import manthe.CQ;
import manthe.DB;
import manthe.DD;
import manthe.DF;
import manthe.DX;
import manthe.d0_0;
import manthe.dr_1;
import manthe.ds_0;
import manthe.ds_2;
import manthe.dy_0;
import manthe.ej_0;
import manthe.fG;
import manthe.fk_0;
import manthe.mD;
import manthe.pb_0;
import manthe.rh_0;
import manthe.y5;
import org.lwjgl.util.vector.Vector2f;

public class zG
extends y5 {
    private final pb_0 w = new pb_0("Legit");
    private final pb_0 J = new pb_0("Blatant");
    private final DB N = DB.a((Object)this, "Tower", false, "Builds a tower upwards when you're standing still.");
    private final DB Q = DB.a((Object)this, "Block Count", false, "Renders your block count on\nthe center of your screen.\nBlatant counts inventory.");
    private final DB C = DB.a((Object)this, "Stop Motion", false, "Force stops your motion to tower.");
    private final DB x = DB.a((Object)this, "Stop Sprinting", false, "Stops you from sprinting when scaffolding.\nThis is required to bypass AAC/GWEN");
    private final DB K = DB.a((Object)this, "Whitelist Only", false, "Only activates scaffold when\nwhitelisted blocks are held.");
    private final DB z = DB.a((Object)this, "Use blacklist", true, "Scaffold will not use these blocks for scaffolding");
    private final DF D = DF.a(this, "Delay", "#", "ms", 0.0, 100.0, 500.0, 50.0, "Blatant scaffold place delay.");
    private final dy_0 H = dy_0.a((Object)this, "Sneak delay", "#", "", 0.0, 100.0, 200.0, 500.0, 1.0, "Delay until standing after sneaking");
    private final DD P = DD.a((Object)this, "scaffold-allowedblocks", "Held whitelist", DD.m, new mD("blocks"));
    private final DD M = DD.a((Object)this, "scaffold-blacklist", "Block blacklist", DD.n, new mD[0]);
    private final DX F = DX.a((Object)this, "Mode", "Legit - Automatically shifts at edge of block when backwards (fastbridge)\nBlatant - Automatically place blocks under you", this.w, this.w, this.J);
    private final AO y = new AO();
    private final AO R = new AO();
    private final AO E = new AO();
    private final List<Integer> v = Arrays.asList(0, 6, 8, 9, 10, 11, 26, 27, 28, 31, 32, 37, 38, 39, 40, 51, 65, 66, 83, 92, 96, 120, 111, 131, 132, 171, 78, 146, 147, 148, 149, 150, 151, 154, 54, 50, 71, 64, 63, 69, 75, 76, 77, 143);
    private final List<Integer> u = Arrays.asList(23, 25, 30, 46, 52, 116, 85, 84, 103, 137, 145, 102, 160, 101, 79, 174, 145, 152, 14, 15, 16, 21, 73, 74, 163, 72, 70, 138);
    private boolean A;
    private long L;
    private boolean I;
    private Vector2f B = new Vector2f(-1337.0f, -1337.0f);
    private float G;
    private int O = -1;

    public zG() {
        super("Bridge", 49630, CQ.f, "Edit Your Bridge module \n use /bm To start the module.");
        this.N.a(new ds_0[]{this.C});
        this.K.a(new ds_0[]{this.P});
        this.z.a(new ds_0[]{this.M});
        this.J.a(true);
        this.F.a(this.N, this.x, this.D, this.H, this.z);
        this.F.a((ds_0)this.N, this.J);
        this.F.a((ds_0)this.x, this.J);
        this.F.a((ds_0)this.D, this.J);
        this.F.a((ds_0)this.z, this.J);
        this.F.a((ds_0)this.H, this.w);
        this.a(this.F, this.H, this.N, this.C, this.x, this.D, this.Q, this.K, this.P, this.z, this.M);
        ((rh_0)this.P.c()).b("Scaffold will not function unless you are currently holding an item whitelisted here");
        Iterator<Integer> iterator = this.u.iterator();
        while (iterator.hasNext()) {
            int n = iterator.next();
            this.M.b(new mD(n));
        }
        return;
    }

    public boolean V() {
        return this.N() && this.x.u() != false && this.F.v() == this.J;
    }

    public boolean U() {
        return this.F.v().equals(this.w);
    }

    @Override
    public void t() {
        Object object;
        if (!this.Q.u().booleanValue()) {
            return;
        }
        d0_0 d02 = d0_0.a(new ds_2(), ds_2.F(), ds_2.H());
        float f10 = d02.g();
        float f22 = d02.h();
        dr_1 dR2 = ds_2.m();
        int n = 0;
        int n22 = new Color(255, 0, 0).getRGB();
        if (this.F.v().equals(this.J)) {
            if (n >= 128) {
                n22 = new Color(9, 255, 198).getRGB();
            } else if (n >= 64) {
                n22 = new Color(255, 249, 18).getRGB();
            }
        } else {
            fk_0 fk2;
            object = ds_2.k();
            fG fG2 = ((ej_0)object).aG();
            if (fG2.d() && (fk2 = fG2.k()).d() && fk2.a(A5.av)) {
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

