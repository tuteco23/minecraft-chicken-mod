#!/bin/bash

# Change this to YOUR Windows username
WINDOWS_USER="User"

# Change this to your CurseForge instance name (e.g., "1.20.1 Forge", "My Modpack", etc.)
# To find it: Open CurseForge -> My Modpacks -> look at the instance name
CURSEFORGE_INSTANCE="tuteco23"

echo "Building mod..."
./gradlew build

echo "Copying to CurseForge Minecraft instance: $CURSEFORGE_INSTANCE"
cp build/libs/chickenexplosion-1.0.0.jar "/mnt/c/Users/$WINDOWS_USER/curseforge/minecraft/Instances/$CURSEFORGE_INSTANCE/mods/"

echo "Done! Restart Minecraft to see changes."
