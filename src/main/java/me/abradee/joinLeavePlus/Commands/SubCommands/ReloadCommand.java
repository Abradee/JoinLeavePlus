/*    */ package me.abradee.joinLeavePlus.Commands.SubCommands;
/*    */ 
/*    */ import me.abradee.joinLeavePlus.Commands.SubCommand;
/*    */ import me.abradee.joinLeavePlus.JoinLeavePlus;
/*    */ import net.kyori.adventure.text.Component;
/*    */ import net.kyori.adventure.text.format.NamedTextColor;
/*    */ import net.kyori.adventure.text.format.TextColor;
/*    */ import org.bukkit.command.CommandSender;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReloadCommand
/*    */   implements SubCommand
/*    */ {
/*    */   private static final String PERMISSION = "joinleaveplus.reload";
/*    */   private final JoinLeavePlus plugin;
/*    */   
/*    */   public ReloadCommand(JoinLeavePlus plugin) {
/* 22 */     this.plugin = plugin;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 27 */     return "reload";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getDescription() {
/* 32 */     return "Reloads the plugin configuration files.";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getSyntax() {
/* 37 */     return "/jlp reload";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getPermission() {
/* 42 */     return "joinleaveplus.reload";
/*    */   }
/*    */ 
/*    */   
/*    */   public void execute(CommandSender sender, String[] args) {
/* 47 */     if (!sender.hasPermission(getPermission())) {
/* 48 */       sender.sendMessage((Component)Component.text("You do not have permission to reload the configuration.", (TextColor)NamedTextColor.RED));
/*    */       
/*    */       return;
/*    */     } 
/*    */     try {
/* 53 */       this.plugin.reloadConfig();
/* 54 */       sender.sendMessage((Component)Component.text("JoinLeavePlus configuration reloaded successfully!", (TextColor)NamedTextColor.GREEN));
/* 55 */     } catch (Exception e) {
/* 56 */       this.plugin.getLogger().severe("Failed to reload configuration: " + e.getMessage());
/* 57 */       sender.sendMessage((Component)Component.text("An error occurred while reloading the configuration. Check console.", (TextColor)NamedTextColor.RED));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\cptns\Downloads\JoinLeavePlus-1.7.jar!\me\abradee\joinLeavePlus\Commands\SubCommands\ReloadCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */