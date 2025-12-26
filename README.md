# 🐔💥 Chicken Explosion Mod - Learn Java Programming with Minecraft!

A fun Minecraft Forge mod created to teach programming basics to beginners. This mod adds an **Explosive Diamond** item that makes nearby chickens explode when used!

**Version:** 1.0.0  
**Minecraft:** 1.21.11  
**Forge:** 61.0.3  
**Java:** 21

## 🎯 What You'll Learn

This project teaches several fundamental programming concepts:

1. **Classes and Objects** - Each `.java` file is a class that defines behavior
2. **Methods/Functions** - Like `use()` that runs when you right-click
3. **Variables** - Storing data like `SEARCH_RADIUS` and `playerPos`
4. **Loops** - The `for` loop that iterates through each chicken
5. **Conditionals** - The `if` statement checking client vs server
6. **Object-Oriented Programming** - Inheritance (our item extends Minecraft's Item class)
7. **Lambda Expressions** - Modern Java syntax for creating objects
8. **Constants** - Using `final` to create unchangeable configuration values

## 📋 Prerequisites

Before you start, you need:

- **Java 21** - [Download from Adoptium](https://adoptium.net/temurin/releases/?version=21) or use sdkman
- **Minecraft Java Edition 1.21.11** with Forge installed
- **CurseForge App** (recommended) or Minecraft Launcher with Forge profile
- A text editor or IDE (IntelliJ IDEA Community Edition is recommended)

## 🚀 Getting Started

### Step 1: Install Java 21

This mod requires Java 21 (not Java 17 or 8). Check your version:

```bash
java -version
```

If you need Java 21:
- **With sdkman** (recommended): `sdk install java 21.0.9-tem && sdk default java 21.0.9-tem`
- **Direct download**: [Adoptium Temurin 21](https://adoptium.net/temurin/releases/?version=21)

### Step 2: Setup the Project

Open a terminal in this folder and run:

```bash
# On Linux/Mac/WSL:
./gradlew build

# On Windows:
gradlew.bat build
```

This will download all the required Minecraft and Forge files. **This may take 10-20 minutes the first time!**

### Step 3: Deploy to CurseForge (Recommended)

If you're using CurseForge (most common setup):

1. **Edit the deployment script:**
   ```bash
   nano deploy.sh  # or use any text editor
   ```
   
2. **Update these lines:**
   ```bash
   WINDOWS_USER="YourWindowsUsername"
   CURSEFORGE_INSTANCE="your-instance-name"
   ```

3. **Deploy the mod:**
   ```bash
   ./deploy.sh
   ```

The mod will be copied to: `C:\Users\YourUser\curseforge\minecraft\Instances\your-instance\mods\`

### Step 4: Launch and Test

1. **Open CurseForge** and select your Minecraft 1.21.11 instance
2. **Click Play** - the mod should appear in the mods list
3. **In Minecraft:**
   - Start a new Creative world
   - Open inventory (press `E`)
   - Search for "Explosive Diamond"
   - Get chicken spawn eggs
   - Right-click with the diamond near chickens
   - Watch them explode! 💥🐔

### Alternative: Manual Installation

Copy the built JAR to your mods folder:

```bash
# For standard Minecraft launcher:
cp build/libs/chickenexplosion-1.0.0.jar ~/.minecraft/mods/

# For Windows (from WSL):
cp build/libs/chickenexplosion-1.0.0.jar /mnt/c/Users/YourUser/AppData/Roaming/.minecraft/mods/
```

## 📚 Understanding the Code

All Java files have **detailed educational comments** explaining every line! Open them in your IDE to learn.

### Main Mod File (`ChickenExplosionMod.java`)

This is the entry point of your mod. The `@Mod` annotation tells Forge "This is a mod!"

**Key concepts:**
- `MOD_ID` - Unique identifier for your mod
- `DeferredRegister` - Tells Forge what items to add
- Constructor - Runs when Minecraft loads the mod

### Item Registration (`ModItems.java`)

Where we register our custom items with Minecraft.

**Key concepts:**
- `RegistryObject<Item>` - Wrapper for our item
- Lambda expressions `() ->` - Modern Java syntax
- `.durability(10)` - Item breaks after 10 uses

### The Explosive Diamond (`ExplosiveDiamondItem.java`)

The star of the show! **Over 80 lines of educational comments** explain:

**Configuration (lines 29-55):**
- `SEARCH_RADIUS` - How far to look for chickens
- `EXPLOSION_POWER` - Size of explosion
- `BREAKS_BLOCKS` - Whether terrain is damaged

**The `use()` Method (lines 69-157):**
1. Gets player position
2. Creates a 3D search box (AABB)
3. Finds all chickens in range
4. For each chicken:
   - Plays hurt sound
   - Creates explosion
   - Removes chicken
5. Damages the item by 1 durability

## 🎓 Learning Challenges

Once you understand the basic code, try these challenges:

### Easy Challenges
1. Change the explosion radius from 10 to 20 blocks
2. Change the explosion power from 2.0 to 5.0
3. Make it work on cows instead of chickens

### Medium Challenges
4. Add a cooldown so you can only use it once every 5 seconds
5. Make different animals explode with different power
6. Add a message that tells you how many chickens exploded

### Hard Challenges
7. Create a new item that freezes animals instead of exploding them
8. Make the explosion only happen if you're sneaking (pressing Shift)
9. Add durability so the diamond breaks after 10 uses

## 📂 Project Structure

```
minecraft-chicken-mod/
├── src/main/java/com/chickenboom/
│   ├── ChickenExplosionMod.java      # Main mod file
│   ├── ModItems.java                  # Item registration
│   └── ExplosiveDiamondItem.java      # The explosive diamond logic
├── src/main/resources/
│   ├── META-INF/mods.toml             # Mod metadata
│   ├── pack.mcmeta                    # Resource pack info
│   └── assets/chickenexplosion/
│       ├── lang/en_us.json            # English translations
│       └── models/item/               # Item models
├── build.gradle                       # Build configuration
└── README.md                          # This file!
```

## 🔧 Common Issues

### "Java version mismatch" or "requires Java 21"
You need Java 21, not Java 17 or 8. Install it with sdkman or download from Adoptium.

### "NoSuchMethodError" or "NoSuchFieldError"
This means the Minecraft/Forge version doesn't match. Make sure you're using:
- Minecraft 1.21.11
- Forge 61.0.3
- Java 21

### "Mod doesn't appear in game"
1. Check you're using the correct Minecraft version (1.21.11)
2. Look at `logs/latest.log` for errors
3. Make sure Forge is installed in your instance

### "Build failed"
1. Delete `.gradle` folder: `rm -rf .gradle build`
2. Run `./gradlew build --refresh-dependencies`
3. Check you have Java 21: `java -version`

### "Gradle is taking forever!"
The first build downloads ~500MB of files. Be patient! Subsequent builds are much faster.

### "Cannot find symbol: Chicken"
In Minecraft 1.21.11, the Chicken class moved to `net.minecraft.world.entity.animal.chicken.Chicken` (note the extra `chicken` package).

## 🎮 Important Minecraft Modding Concepts

### Client vs Server (Critical!)
```java
if (!level.isClientSide()) {  // Note: it's a method in 1.21.11, not a field!
```
Minecraft runs two "sides":
- **Client**: What you see (graphics, sounds, rendering)
- **Server**: Game logic (where entities really are, health, position)

**Why this matters:** If you don't check `isClientSide()`, your code runs twice - once on client, once on server. This causes duplicate explosions, items, etc.

### Entity Lists and Generics
```java
List<Chicken> chickens = level.getEntitiesOfClass(Chicken.class, searchBox);
```
- `List<Chicken>` - A list that can only hold Chicken objects (type safety)
- `getEntitiesOfClass()` - Searches for all entities of a specific type in an area
- `searchBox` - An AABB (Axis-Aligned Bounding Box) defining the search area

### 3D Coordinates (Vec3)
```java
Vec3 playerPos = player.position();
// playerPos.x = east/west
// playerPos.y = up/down (height)
// playerPos.z = north/south
```
Everything in Minecraft exists in 3D space. `Vec3` is a vector with x, y, z coordinates.

### Forge Registries (1.21.11 Specific)
```java
DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
```
In 1.21.11, use `ForgeRegistries.ITEMS` instead of `Registries.ITEM` (the API changed).

## 🌟 Next Steps

After mastering this mod, you can try:

1. Adding more custom items
2. Creating custom blocks
3. Adding crafting recipes
4. Creating custom mobs
5. Adding new game mechanics

## 📖 Resources

- [Forge Documentation](https://docs.minecraftforge.net/)
- [Minecraft Forge Forums](https://forums.minecraftforge.net/)
- [Java Programming Tutorial](https://www.w3schools.com/java/)

## 🤝 Credits

Created as a learning project for a future programmer! Keep coding and have fun! 🚀

---

**Remember**: Every programmer started exactly where you are now. Don't worry if things don't make sense immediately - programming is a skill you build over time. Have fun, experiment, and don't be afraid to break things!
