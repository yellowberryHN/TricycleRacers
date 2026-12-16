Dialect "secure"

Type weapon
    Field Field0%
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4#
    Field Field5#
    Field Field6#
    Field Field7%
    Field Field8%
    Field Field9.emitter
    Field Field10.emitter
    Field Field11.player
    Field Field12#
    Field Field13%
    Field Field14.player
    Field Field15%
End Type

Dim weaponentity%($64)
Dim weapontexture%($64)
Dim weaponemittertype.emittertype($64)

Function weaponclear%()
    Local local0%
    For local0 = $00 To $0E Step $01
        If (weaponentity(local0) <> $00) Then
            freeentity(weaponentity(local0))
            weaponentity(local0) = $00
        EndIf
        If (weapontexture(local0) <> $00) Then
            freetexture(weapontexture(local0))
            weapontexture(local0) = $00
        EndIf
    Next
    For local0 = $00 To $04 Step $01
        emittertypedelete(weaponemittertype(local0))
    Next
    weapondeleteall()
    bulletdeleteall()
    Return $00
End Function

Function weapondelete%(arg0.weapon)
    freeentity(arg0\Field7)
    If (arg0\Field9 <> Null) Then
        emitterdelete(arg0\Field9)
    EndIf
    If (arg0\Field10 <> Null) Then
        emitterdelete(arg0\Field10)
    EndIf
    If (((arg0\Field0 = $0A) Or (arg0\Field0 = $0D)) <> 0) Then
        If (arg0\Field13 <> $00) Then
            freeentity(arg0\Field13)
        EndIf
    EndIf
    If (arg0\Field0 = $0A) Then
        If (arg0\Field15 <> $00) Then
            freeentity(arg0\Field15)
        EndIf
    EndIf
    If (arg0\Field11 <> Null) Then
        arg0\Field11\Field47 = Null
    EndIf
    Delete arg0
    Return $00
End Function

Function weapondeleteall%()
    Local local0.weapon
    For local0 = Each weapon
        weapondelete(local0)
    Next
    Return $00
End Function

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

Function weaponnew.weapon(arg0%, arg1.player)
    Local local0.weapon
    Local local2%
    Local local3.weapon
    Local local4%
    local0 = (New weapon)
    local0\Field0 = arg0
    local0\Field11 = arg1
    local0\Field11\Field47 = local0
    local0\Field1 = arg1\Field14
    local0\Field2 = arg1\Field15
    local0\Field3 = arg1\Field16
    If (weaponentity(local0\Field0) <> $00) Then
        local0\Field7 = copyentity(weaponentity(local0\Field0), $00)
        rotateentity(local0\Field7, entitypitch(arg1\Field4, $01), entityyaw(arg1\Field4, $01), entityroll(arg1\Field4, $01), $00)
        positionentity(local0\Field7, local0\Field1, local0\Field2, local0\Field3, $00)
    EndIf
    local0\Field8 = millisecs()
    Select local0\Field0
        Case $00
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.0, 0.0, -2.0)
        Case $01
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, -0.5, 0.0, -2.0)
            local0\Field10 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.5, 0.0, -2.0)
        Case $02
            local0\Field2 = (local0\Field2 + 2.0)
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.0, 0.0, 0.0)
            If (gamesound($00) <> $00) Then
                ChannelVolume(emitsound(gamesound($00), local0\Field7), gamevolume)
            EndIf
        Case $03
            turnentity(arg1\Field4, 0.0, -3.0, 0.0, $00)
            weaponnew($02, arg1)
            turnentity(arg1\Field4, 0.0, 6.0, 0.0, $00)
            weaponnew($02, arg1)
            turnentity(arg1\Field4, 0.0, -3.0, 0.0, $00)
            weapondelete(local0)
        Case $04
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $05
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
            local0\Field9 = emitternew(weaponemittertype($02), local0\Field1, local0\Field2, local0\Field3, $00, $00, 0.0, 0.0, 0.0)
            If (gamesound($01) <> $00) Then
                ChannelVolume(emitsound(gamesound($01), local0\Field7), gamevolume)
            EndIf
        Case $06
            If (gamesound($03) <> $00) Then
                ChannelVolume(emitsound(gamesound($03), local0\Field7), gamevolume)
            EndIf
        Case $07
            local0\Field11\Field39 = $01
            rotateentity(local0\Field7, entityroll(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entitypitch(local0\Field11\Field4, $01), $01)
            tformpoint(0.0, 1.5, -0.2, local0\Field11\Field4, $00)
            positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $07) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
        Case $08
            If (gamesound($03) <> $00) Then
                emitsound(gamesound($03), local0\Field7)
            EndIf
            local0\Field12 = 2.0
            setanimtime(getchild(local0\Field7, $01), local0\Field12, $00)
            entityradius(local0\Field7, 1.0, 0.0)
            positionentity(local0\Field7, local0\Field1, (local0\Field2 + 2.0), local0\Field3, $00)
            entitytype(local0\Field7, $02, $00)
        Case $09
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $0A
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $0B,$0C
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (((local3\Field0 = $0B) Or (local3\Field0 = $0C)) <> 0) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
        Case $0D
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $0D) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
            local0\Field11\Field47 = local0
            local0\Field11\Field46 = $01
            If (local0\Field11\Field2 > $00) Then
                If (local0\Field11\Field2 = $01) Then
                    local0\Field13 = createmesh(gamecamera)
                Else
                    local0\Field13 = createmesh(gamecamera2)
                EndIf
                local4 = createsurface(local0\Field13, $00)
                addvertex(local4, -1.0, -0.15, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, 1.0, -0.15, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                addtriangle(local4, $00, $02, $03)
                addtriangle(local4, $00, $03, $01)
                scalemesh(local0\Field13, 1.1, 1.1, 1.0)
                entitycolor(local0\Field13, 0.0, 0.0, 255.0)
                moveentity(local0\Field13, 0.0, 0.0, 1.1)
                entityalpha(local0\Field13, 0.4)
            EndIf
        Case $0E
            local0\Field11\Field39 = $01
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $0E) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
            local0\Field11\Field47 = local0
    End Select
    Return local0
    Return Null
