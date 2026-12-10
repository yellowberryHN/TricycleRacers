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
