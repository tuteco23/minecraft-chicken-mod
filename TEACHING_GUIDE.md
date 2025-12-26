# 👨‍🏫 Teaching Guide for the Chicken Explosion Mod

This guide is for the mentor (Uncle) to help structure the teaching sessions.

**Important:** This mod uses Minecraft 1.21.11 with Forge 61.0.3 and Java 21. The code includes extensive educational comments - encourage your nephew to read them!

## 🎯 Teaching Session Plan

### Session 1: Understanding the Basics (30-45 mins)

**Goal**: Get the mod running and understand what we built

1. **Setup Together**
   - Install Java 21 (not 17!) - use sdkman or download from Adoptium
   - Verify: `java -version` should show 21.x.x
   - Run `./gradlew build` together (explain it's downloading Minecraft + Forge)
   - Edit `deploy.sh` with Windows username and CurseForge instance name
   - Run `./deploy.sh` to install the mod
   - Launch Minecraft 1.21.11 via CurseForge
   - Test it in creative mode

2. **Explore the Code Structure**
   - Open the project in an IDE (IntelliJ IDEA Community recommended)
   - Show the folder structure:
     ```
     src/main/java/com/chickenboom/    ← Our Java code
     src/main/resources/               ← Config files, textures, sounds
     build.gradle                      ← Build configuration
     ```
   - Explain: "Each `.java` file is like a recipe that tells the computer what to do"
   - **Point out the comments!** Every file has detailed explanations

3. **Key Concept: Classes**
   ```java
   public class ExplosiveDiamondItem extends Item {
   ```
   - **Analogy**: "A class is like a blueprint for building something"
   - "Our ExplosiveDiamondItem is a blueprint that extends (builds upon) Minecraft's Item blueprint"
   - Show how we inherit all of Item's behavior and just add our explosion logic

### Session 2: Understanding Variables and Methods (30-45 mins)

**Goal**: Learn about storing data and actions

1. **Constants** (`ExplosiveDiamondItem.java` lines 29-55)
   ```java
   private static final double SEARCH_RADIUS = 10.0;
   ```
   - **Analogy**: "Constants are like settings you can change to modify behavior"
   - `private` = only this class can see it
   - `static` = shared by all explosive diamonds (not per-item)
   - `final` = can't be changed while the game runs
   - Show how changing `10.0` to `20.0` makes it work from farther away
   - **Exercise**: Change `EXPLOSION_POWER` from 2.0 to 5.0, run `./deploy.sh`, restart Minecraft, test!

2. **Methods/Functions** (lines 69-157)
   ```java
   public InteractionResult use(Level level, Player player, InteractionHand hand)
   ```
   - **Analogy**: "Methods are like verbs - they DO things"
   - This method runs every time you right-click
   - The name `use` tells Minecraft "run this when the player uses the item"
   - **Parameters**: Information passed to the method (level, player, hand)
   - **Return value**: `InteractionResult.SUCCESS` tells Minecraft it worked

3. **Exercise**: Add a message
   ```java
   // Add this at line 83 (after getting itemStack):
   System.out.println("💥 Explosive Diamond used by " + player.getName().getString());
   ```
   Check the Minecraft logs to see your message!

### Session 3: Conditionals and Logic (30-45 mins)

**Goal**: Learn about making decisions in code

1. **The If Statement** (line 88)
   ```java
   if (!level.isClientSide()) {  // Note: it's a method call in 1.21.11!
   ```
   - **Analogy**: "Like a traffic light - if green, go; if red, stop"
   - `!` means "not" - so this reads "if NOT client side"
   - Explain client vs server:
     - **Client**: What you see (graphics, sounds)
     - **Server**: The actual game logic
   - Simple explanation: "This makes sure explosions only happen once, not twice"

2. **The Ternary Operator** (lines 129-131)
   ```java
   Level.ExplosionInteraction blockInteraction = BREAKS_BLOCKS 
       ? Level.ExplosionInteraction.MOB 
       : Level.ExplosionInteraction.NONE;
   ```
   - **Analogy**: "A shorthand if-statement in one line"
   - Format: `condition ? ifTrue : ifFalse`
   - Read as: "If BREAKS_BLOCKS is true, use MOB, otherwise use NONE"

3. **Exercise: Add a Distance Check**
   ```java
   // Add this inside the for loop (after line 109):
   double distance = playerPos.distanceTo(chickenPos);
   if (distance > 5.0) {
       continue;  // Skip this chicken if it's too far
   }
   ```
   Now only chickens within 5 blocks explode!

### Session 4: Loops and Collections (30-45 mins)

**Goal**: Learn about repeating actions

1. **Lists/Collections** (line 103)
   ```java
   List<Chicken> chickens = level.getEntitiesOfClass(Chicken.class, searchBox);
   ```
   - **Analogy**: "A list is like a shopping list - it holds multiple items"
   - `List<Chicken>` = A list that can ONLY hold Chicken objects (type safety)
   - This list holds all the chickens we found in the search box
   - `.size()` tells you how many items are in the list

2. **For-Each Loops** (line 107)
   ```java
   for (Chicken chicken : chickens) {
   ```
   - **Analogy**: "Like saying 'for each item on my shopping list, do this'"
   - Read as: "For each chicken in the chickens list, do the following..."
   - The variable `chicken` represents the current chicken in each loop iteration
   - The loop runs once for each chicken found

3. **Exercise: Count and Report**
   ```java
   // Add this before the for loop (after line 103):
   int chickenCount = chickens.size();
   System.out.println("💥 Found " + chickenCount + " chickens to explode!");
   
   // Add this after the for loop (after line 147):
   System.out.println("✅ Exploded all " + chickenCount + " chickens!");
   ```
   Check the logs to see your messages!

### Session 5: Create Something New! (45-60 mins)

**Goal**: Apply knowledge to create a new feature

**Challenge Options** (pick based on skill level):

1. **Easy**: Make it work on cows
   - Copy the chicken code
   - Change `Chicken` to `Cow`
   - Import the Cow class

2. **Medium**: Add a cooldown timer
   - Store the last use time
   - Check if enough time has passed
   - Display a message if on cooldown

3. **Advanced**: Create a new item entirely
   - Duplicate `ExplosiveDiamondItem.java`
   - Create `FreezingEmeraldItem.java`
   - Make animals freeze (set velocity to zero) instead of explode

## 🎓 Key Programming Concepts Covered

### 1. Object-Oriented Programming
- **Classes**: Blueprints for creating objects (`ExplosiveDiamondItem`, `Chicken`)
- **Inheritance**: `extends Item` means we build upon existing code
- **Objects**: Each chicken in the game is an object created from the Chicken class
- **Encapsulation**: Using `private` to hide implementation details

### 2. Data Types
- **Primitives**:
  - `double`: Decimal numbers (10.0, 2.5) - used for coordinates
  - `int`: Whole numbers (1, 2, 3) - used for counts
  - `float`: Smaller decimals (2.0F) - used for explosion power
  - `boolean`: True or false - used for settings
- **Objects**: `Player`, `Chicken`, `Vec3`, `ItemStack`, `Level`
- **Generics**: `List<Chicken>` - type-safe collections

### 3. Control Flow
- `if` statements: Make decisions based on conditions
- `for-each` loops: Repeat actions for each item in a collection
- Ternary operator `? :`: Shorthand if-else
- Method calls: Tell other code to run

### 4. Modern Java Features (Java 21)
- **Lambda expressions**: `() -> new ExplosiveDiamondItem(...)`
- **Method references**: Passing methods as parameters
- **Final constants**: Unchangeable configuration values
- **Annotations**: `@Mod`, `@Override` - metadata for the compiler

### 5. Working with Libraries
- We use Minecraft's existing code (Forge API)
- **Analogy**: "Like using LEGO blocks someone else made to build our creation"
- Understanding API documentation and method signatures

### 6. Minecraft-Specific Concepts
- **Client vs Server**: Understanding distributed systems
- **3D Coordinates**: Working with Vec3 and AABB
- **Entity Management**: Finding, modifying, and removing entities
- **Registry System**: How Minecraft tracks all items/blocks/entities

## 💡 Teaching Tips

### Do's
- ✅ Use analogies related to things he knows (Minecraft, LEGO, recipes)
- ✅ Let him type the code (even if slowly)
- ✅ Encourage experimentation: "What happens if we change this?"
- ✅ Celebrate errors: "Errors are learning opportunities!"
- ✅ Test frequently - see changes immediately
- ✅ Keep sessions short (30-45 mins max)

### Don'ts
- ❌ Overwhelm with theory
- ❌ Move too fast - let concepts sink in
- ❌ Fix errors immediately - let him debug
- ❌ Use complex jargon without explanation
- ❌ Expect perfection

## 🐛 Common Beginner Mistakes to Expect

1. **Forgetting semicolons** (;)
   - Show error message
   - Explain: "Like forgetting a period at the end of a sentence"

2. **Mismatched brackets** { }
   - IDEs highlight these
   - Explain: "Brackets are like containers - you need to close them"

3. **Case sensitivity**
   - `chicken` ≠ `Chicken`
   - Java is picky about uppercase/lowercase

4. **Import statements missing**
   - Most IDEs auto-import (Alt+Enter in IntelliJ)
   - Show how to use IDE features

## 🎮 Fun Challenges for Later

Once comfortable with basics:

1. **Different explosion sizes for different animals**
2. **Create a GUI to configure the radius**
3. **Add achievements for exploding chickens**
4. **Make particles/effects more dramatic**
5. **Add sound effects**
6. **Create a recipe to craft the explosive diamond**

## 📚 Progression Path

After mastering this mod:

1. **Add more items** → Practice classes and registration
2. **Create custom blocks** → Learn about block states
3. **Add crafting recipes** → Work with JSON
4. **Custom mob** → Advanced OOP
5. **Mod with config file** → File I/O and data persistence
6. **Multiplayer features** → Networking basics

## 🤝 Bonding Through Code

Remember:
- This is about spending quality time together
- Programming is collaborative - pair programming is industry standard
- Share your own "war stories" from when you learned
- It's okay to say "I don't know, let's figure it out together"
- The goal is to spark interest, not create the next Mark Zuckerberg

## 🆘 When You're Stuck

Resources for both of you:
- Forge Documentation: https://docs.minecraftforge.net/
- Minecraft Forge Discord: Great community
- Stack Overflow: For general Java questions
- Your existing Java knowledge will come back faster than you think!

---

**Remember**: The best teacher is someone learning alongside them. Your "rustiness" might actually be an advantage - you can model problem-solving and researching skills!

Good luck, and have fun! 🚀
