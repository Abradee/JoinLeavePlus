/*    */ package me.abradee.joinLeavePlus.Commands.SubCommands;
/*    */ 
/*    */ import me.abradee.joinLeavePlus.Commands.SubCommand;
/*    */ import me.abradee.joinLeavePlus.GUI.ConfigGui;
/*    */ import net.kyori.adventure.text.Component;
/*    */ import net.kyori.adventure.text.TextComponent;
/*    */ import net.kyori.adventure.text.event.ClickEvent;
/*    */ import net.kyori.adventure.text.event.HoverEvent;
/*    */ import net.kyori.adventure.text.event.HoverEventSource;
/*    */ import net.kyori.adventure.text.format.NamedTextColor;
/*    */ import net.kyori.adventure.text.format.TextColor;
/*    */ import net.kyori.adventure.text.format.TextDecoration;
/*    */ import org.bukkit.command.CommandSender;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ConfigCommand
/*    */   implements SubCommand
/*    */ {
/*    */   private static final String PERMISSION = "joinleaveplus.config";
/*    */   private final ConfigGui configGui;
/*    */   
/*    */   public ConfigCommand(@Nullable ConfigGui configGui) {
/* 30 */     this.configGui = configGui;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 35 */     return "config";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getDescription() {
/* 40 */     return "Opens the in-game configuration menu.";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getSyntax() {
/* 45 */     return "/jlp config";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getPermission() {
/* 50 */     return "joinleaveplus.config";
/*    */   }
/*    */   
/*    */   public void execute(CommandSender sender, String[] args) {
/*    */     Player player;
/* 55 */     if (sender instanceof Player) { player = (Player)sender; }
/* 56 */     else { sender.sendMessage((Component)Component.text("The configuration menu can only be opened in-game.", (TextColor)NamedTextColor.RED));
/*    */       
/*    */       return; }
/*    */     
/* 60 */     if (!player.hasPermission(getPermission())) {
/* 61 */       player.sendMessage((Component)Component.text("You do not have permission to edit the configuration.", (TextColor)NamedTextColor.RED));
/*    */       
/*    */       return;
/*    */     } 
/* 65 */     if (this.configGui == null) {
/* 66 */       player.sendMessage(Component.text("ProtocolLib is required for the in-game configuration menu. ", (TextColor)NamedTextColor.RED)
/*    */           
/* 68 */           .append(((TextComponent)Component.text("[Download ProtocolLib]", (TextColor)NamedTextColor.AQUA, new TextDecoration[] { TextDecoration.UNDERLINED
/*    */               
/* 70 */               }).clickEvent(ClickEvent.openUrl("https://github.com/dmulloy2/ProtocolLib/releases/latest")))
/* 71 */             .hoverEvent((HoverEventSource)HoverEvent.showText((Component)Component.text("Open the ProtocolLib download page", (TextColor)NamedTextColor.YELLOW)))));
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 76 */     this.configGui.open(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\cptns\Downloads\JoinLeavePlus-1.7.jar!\me\abradee\joinLeavePlus\Commands\SubCommands\ConfigCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */