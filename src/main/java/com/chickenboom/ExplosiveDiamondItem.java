package com.chickenboom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import java.util.List;

/**
 * EXPLOSIVE DIAMOND ITEM - The star of our mod!
 * 
 * This class defines what happens when you use the explosive diamond.
 * It "extends Item" which means it inherits all the basic item behavior
 * from Minecraft, and we just add our custom explosion logic.
 * 
 * TEACHING POINT: This is called "inheritance" - we build upon existing code
 * instead of writing everything from scratch.
 */
public class ExplosiveDiamondItem extends Item {
    
    // ========== CONFIGURATION CONSTANTS ==========
    // These are like "settings" you can easily change to modify the mod's behavior
    
    /**
     * SEARCH_RADIUS - How far (in blocks) to look for chickens
     * 
     * Try changing this to 5.0 for a smaller range, or 20.0 for a bigger range!
     * The "final" keyword means this value can't be changed while the game runs.
     */
    private static final double SEARCH_RADIUS = 10.0;
    
    /**
     * EXPLOSION_POWER - How strong the explosion is (0-10+)
     * 
     * 2.0 = Small explosion (like a creeper)
     * 5.0 = Big explosion (like TNT)
     * 10.0 = HUGE explosion (be careful!)
     */
    private static final float EXPLOSION_POWER = 2.0F;
    
    /**
     * BREAKS_BLOCKS - Should explosions destroy terrain?
     * 
     * false = Safe! Only chickens explode, blocks are fine
     * true = Dangerous! Blocks will be destroyed too
     */
    private static final boolean BREAKS_BLOCKS = false;
    
    /**
     * CONSTRUCTOR - This runs when we create a new Explosive Diamond
     * 
     * @param properties - The item's properties (like durability, stack size, etc.)
     * 
     * TEACHING POINT: The "super" keyword calls the parent class's constructor.
     * It's like saying "do everything a normal Item does, then add our special behavior"
     */
    public ExplosiveDiamondItem(Properties properties) {
        super(properties);
    }
    
    /**
     * USE METHOD - This runs when you right-click with the item!
     * 
     * @param level - The world/dimension the player is in
     * @param player - The player who used the item
     * @param hand - Which hand they used (main or off-hand)
     * @return InteractionResult - Did the action succeed?
     * 
     * The @Override annotation means we're replacing the default "use" behavior
     * with our custom chicken-exploding behavior!
     */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        // Get the item the player is holding
        ItemStack itemStack = player.getItemInHand(hand);
        
        // DEBUG: Log that the item was used
        System.out.println("Explosive Diamond used by " + player.getName().getString());
        
        // IMPORTANT: Only run on the server side!
        // Minecraft has two "sides": client (what you see) and server (the actual game logic)
        // We only want to explode chickens once, not twice!
        if (!level.isClientSide()) {
            System.out.println("Running on server side");
            // Get the player's current position in the world (x, y, z coordinates)
            Vec3 playerPos = player.position();
            
            // Create an invisible "box" around the player to search for chickens
            // AABB = Axis-Aligned Bounding Box (a 3D rectangle)
            // We make it by defining two opposite corners of the box
            AABB searchBox = new AABB(
                playerPos.x - SEARCH_RADIUS, playerPos.y - SEARCH_RADIUS, playerPos.z - SEARCH_RADIUS,
                playerPos.x + SEARCH_RADIUS, playerPos.y + SEARCH_RADIUS, playerPos.z + SEARCH_RADIUS
            );
            
            // Find all chickens inside our search box
            // List<Chicken> = A list that can hold multiple Chicken objects
            // getEntitiesOfClass = "Give me all entities of this type in this area"
            List<Chicken> chickens = level.getEntitiesOfClass(Chicken.class, searchBox);
            
            // DEBUG: Log how many chickens we found
            System.out.println("Found " + chickens.size() + " chickens within " + SEARCH_RADIUS + " blocks");
            
            // Loop through each chicken we found and make it explode!
            // "for (Chicken chicken : chickens)" means "for each chicken in the chickens list"
            for (Chicken chicken : chickens) {
                // Get this chicken's position
                Vec3 chickenPos = chicken.position();
                
                // DEBUG: Log that we're exploding a chicken
                System.out.println("Exploding chicken at " + chickenPos);
                
                // Play a chicken hurt sound before the explosion (for drama!)
                // null = everyone nearby can hear it
                // chickenPos.x, y, z = where to play the sound
                // SoundEvents.CHICKEN_HURT = which sound to play
                // 1.0F = volume (0.0 to 1.0)
                // 1.0F = pitch (0.5 = low, 2.0 = high)
                level.playSound(
                    null,
                    chickenPos.x, chickenPos.y, chickenPos.z,
                    SoundEvents.CHICKEN_HURT,
                    SoundSource.HOSTILE,
                    1.0F,
                    1.0F
                );
                
                // Decide if the explosion should break blocks
                // This is a "ternary operator": condition ? ifTrue : ifFalse
                // It's like a shorthand if-statement in one line
                Level.ExplosionInteraction blockInteraction = BREAKS_BLOCKS 
                    ? Level.ExplosionInteraction.MOB    // If true, blocks can break
                    : Level.ExplosionInteraction.NONE;  // If false, blocks are safe
                
                // CREATE THE EXPLOSION! 💥
                // null = no specific entity caused it
                // chickenPos = where to explode
                // EXPLOSION_POWER = how big the explosion is
                // blockInteraction = should it break blocks?
                level.explode(
                    null,
                    chickenPos.x, chickenPos.y, chickenPos.z,
                    EXPLOSION_POWER,
                    blockInteraction
                );
                
                // Remove the chicken from the game (it exploded!)
                chicken.remove(Entity.RemovalReason.KILLED);
            }
            
            // Note: Durability removed for now to get mod working
            // Will add back later with correct Minecraft 1.21 API
            // itemStack.hurtAndBreak(1, player, player.getEquipmentSlotForItem(itemStack));
        }
        
        // Tell Minecraft the action was successful
        // This makes the hand swing animation play
        return InteractionResultHolder.success(itemStack);
    }
}
