package space.hugster.economy.handlers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import space.hugster.economy.managers.BoosterManager;
import space.hugster.economy.managers.BountyManager;
import space.hugster.economy.managers.CombatManager;
import space.hugster.economy.managers.CuboidManager;
import space.hugster.economy.managers.EconomyManager;
import space.hugster.economy.managers.LeaderboardManager;
import space.hugster.economy.managers.PortalManager;
import space.hugster.economy.managers.ProfileManager;
import space.hugster.economy.managers.RtpManager;
import space.hugster.economy.managers.TeamManager;
import space.hugster.economy.managers.TeleportManager;
import space.hugster.economy.managers.TpaManager;
import space.hugster.economy.managers.WandManager;
import space.hugster.economy.managers.WarpManager;

@Metadata(
   mv = {2, 2, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001e\u0010\"\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001e\u0010&\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001e\u0010*\u001a\u00020)2\u0006\u0010\u0004\u001a\u00020)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001e\u0010.\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001e\u00102\u001a\u0002012\u0006\u0010\u0004\u001a\u000201@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001e\u00106\u001a\u0002052\u0006\u0010\u0004\u001a\u000205@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001e\u0010:\u001a\u0002092\u0006\u0010\u0004\u001a\u000209@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006="},
   d2 = {"Lspace/hugster/economy/handlers/ManagerHandler;", "", "<init>", "()V", "value", "Lspace/hugster/economy/managers/ProfileManager;", "profileManager", "getProfileManager", "()Lspace/hugster/economy/managers/ProfileManager;", "Lspace/hugster/economy/managers/TeamManager;", "teamManager", "getTeamManager", "()Lspace/hugster/economy/managers/TeamManager;", "Lspace/hugster/economy/managers/BountyManager;", "bountyManager", "getBountyManager", "()Lspace/hugster/economy/managers/BountyManager;", "Lspace/hugster/economy/managers/TeleportManager;", "teleportManager", "getTeleportManager", "()Lspace/hugster/economy/managers/TeleportManager;", "Lspace/hugster/economy/managers/LeaderboardManager;", "leaderboardManager", "getLeaderboardManager", "()Lspace/hugster/economy/managers/LeaderboardManager;", "Lspace/hugster/economy/managers/CombatManager;", "combatManager", "getCombatManager", "()Lspace/hugster/economy/managers/CombatManager;", "Lspace/hugster/economy/managers/CuboidManager;", "cuboidManager", "getCuboidManager", "()Lspace/hugster/economy/managers/CuboidManager;", "Lspace/hugster/economy/managers/WarpManager;", "warpManager", "getWarpManager", "()Lspace/hugster/economy/managers/WarpManager;", "Lspace/hugster/economy/managers/WandManager;", "wandManager", "getWandManager", "()Lspace/hugster/economy/managers/WandManager;", "Lspace/hugster/economy/managers/EconomyManager;", "economyManager", "getEconomyManager", "()Lspace/hugster/economy/managers/EconomyManager;", "Lspace/hugster/economy/managers/TpaManager;", "tpaManager", "getTpaManager", "()Lspace/hugster/economy/managers/TpaManager;", "Lspace/hugster/economy/managers/RtpManager;", "rtpManager", "getRtpManager", "()Lspace/hugster/economy/managers/RtpManager;", "Lspace/hugster/economy/managers/BoosterManager;", "boosterManager", "getBoosterManager", "()Lspace/hugster/economy/managers/BoosterManager;", "Lspace/hugster/economy/managers/PortalManager;", "portalManager", "getPortalManager", "()Lspace/hugster/economy/managers/PortalManager;", "Economy"}
)
public final class ManagerHandler {
   @NotNull
   private ProfileManager profileManager = new ProfileManager();
   @NotNull
   private TeamManager teamManager = new TeamManager();
   @NotNull
   private BountyManager bountyManager = new BountyManager();
   @NotNull
   private TeleportManager teleportManager = new TeleportManager();
   @NotNull
   private LeaderboardManager leaderboardManager = new LeaderboardManager();
   @NotNull
   private CombatManager combatManager = new CombatManager();
   @NotNull
   private CuboidManager cuboidManager = new CuboidManager();
   @NotNull
   private WarpManager warpManager = new WarpManager();
   @NotNull
   private WandManager wandManager = new WandManager();
   @NotNull
   private EconomyManager economyManager = new EconomyManager();
   @NotNull
   private TpaManager tpaManager = new TpaManager();
   @NotNull
   private RtpManager rtpManager = new RtpManager();
   @NotNull
   private BoosterManager boosterManager = new BoosterManager();
   @NotNull
   private PortalManager portalManager = new PortalManager();

   @NotNull
   public final ProfileManager getProfileManager() {
      return this.profileManager;
   }

   @NotNull
   public final TeamManager getTeamManager() {
      return this.teamManager;
   }

   @NotNull
   public final BountyManager getBountyManager() {
      return this.bountyManager;
   }

   @NotNull
   public final TeleportManager getTeleportManager() {
      return this.teleportManager;
   }

   @NotNull
   public final LeaderboardManager getLeaderboardManager() {
      return this.leaderboardManager;
   }

   @NotNull
   public final CombatManager getCombatManager() {
      return this.combatManager;
   }

   @NotNull
   public final CuboidManager getCuboidManager() {
      return this.cuboidManager;
   }

   @NotNull
   public final WarpManager getWarpManager() {
      return this.warpManager;
   }

   @NotNull
   public final WandManager getWandManager() {
      return this.wandManager;
   }

   @NotNull
   public final EconomyManager getEconomyManager() {
      return this.economyManager;
   }

   @NotNull
   public final TpaManager getTpaManager() {
      return this.tpaManager;
   }

   @NotNull
   public final RtpManager getRtpManager() {
      return this.rtpManager;
   }

   @NotNull
   public final BoosterManager getBoosterManager() {
      return this.boosterManager;
   }

   @NotNull
   public final PortalManager getPortalManager() {
      return this.portalManager;
   }
}
