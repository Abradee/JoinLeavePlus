/*    */ package me.abradee.joinLeavePlus.Commands;
/*    */ 
/*    */ import net.kyori.adventure.text.Component;
/*    */ import net.kyori.adventure.text.TextComponent;
/*    */ import net.kyori.adventure.text.format.NamedTextColor;
/*    */ import net.kyori.adventure.text.format.TextColor;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.command.Command;
/*    */ import org.bukkit.command.CommandExecutor;
/*    */ import org.bukkit.command.CommandSender;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AboutCommand
/*    */   implements CommandExecutor
/*    */ {
/*    */   public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
/* 28 */     String version = JavaPlugin.getProvidingPlugin(getClass()).getDescription().getVersion();
/*    */     
/* 30 */     TextComponent textComponent = Component.text("===JoinLeavePlus===\n\tAbout Plugin:\n\tVersion: " + version + "\n\tA paper plugin that adds the ability to customize your join, leave, and first time join messages on your server using MiniMessage and legacy color codes!\tThe full list is at /help joinleaveplus.\n", (TextColor)NamedTextColor.YELLOW);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     if (sender instanceof Player) { Player p = (Player)sender;
/* 40 */       p.sendMessage((Component)textComponent); }
/*    */     else
/* 42 */     { Bukkit.getConsoleSender().sendMessage((Component)textComponent); }
/*    */ 
/*    */     
/* 45 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\cptns\Downloads\JoinLeavePlus-1.7.jar!\me\abradee\joinLeavePlus\Commands\AboutCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */