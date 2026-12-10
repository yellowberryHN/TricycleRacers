Function weaponinit%()
    Local local0%
    Local local2%
    Local local3%
    For local0 = $00 To $14 Step $01
        Select local0
            Case $00,$01
                weaponentity(local0) = loadmesh((("Gfx\Weapon" + (Str local0)) + ".b3d"), $00)
            Case $02,$03
                weapontexture(local0) = loadtexture("Gfx\weapon2.png", $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon2.3ds", $00)
                rotatemesh(weaponentity(local0), 90.0, 0.0, 0.0)
                positionmesh(weaponentity(local0), 0.0, 0.0, 0.0)
                scalemesh(weaponentity(local0), 0.25, 0.25, 0.25)
            Case $04
                weapontexture(local0) = loadtexture("Gfx\weapon1.png", $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon4.3ds", $00)
                rotatemesh(weaponentity(local0), 180.0, 0.0, 0.0)
                scalemesh(weaponentity(local0), 0.25, 0.25, 0.25)
            Case $05
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $03)
                weaponentity(local0) = createsprite($00)
                spriteviewmode(weaponentity(local0), $02)
                rotateentity(weaponentity(local0), 90.0, 0.0, 0.0, $00)
                scalesprite(weaponentity(local0), 2.0, 2.0)
            Case $06
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon6.3ds", $00)
                rotatemesh(weaponentity(local0), 90.0, 0.0, 0.0)
                scalemesh(weaponentity(local0), 6.0, 6.0, 7.0)
                positionmesh(weaponentity(local0), 0.0, 0.15, 0.05)
            Case $07
                weapontexture(local0) = loadtexture("Gfx\weapon7.png", $03)
                weaponentity(local0) = createsphere($10, $00)
                scalemesh(weaponentity(local0), 2.0, 2.0, 2.0)
                entityblend(weaponentity(local0), $03)
            Case $08
                weaponentity(local0) = createpivot($00)
                local2 = loadanimmesh("Gfx\Weapon8.b3d", weaponentity(local0))
                rotateentity(local2, 0.0, 180.0, 0.0, $00)
                scaleentity(local2, 1.0, 1.0, 1.0, $00)
                positionentity(local2, 0.0, -1.0, 0.0, $00)
            Case $09
                weaponentity(local0) = createpivot($00)
                local2 = loadanimmesh("Gfx\Weapon9.b3d", weaponentity(local0))
                rotateentity(local2, -90.0, 0.0, 0.0, $00)
                scaleentity(local2, 0.5, 0.5, 0.5, $00)
            Case $0A
                weaponentity(local0) = createpivot($00)
                weapontexture(local0) = loadtexture("Gfx\weapon10.png", $01)
                local2 = loadanimmesh("Gfx\Weapon10.b3d", weaponentity(local0))
                entitytexture(local2, weapontexture(local0), $00, $00)
                rotateentity(local2, -90.0, 0.0, 0.0, $00)
                scaleentity(local2, 0.65, 0.65, 0.65, $00)
            Case $0B
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon11.3ds", $00)
                rotatemesh(weaponentity(local0), 90.0, 0.0, 0.0)
                rotatemesh(weaponentity(local0), 0.0, 0.0, 180.0)
                scalemesh(weaponentity(local0), 0.7, 0.7, 0.7)
                positionmesh(weaponentity(local0), 0.0, 0.5, 1.0)
            Case $0C
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon12.3ds", $00)
                rotatemesh(weaponentity(local0), 90.0, 0.0, 0.0)
                scalemesh(weaponentity(local0), 1.0, 1.0, 1.0)
                positionmesh(weaponentity(local0), 0.0, 0.75, 1.0)
            Case $0D
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $01)
                weaponentity(local0) = loadmesh("Gfx\Weapon13.3ds", $00)
                rotatemesh(weaponentity(local0), -90.0, 0.0, 0.0)
                rotatemesh(weaponentity(local0), 0.0, 180.0, 0.0)
                scalemesh(weaponentity(local0), 0.8, 0.8, 0.8)
                positionmesh(weaponentity(local0), 0.0, 2.65, 0.0)
            Case $0E
                weapontexture(local0) = loadtexture((("Gfx\weapon" + (Str local0)) + ".png"), $03)
                weaponentity(local0) = loadmesh("Gfx\Weapon13.3ds", $00)
                weaponentity(local0) = createmesh($00)
                local3 = createsurface(weaponentity(local0), $00)
                addvertex(local3, -1.0, 0.0, 1.0, 0.0, 0.0, 1.0)
                addvertex(local3, 1.0, 0.0, 1.0, 1.0, 0.0, 1.0)
                addvertex(local3, -1.0, 0.0, -1.0, 0.0, 1.0, 1.0)
                addvertex(local3, 1.0, 0.0, -1.0, 1.0, 1.0, 1.0)
                addtriangle(local3, $00, $01, $03)
                addtriangle(local3, $00, $03, $02)
                addvertex(local3, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                addvertex(local3, 1.0, 1.0, 0.0, 1.0, 0.0, 1.0)
                addvertex(local3, -1.0, -1.0, 0.0, 0.0, 1.0, 1.0)
                addvertex(local3, 1.0, -1.0, 0.0, 1.0, 1.0, 1.0)
                addtriangle(local3, $04, $05, $07)
                addtriangle(local3, $04, $07, $06)
                addvertex(local3, 0.0, 1.0, -1.0, 0.0, 0.0, 1.0)
                addvertex(local3, 0.0, 1.0, 1.0, 1.0, 0.0, 1.0)
                addvertex(local3, 0.0, -1.0, -1.0, 0.0, 1.0, 1.0)
                addvertex(local3, 0.0, -1.0, 1.0, 1.0, 1.0, 1.0)
                addtriangle(local3, $08, $09, $0B)
                addtriangle(local3, $08, $0B, $0A)
                entityfx(weaponentity(local0), $11)
                scalemesh(weaponentity(local0), 2.8, 2.8, 2.8)
        End Select
        If (weaponentity(local0) <> $00) Then
            If (local0 <> $0A) Then
                If (weapontexture(local0) <> $00) Then
                    entitytexture(weaponentity(local0), weapontexture(local0), $00, $00)
                EndIf
            EndIf
            hideentity(weaponentity(local0))
        EndIf
    Next
    weaponemittertype($00) = emittertypenew($14, $02, 550.0, 750.0, $FF, $FF, $FF, $00, $FFFFFFEC, $FFFFFFD8, 1.0, -0.05, 4.5, 4.5, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.2, 0.0)
    weaponemittertype($01) = emittertypenew($14, $02, 550.0, 750.0, $FF, $FF, $FF, $00, $FFFFFFEC, $FFFFFFD8, 1.0, -0.05, 20.0, 20.0, 1.0, 1.0, 1.0, -0.4, -0.4, -0.4, 0.4, 0.4, 0.4)
    weaponemittertype($02) = emittertypenew($3C, $01, 1550.0, 1750.0, $00, $FF, $00, $0A, $00, $00, 1.0, -0.01, 4.5, 4.5, 1.0, 1.0, 1.0, 0.01, 0.02, 0.01, 0.01, 0.05, 0.01)
    weaponemittertype($03) = emittertypenew($14, $01, 430.0, 450.0, $FF, $FF, $FF, $FFFFFFF6, $FFFFFFF8, $00, 1.0, -0.01, 4.5, 4.5, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0)
    weaponemittertype($04) = emittertypenew($14, $01, 430.0, 450.0, $00, $00, $FF, $00, $02, $00, 1.0, -0.01, 7.5, 7.5, 0.0, 0.0, 1.0, 0.0, -0.03, 0.0, 0.0, -0.03, 0.0)
    Return $00
End Function
