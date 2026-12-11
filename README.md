# Tricycle Racers CE

Tricycle Racers, a.k.a. Trike Racers or Трёхколёсники, is a PC racing game developed by Jeppe Nielsen
and published by Idigicon Ltd in 2005. It was made using Blitz3D 1.90, a rather old version of the engine.

*put a screenshot here or something eventually*

This repo contains both a decompilation of the game as it was when it was published, and also a modded version,
which fixes some bugs, and adds new features. The **`decomp`** branch contains the raw decompilation, as it was
created by [B3DDecomp](https://github.com/juanjp600/B3DDecomp). The **`master`** branch contains the modded version,
built on top of the decompilation.

## Progress

- Fixed the sound volume slider as it did nothing before
- Added the music from the Alawar (RU) release of the game
- Added a volume control for the music
- Added a new playable character (hello!)

## Goals

I've created this repo with a few things in mind, namely:
- Fixing issues with the original game
- Preserving the game in the form it was in
- Adding new features that seem like they fit the vision

There are a few specific goals that I have, listed here in no particular order:
- Fix animation issues running the game at high refresh rates
- Extend multiplayer in some way (4-player splitscreen? LAN/Online?)
- Allow people to add new playable characters instead of replacing existing ones
- Add sounds to the booster powerups
  
**For additional information, check the issue tracker.**

## Building

The game should build properly with the latest version of Blitz3D, 1.118, and it might even build properly in the
various forks of the engine, such as Blitz3D-NG and Blitz3D-TSS, but I haven't tried it. Run `TricycleRacersCE.bb`
and it should work. There are no userlibs required.

## License

Tricycle Racers is abandonware, as the Jeppe Nielsen sold the rights to the game to Idigicon, which has since gone
defunct as of May 2013. This effectively means the game has been orphaned, which leaves it in an interesting sort of
limbo. Due to the nature of this, and since this isn't really *mine* to ascribe a license to, this project does not
have any license attached to it, which is intentional. Given the circumstances, I'm comfortable publishing this code,
but I have no intention to take credit for the original work.

TL;DR: It's not mine, I can't decide that.

## Personal Note

I was inspired to create this repo, and this mod, after watching a [Socpens video](https://www.youtube.com/watch?v=nHxS3Wo4q48) about it, and it immediately resonated with me. Yes, it's a silly
game (some might even call it shovelware), but it stands out to me, because like many games like it from the era, it has
***soul***. To me, it's a perfect example of creating something because you want to create something, not driven by profit or
otherwise. This is increasingly relevant in today's world, unfortunately. There are so many games out there, where
someone had an idea, and decided to make it happen, regardless of skill or experience. We should appreciate them!

Thanks to Jeppe for making such a silly game!