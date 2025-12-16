package org.achymake.forgivingvoid.listeners;

import org.achymake.forgivingvoid.ForgivingVoid;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.plugin.PluginManager;

public class EntityDamage implements Listener {
    private ForgivingVoid getInstance() {
        return ForgivingVoid.getInstance();
    }
    private PluginManager getPluginManager() {
        return getInstance().getPluginManager();
    }
    public EntityDamage() {
        getPluginManager().registerEvents(this, getInstance());
    }
    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        if (!event.getCause().equals(EntityDamageEvent.DamageCause.VOID))return;
        if (getInstance().getConfig().getBoolean("void.cancel-damage")) {
            event.setCancelled(true);
        }
        var entity = event.getEntity();
        var location = entity.getLocation();
        var world = entity.getWorld();
        if (world.getEnvironment().equals(World.Environment.NORMAL)) {
            location.setY(getInstance().getConfig().getInt("void.overworld"));
        } else if (world.getEnvironment().equals(World.Environment.NETHER)) {
            location.setY(getInstance().getConfig().getInt("void.nether"));
        } else if (world.getEnvironment().equals(World.Environment.THE_END)) {
            location.setY(getInstance().getConfig().getInt("void.end"));
        }
        entity.teleport(location);
    }
}