End Function

Function weaponupdate%()
    Local local0.weapon
    Local local2%
    Local local3%
    Local local4.player
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13.weapon
    Local local14%
    Local local15%
    Local local17#
    Local local18#
    Local local19#
    Local local20#
    Local local21%
    Local local22%
    Local local23%
    Local local24#
    Local local25#
    For local0 = Each weapon
        Select local0\Field0
            Case $00,$01
                rotateentity(local0\Field7, entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 1.1, -0.4, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                If (local0\Field0 = $00) Then
                    tformvector(0.0, 0.0, 0.035, local0\Field11\Field4, $00)
                    local0\Field11\Field23 = (local0\Field11\Field23 + tformedx())
                    local0\Field11\Field24 = (local0\Field11\Field24 + tformedy())
                    local0\Field11\Field25 = (local0\Field11\Field25 + tformedz())
                Else
                    tformvector(0.0, 0.0, 0.08, local0\Field11\Field4, $00)
                    local0\Field11\Field23 = (local0\Field11\Field23 + tformedx())
                    local0\Field11\Field24 = (local0\Field11\Field24 + tformedy())
                    local0\Field11\Field25 = (local0\Field11\Field25 + tformedz())
                EndIf
                If (millisecs() > (local0\Field8 + $3E8)) Then
                    weapondelete(local0)
                EndIf
            Case $02
                tformvector(0.0, 0.0, 4.0, local0\Field7, $00)
                local0\Field1 = (local0\Field1 + tformedx())
                local0\Field2 = (local0\Field2 + tformedy())
                local0\Field3 = (local0\Field3 + tformedz())
                positionentity(local0\Field7, local0\Field1, local0\Field2, local0\Field3, $00)
                tformvector(0.0, 0.0, 5.0, local0\Field7, $00)
                local2 = entitypick(local0\Field7, 3.0)
                local3 = $00
                For local4 = Each player
                    If (local0\Field11 <> local4) Then
                        local5 = (local0\Field1 - local4\Field14)
                        local6 = (local0\Field2 - local4\Field15)
                        local7 = (local0\Field3 - local4\Field16)
                        local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                        If (16.0 > local8) Then
                            local3 = $01
                        EndIf
                    EndIf
                Next
                If ((((local2 <> $00) Or (millisecs() > (local0\Field8 + $BB8))) Or (local3 = $01)) <> 0) Then
                    emitternew(weaponemittertype($01), local0\Field1, local0\Field2, local0\Field3, $1F4, $00, 0.0, 0.0, 0.0)
                    If (gamesound($02) <> $00) Then
                        ChannelVolume(emitsound(gamesound($02), local0\Field7), gamevolume)
                    EndIf
                    For local4 = Each player
                        If (local4\Field39 = $00) Then
                            If (local0\Field11 <> local4) Then
                                local5 = (local0\Field1 - local4\Field14)
                                local6 = (local0\Field2 - local4\Field15)
                                local7 = (local0\Field3 - local4\Field16)
                                local8 = sqr((((local5 * local5) + (local6 * local6)) + (local7 * local7)))
                                If (30.0 > local8) Then
                                    local9 = rnd(180.0, 0.0)
                                    local10 = (- sin(local9))
                                    local11 = cos(local9)
                                    tformvector(local11, rnd(1.0, 0.0), local10, local4\Field4, $00)
                                    local4\Field23 = (local4\Field23 + tformedx())
                                    local4\Field24 = (local4\Field24 + tformedy())
                                    local4\Field25 = (local4\Field25 + tformedz())
                                EndIf
                            EndIf
                        EndIf
                    Next
                    weapondelete(local0)
                EndIf
            Case $04
                local3 = $00
                For local4 = Each player
                    If (local4\Field39 = $00) Then
                        If (local0\Field11 <> local4) Then
                            local5 = (local0\Field1 - local4\Field14)
                            local6 = (local0\Field2 - local4\Field15)
                            local7 = (local0\Field3 - local4\Field16)
                            local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                            If (16.0 > local8) Then
                                local3 = $01
                            EndIf
                        EndIf
                    EndIf
                Next
                If (local3 = $01) Then
                    emitternew(weaponemittertype($01), local0\Field1, local0\Field2, local0\Field3, $1F4, $00, 0.0, 0.0, 0.0)
                    If (gamesound($02) <> $00) Then
                        ChannelVolume(emitsound(gamesound($02), local0\Field7), gamevolume)
                    EndIf
                    For local4 = Each player
                        If (local4\Field39 = $00) Then
                            If (local0\Field11 <> local4) Then
                                local5 = (local0\Field1 - local4\Field14)
                                local6 = (local0\Field2 - local4\Field15)
                                local7 = (local0\Field3 - local4\Field16)
                                local8 = sqr((((local5 * local5) + (local6 * local6)) + (local7 * local7)))
                                If (20.0 > local8) Then
                                    local9 = rnd(180.0, 0.0)
                                    local10 = (- sin(local9))
                                    local11 = cos(local9)
                                    tformvector(local11, rnd(1.0, 0.0), local10, local4\Field4, $00)
                                    local4\Field23 = (local4\Field23 + tformedx())
                                    local4\Field24 = (local4\Field24 + tformedy())
                                    local4\Field25 = (local4\Field25 + tformedz())
                                EndIf
                            EndIf
                        EndIf
                    Next
                    weapondelete(local0)
                EndIf
            Case $05
                For local4 = Each player
                    If (local4\Field39 = $00) Then
                        If (local0\Field11 <> local4) Then
                            local5 = (local0\Field1 - local4\Field14)
                            local6 = (local0\Field2 - local4\Field15)
                            local7 = (local0\Field3 - local4\Field16)
                            local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                            If (16.0 > local8) Then
                                local4\Field20 = (local4\Field20 * 0.8)
                                local4\Field21 = (local4\Field21 * 0.8)
                                local4\Field22 = (local4\Field22 * 0.8)
                            EndIf
                        EndIf
                    EndIf
                Next
                If (millisecs() > (local0\Field8 + $7530)) Then
                    weapondelete(local0)
                EndIf
            Case $06
                rotateentity(local0\Field7, entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 1.0, 1.25, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                positiontexture(weapontexture(local0\Field0), (sin(((Float millisecs()) / 40.0)) * 5.0), 0.0)
                For local4 = Each player
                    If (local4\Field39 = $00) Then
                        If (local0\Field11 <> local4) Then
                            For local12 = 0.0 To 40.0 Step 5.0
                                tformpoint(0.0, 0.0, local12, local0\Field7, $00)
                                local5 = (tformedx() - local4\Field14)
                                local6 = (tformedy() - local4\Field15)
                                local7 = (tformedz() - local4\Field16)
                                local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                                If (12.0 > local8) Then
                                    tformvector(0.0, rnd(0.15, 0.0), 0.0, local4\Field4, $00)
                                    local4\Field23 = (local4\Field23 + tformedx())
                                    local4\Field24 = (local4\Field24 + tformedy())
                                    local4\Field25 = (local4\Field25 + tformedz())
                                EndIf
                            Next
                        EndIf
                    EndIf
                Next
                If (millisecs() > (local0\Field8 + $1388)) Then
                    weapondelete(local0)
                EndIf
            Case $07
                local0\Field1 = (local0\Field1 + 0.025)
                local0\Field11\Field39 = $01
                rotateentity(local0\Field7, entityroll(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entitypitch(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 1.5, -0.2, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                positiontexture(weapontexture(local0\Field0), local0\Field1, 0.0)
                If (millisecs() > (local0\Field8 + $2710)) Then
                    local0\Field11\Field39 = $00
                    weapondelete(local0)
                EndIf
            Case $08
                local0\Field12 = (local0\Field12 + 0.8)
                If (18.0 < local0\Field12) Then
                    local0\Field12 = 2.0
                EndIf
                setanimtime(getchild(local0\Field7, $01), local0\Field12, $00)
                moveentity(local0\Field7, 0.0, 0.0, 1.4)
                translateentity(local0\Field7, 0.0, -0.5, 0.0, $00)
                local0\Field1 = entityx(local0\Field7, $01)
                local0\Field2 = entityy(local0\Field7, $01)
                local0\Field3 = entityz(local0\Field7, $01)
                local2 = entitypick(local0\Field7, 5.0)
                If (local2 <> $00) Then
                    tformvector(pickednx(), pickedny(), pickednz(), $00, local0\Field7)
                    If (0.0 < tformedx()) Then
                        turnentity(local0\Field7, 0.0, -15.0, 0.0, $00)
                    Else
                        turnentity(local0\Field7, 0.0, 15.0, 0.0, $00)
                    EndIf
                EndIf
                local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, ((- local0\Field2) - 2.0), 0.0, 0.0)
                If (local2 <> $00) Then
                    aligntovector(local0\Field7, pickednx(), pickedny(), pickednz(), $02, 0.5)
                EndIf
                local3 = $00
                For local4 = Each player
                    If (local0\Field11 <> local4) Then
                        local5 = (local0\Field1 - local4\Field14)
                        local6 = (local0\Field2 - local4\Field15)
                        local7 = (local0\Field3 - local4\Field16)
                        local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                        If (25.0 > local8) Then
                            local3 = $01
                        EndIf
                    EndIf
                Next
                If (((millisecs() > (local0\Field8 + $2710)) Or (local3 = $01)) <> 0) Then
                    emitternew(weaponemittertype($01), local0\Field1, local0\Field2, local0\Field3, $1F4, $00, 0.0, 0.0, 0.0)
                    If (gamesound($02) <> $00) Then
                        emitsound(gamesound($02), local0\Field7)
                    EndIf
                    For local4 = Each player
                        If (local4\Field39 = $00) Then
                            If (local0\Field11 <> local4) Then
                                local5 = (local0\Field1 - local4\Field14)
                                local6 = (local0\Field2 - local4\Field15)
                                local7 = (local0\Field3 - local4\Field16)
                                local8 = sqr((((local5 * local5) + (local6 * local6)) + (local7 * local7)))
                                If (30.0 > local8) Then
                                    local9 = rnd(180.0, 0.0)
                                    local10 = (- sin(local9))
                                    local11 = cos(local9)
                                    tformvector(local11, rnd(0.5, 1.5), local10, local4\Field4, $00)
                                    local4\Field23 = (local4\Field23 + tformedx())
                                    local4\Field24 = (local4\Field24 + tformedy())
                                    local4\Field25 = (local4\Field25 + tformedz())
                                EndIf
                            EndIf
                        EndIf
                    Next
                    weapondelete(local0)
                EndIf
            Case $09
                For local4 = Each player
                    If (local4\Field39 = $00) Then
                        If (local0\Field11 <> local4) Then
                            local5 = (local0\Field1 - local4\Field14)
                            local6 = (local0\Field2 - local4\Field15)
                            local7 = (local0\Field3 - local4\Field16)
                            local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                            If (25.0 > local8) Then
                                turnentity(local4\Field4, 0.0, 10.0, 0.0, $00)
                            EndIf
                        EndIf
                    EndIf
                Next
                If (millisecs() > (local0\Field8 + $4E20)) Then
                    weapondelete(local0)
                EndIf
            Case $0A
                If (local0\Field14 = Null) Then
                    For local4 = Each player
                        If (local4\Field39 = $00) Then
                            If (local0\Field11 <> local4) Then
                                local5 = (local0\Field1 - local4\Field14)
                                local6 = (local0\Field2 - local4\Field15)
                                local7 = (local0\Field3 - local4\Field16)
                                local8 = (((local5 * local5) + (local6 * local6)) + (local7 * local7))
                                If (22.0 > local8) Then
                                    For local13 = Each weapon
                                        If (local13\Field0 = $0A) Then
                                            If (local13\Field14 = local4) Then
                                                weapondelete(local13)
                                                If (local4\Field2 = $01) Then
                                                    scaleentity(gamecamera, 1.0, 1.0, 1.0, $00)
                                                    worldmaketrans(1.0)
                                                EndIf
                                            EndIf
                                        EndIf
                                    Next
                                    local4\Field45 = $01
                                    If (local4\Field2 > $00) Then
                                        If (local4\Field2 = $01) Then
                                            local0\Field13 = createmesh(gamecamera)
                                        Else
                                            local0\Field13 = createmesh(gamecamera2)
                                        EndIf
                                        local14 = createsurface(local0\Field13, $00)
                                        addvertex(local14, -1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, 1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                                        addtriangle(local14, $00, $02, $03)
                                        addtriangle(local14, $00, $03, $01)
                                        scalemesh(local0\Field13, 1.1, 1.1, 1.0)
                                        entitycolor(local0\Field13, 0.0, 255.0, 0.0)
                                        moveentity(local0\Field13, 0.0, 0.0, 1.1)
                                        local15 = createmesh(local0\Field13)
                                        local14 = createsurface(local15, $00)
                                        addvertex(local14, -1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, 1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                                        addvertex(local14, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                                        addtriangle(local14, $00, $02, $03)
                                        addtriangle(local14, $00, $03, $01)
                                        scalemesh(local15, 1.1, 1.1, 1.0)
                                        entityorder(local15, $3E8)
                                        entitycolor(local15, 0.0, 0.0, 255.0)
                                        entityalpha(local15, 1.0)
                                        entityblend(local15, $03)
                                        entityalpha(local0\Field13, 1.0)
                                        entityblend(local0\Field13, $03)
                                        entityorder(local0\Field13, $FFFFFC18)
                                        If (menunumberplayers = $00) Then
                                            worldmaketrans(0.15)
                                        EndIf
                                        local0\Field8 = millisecs()
                                    EndIf
                                    local0\Field14 = local4
                                    hideentity(local0\Field7)
                                    local0\Field15 = copyentity(weaponentity(local0\Field0), $00)
                                    showentity(local0\Field15)
                                    showentity(getchild(local0\Field15, $01))
                                    entityparent(local0\Field15, $00, $01)
                                EndIf
                            EndIf
                        EndIf
                    Next
                Else
                    If (local0\Field15 <> $00) Then
                        rotateentity(local0\Field15, (entityroll(local0\Field14\Field4, $01) + 90.0), entityyaw(local0\Field14\Field4, $01), entitypitch(local0\Field14\Field4, $01), $01)
                        tformpoint(0.0, 3.5, 1.2, local0\Field14\Field4, $00)
                        positionentity(local0\Field15, tformedx(), tformedy(), tformedz(), $01)
                    EndIf
                    Select local0\Field14\Field2
                        Case $00
                            turnentity(local0\Field14\Field4, 0.0, rnd(-10.0, 10.0), 0.0, $00)
                        Case $01,$02
                            If (local0\Field14\Field2 = $01) Then
                                scaleentity(gamecamera, ((sin(((Float millisecs()) / 5.0)) * 0.3) + 1.0), ((cos(((Float millisecs()) / 5.0)) * 0.3) + 1.0), ((sin((((Float millisecs()) / 7.5) + 45.0)) * 0.2) + 1.0), $00)
                            Else
                                scaleentity(gamecamera2, ((sin(((Float millisecs()) / 5.0)) * 0.3) + 1.0), ((cos(((Float millisecs()) / 5.0)) * 0.3) + 1.0), ((sin((((Float millisecs()) / 7.5) + 45.0)) * 0.2) + 1.0), $00)
                            EndIf
                            local17 = ((Float millisecs()) / 5.0)
                            local18 = (sin((local17 + 90.0)) + 1.0)
                            local19 = (sin((local17 + 210.0)) + 1.0)
                            local20 = (sin((local17 + 330.0)) + 1.0)
                            local21 = (Int (255.0 - (local18 * 255.0)))
                            local22 = (Int (255.0 - (local19 * 255.0)))
                            local23 = (Int (255.0 - (local20 * 255.0)))
                            If (local21 < $00) Then
                                local21 = $00
                            EndIf
                            If (local21 > $FF) Then
                                local21 = $FF
                            EndIf
                            If (local22 < $00) Then
                                local22 = $00
                            EndIf
                            If (local22 > $FF) Then
                                local22 = $FF
                            EndIf
                            If (local23 < $00) Then
                                local23 = $00
                            EndIf
                            If (local23 > $FF) Then
                                local23 = $FF
                            EndIf
                            entitycolor(local0\Field13, (Float local21), (Float local22), (Float local23))
                            entityalpha(local0\Field13, ((Abs (sin(((Float millisecs()) / 7.0)) * 0.225)) + 0.75))
                    End Select
                    If (millisecs() > (local0\Field8 + $3A98)) Then
                        If (local0\Field14\Field2 > $00) Then
                            If (local0\Field14\Field2 = $01) Then
                                scaleentity(gamecamera, 1.0, 1.0, 1.0, $00)
                            Else
                                scaleentity(gamecamera2, 1.0, 1.0, 1.0, $00)
                            EndIf
                            If (menunumberplayers = $00) Then
                                worldmaketrans(1.0)
                            EndIf
                        EndIf
                        local0\Field14\Field45 = $00
                        weapondelete(local0)
                    EndIf
                EndIf
            Case $0B
                If (millisecs() > local0\Field13) Then
                    If (local0\Field11\Field2 = $00) Then
                        tformpoint(0.0, 0.7, 1.0, local0\Field11\Field4, $00)
                        bulletnew(local0\Field11, tformedx(), tformedy(), tformedz(), entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), weaponemittertype($04), 1.75, $15E)
                        local0\Field13 = (millisecs() + $C8)
                    ElseIf (keydown(playerkey((local0\Field11\Field2 - $01), $04)) <> 0) Then
                        tformpoint(0.0, 0.7, 1.0, local0\Field11\Field4, $00)
                        bulletnew(local0\Field11, tformedx(), tformedy(), tformedz(), entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), weaponemittertype($04), 4.5, $1388)
                        local0\Field13 = (millisecs() + $C8)
                    EndIf
                EndIf
                rotateentity(local0\Field7, entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 0.0, 0.0, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                If (millisecs() > (local0\Field8 + $2710)) Then
                    weapondelete(local0)
                EndIf
            Case $0C
                If (millisecs() > local0\Field13) Then
                    If (local0\Field11\Field2 = $00) Then
                        tformpoint(0.0, 0.7, 1.0, local0\Field11\Field4, $00)
                        bulletnew(local0\Field11, tformedx(), tformedy(), tformedz(), entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), weaponemittertype($03), 4.5, $1388)
                        local0\Field13 = (millisecs() + $C8)
                    ElseIf (keydown(playerkey((local0\Field11\Field2 - $01), $04)) <> 0) Then
                        tformpoint(0.0, 0.7, 1.0, local0\Field11\Field4, $00)
                        bulletnew(local0\Field11, tformedx(), tformedy(), tformedz(), entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), weaponemittertype($03), 4.5, $1388)
                        local0\Field13 = (millisecs() + $C8)
                    EndIf
                EndIf
                rotateentity(local0\Field7, entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 0.0, 0.0, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                If (millisecs() > (local0\Field8 + $2710)) Then
                    local0\Field13 = $00
                    weapondelete(local0)
                EndIf
            Case $0D
                rotateentity(local0\Field7, entitypitch(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entityroll(local0\Field11\Field4, $01), $01)
                tformpoint(0.0, 0.0, 0.0, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                If (millisecs() > (local0\Field8 + $1D4C)) Then
                    local0\Field11\Field46 = $00
                    weapondelete(local0)
                EndIf
            Case $0E
                tformpoint(0.0, 1.5, -0.2, local0\Field11\Field4, $00)
                positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
                turnentity(local0\Field7, 1.0, 2.0, 1.5, $00)
                local0\Field11\Field39 = $01
                If (millisecs() > (local0\Field8 + $3A98)) Then
                    local0\Field11\Field39 = $00
                    weapondelete(local0)
                EndIf
        End Select
    Next
    local9 = ((- (Float millisecs())) / 10.0)
    rotatetexture(weapontexture($0A), local9)
    local24 = (cos(local9) / 2.0)
    local25 = (sin(local9) / 2.0)
    positiontexture(weapontexture($0A), ((local24 - 0.5) - local25), ((local25 - 0.5) + local24))
    bulletupdate()
    Return $00
End Function
