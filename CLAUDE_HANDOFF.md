# Gunt — Claude handoff

Last updated: 2026-12-26 (after successful CI build)

Repository: https://github.com/rom440/Gunt  
Default branch: `main`  
Gradle project directory: `gunt-template-1.21.11/`  
Target: Minecraft Java 1.21.11, Fabric, Java 21 bytecode.

## Read this before editing

The user is continuing the Gunt project with both ChatGPT and Claude. Inspect the current repository state and recent commits before changing anything. Do not recreate the project or overwrite existing work. Do not remove temporary test code until the user specifically asks.

## Temporary entity and /summon work

The main branch now contains a temporary entity registration intended to make Minecraft's built-in summon command work:

```
/summon gunt:gunt
/summon gunt:gunt ~ ~ ~
```

Files added:
- `src/main/java/com/rom440/gunt/entity/GuntEntity.java` — temporary PathfinderMob with 80 health, movement speed 0.22, follow range 32; currently wanders slowly and looks at nearby players. No stalking, peeking, chase, or attack AI yet.
- `src/main/java/com/rom440/gunt/entity/GuntEntityTypes.java` — registers the entity type as `gunt:gunt`, category MONSTER, hitbox size 1.5 × 6.0 blocks, and default attributes.
- `src/client/java/com/rom440/gunt/client/state/GuntEntityRenderState.java` — temporary render state.
- `src/client/java/com/rom440/gunt/client/model/GuntModelLayers.java` — model-layer registration.
- `src/client/java/com/rom440/gunt/client/model/GuntEntityModel.java` — hand-built six-block-tall placeholder humanoid model. The layer is 1024 × 1024 because the existing `assets/gunt/textures/entity/gunt.png` was checked to be 1024 × 1024.
- `src/client/java/com/rom440/gunt/client/renderer/GuntEntityRenderer.java` — renderer points to the existing Gunt texture.

Existing files updated:
- `src/main/java/com/rom440/gunt/Gunt.java` — registers the entity and attributes at startup.
- `src/client/java/com/rom440/gunt/client/GuntClient.java` — registers the model layer and renderer.
- `gradle.properties` — `loader_version=0.19.5`.
- `fabric.mod.json` already declares `fabricloader >=0.19.5`.

Important: `/summon` is Minecraft's built-in command, not a custom command written by this mod. The command becomes available for this ID when the entity type is registered. The user plans to remove or disable this test access later; keep it until the user asks. Do not attempt to remove Minecraft's global `/summon` command.

## Visual target supplied by the user

The user shared a visual reference for the intended final Gunt appearance. Use that image as the design target when improving the model:
- Very tall, extremely lanky humanoid silhouette.
- Oversized, slightly tilted rough/skull-like head.
- Dark eye sockets with small glowing white eyes.
- Wide dark mouth with visible teeth.
- Narrow, gaunt torso; very long arms and legs.
- Worn gray-brown surface with dark red distressed markings.

The current hand-built model is only a temporary placeholder. The user explicitly wants to KEEP the current `/summon gunt:gunt` test entity and command for now. The user plans to improve the model's appearance with Claude later. Do not remove or disable the summon test unless the user asks.

## Validation still required

- GitHub Actions build PASSED for commit `adb079df099caa19ebcd1c9dfa6cf8a79c9a9ff9` (run #18, 2026-12-26). Artifact name: `Gunt-Mod`.
- Still test the actual game on Minecraft 1.21.11 and Fabric Loader 0.19.5. The successful CI build proves compilation and artifact upload, not runtime compatibility.
- Test whether the texture UVs look correct with the temporary model. The current model is a hand-built placeholder and does not reuse the full Blockbench geometry/UV mapping.
- Confirm the monster is visible in-world and that `/summon gunt:gunt` creates it.
- The existing Blockbench model `assets/gunt/geckolib/models/entity/Gunt.geo.bbmodel`, animation JSON, and `normal_glowmask.png` are still assets only. They are not yet wired into GeckoLib or the placeholder renderer.
- No spawn egg has been added yet.
- The temporary behavior is not the intended horror AI.

## CI/build context

- `.github/workflows/build.yml` runs Gradle from `gunt-template-1.21.11/`.
- Workflow uses Java 25 to run Gradle; Java compile target remains Java 21.
- Previously removed `withSourcesJar()` to aim for a single main JAR.

## Project constraints and user preferences

- Work only on Gunt in this repository. Do not add the unrelated Pearl Phase project.
- User uses Legacy Launcher and wants Minecraft Java 1.21.11 with standard Fabric setup.
- Prefer complete integrated files and inspect files before replacing them.
- Clearly distinguish code that was added from code that has actually been built or tested.
