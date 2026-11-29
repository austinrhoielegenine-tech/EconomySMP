package com.zuq3r.core.xyz.refinedev.api.scoreboard.adapter;

import java.util.List;
import org.bukkit.entity.Player;
import com.zuq3r.core.xyz.refinedev.api.scoreboard.component.TitleComponent;

public interface ScoreboardAdapter {
   int getLineUpdateTicks(Player var1);

   TitleComponent getTitle(Player var1);

   List<String> getLines(Player var1);
}
