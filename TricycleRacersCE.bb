; Tricycle Racers CE
; Based on a decompilation from 2026-12-08 03:33:24
Dialect "secure"

Include "Include/AlphaGUI.bb"
Include "Include/Scancodes.bb"

Include "Components/screenmode.bb"
Include "Components/fade.bb"
Include "Components/language.bb"
Include "Components/object.bb"
Include "Components/light.bb"
Include "Components/world.bb"
Include "Components/tree.bb"
Include "Components/bezier.bb"
Include "Components/track.bb"
Include "Components/map.bb"
Include "Components/game.bb"
Include "Components/particle.bb"
Include "Components/emitter.bb"
Include "Components/powerup.bb"
Include "Components/bullet.bb"
Include "Components/weapon.bb"
Include "Components/player.bb"
Include "Components/winner.bb"
Include "Components/menu.bb"
Include "Components/editor.bb"

AppTitle("Tricycle Racers CE", "")
HidePointer()
alphamousepointerhide = 0

SeedRnd(MilliSecs())

; this is the gameplay "tick rate"
gamefps = 50

screenmodenew()
languagenew("Language\0")

Collisions(2, 1, 2, 2)
Collisions(2, 3, 2, 2)
Collisions(2, 4, 2, 2)

loadingscreen()
music = LoadSound("sounds\music.ogg")
LoopSound(music)
Repeat
    Select menunew()
        Case 0
            end()
        Case 1
            editornew()
        Case 2
            gamenew(0)
        Case 3
            gamenew(1)
    End Select
Forever