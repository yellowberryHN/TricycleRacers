Function playerupdate%()
    Local local0.player
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10%
    Local local11%
    Local local12.player
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17%
    Local local18%
    Local local19#
    Local local20#
    Local local21.powerup
    Local local22%
    Local local23%
    Local local24#
    Local local25#
    Local local26#
    For local0 = Each player
        local0\Field21 = (local0\Field21 + -0.025)
        local0\Field20 = (local0\Field20 + local0\Field23)
        local0\Field21 = (local0\Field21 + local0\Field24)
        local0\Field22 = (local0\Field22 + local0\Field25)
        local0\Field14 = entityx(local0\Field4, $00)
        local0\Field15 = entityy(local0\Field4, $00)
        local0\Field16 = entityz(local0\Field4, $00)
        translateentity(local0\Field4, local0\Field20, local0\Field21, local0\Field22, $00)
        local0\Field14 = entityx(local0\Field4, $00)
        local0\Field15 = entityy(local0\Field4, $00)
        local0\Field16 = entityz(local0\Field4, $00)
        If (entitycollided(local0\Field4, $01) <> 0) Then
            For local1 = $01 To countcollisions(local0\Field4) Step $01
                local2 = collisionnx(local0\Field4, local1)
                local3 = collisionny(local0\Field4, local1)
                local4 = collisionnz(local0\Field4, local1)
                local5 = (((local0\Field20 * local2) + (local0\Field21 * local3)) + (local0\Field22 * local4))
                local6 = ((-2.0 * local2) * local5)
                local7 = ((-2.0 * local3) * local5)
                local8 = ((-2.0 * local4) * local5)
                local0\Field20 = ((local6 * 0.4) + local0\Field20)
                local0\Field21 = ((local7 * 0.4) + local0\Field21)
                local0\Field22 = ((local8 * 0.4) + local0\Field22)
            Next
            If (collisionentity(local0\Field4, $01) = track) Then
                local2 = collisionnx(local0\Field4, $01)
                local3 = collisionny(local0\Field4, $01)
                local4 = collisionnz(local0\Field4, $01)
                aligntovector(local0\Field4, local2, local3, local4, $02, 0.1)
                aligntovector(local0\Field5, local2, local3, local4, $02, 1.0)
            EndIf
            local0\Field20 = (local0\Field20 * 0.98)
            local0\Field21 = (local0\Field21 * 0.98)
            local0\Field22 = (local0\Field22 * 0.98)
        EndIf
        local0\Field23 = 0.0
        local0\Field24 = 0.0
        local0\Field25 = 0.0
        local0\Field14 = entityx(local0\Field4, $01)
        local0\Field15 = entityy(local0\Field4, $01)
        local0\Field16 = entityz(local0\Field4, $01)
        local9 = sqr((((local0\Field20 * local0\Field20) + (local0\Field21 * local0\Field21)) + (local0\Field22 * local0\Field22)))
        If (entitycollided(local0\Field4, $01) <> 0) Then
            turnentity(local0\Field8[$00], (local9 * 35.0), 0.0, 0.0, $00)
            turnentity(local0\Field8[$01], (local9 * 47.0), 0.0, 0.0, $00)
            turnentity(local0\Field8[$02], (local9 * 47.0), 0.0, 0.0, $00)
            turnentity(local0\Field9, (local9 * 35.0), 0.0, 0.0, $00)
            local0\Field13 = ((local9 * 2.0) + local0\Field13)
            If (40.0 < local0\Field13) Then
                local0\Field13 = 0.0
            EndIf
            setanimtime(local0\Field6, local0\Field13, $00)
        EndIf
        local10 = linepick(local0\Field14, local0\Field15, local0\Field16, 0.0, -10.0, 0.0, 0.0)
        If (local10 = track) Then
            positionentity(local0\Field11, pickedx(), (pickedy() + 0.15), pickedz(), $00)
            aligntovector(local0\Field11, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            rotatesprite(local0\Field11, (entityyaw(local0\Field4, $01) + 180.0))
        Else
            positionentity(local0\Field11, -5.0, -5.0, -5.0, $00)
        EndIf
        If (entitycollided(local0\Field4, $03) = trackwall) Then
            For local1 = $01 To countcollisions(local0\Field4) Step $01
                If (collisionentity(local0\Field4, local1) = trackwall) Then
                    local2 = collisionnx(local0\Field4, local1)
                    local3 = collisionny(local0\Field4, local1)
                    local4 = collisionnz(local0\Field4, local1)
                    local0\Field23 = ((local2 * 0.25) + local0\Field23)
                    local0\Field24 = ((local3 * 0.25) + local0\Field24)
                    local0\Field25 = ((local4 * 0.25) + local0\Field25)
                    Exit
                EndIf
            Next
        EndIf
        local11 = $00
        For local12 = Each player
            If (local12 <> local0) Then
                local13 = (local0\Field14 - local12\Field14)
                local14 = (local0\Field15 - local12\Field15)
                local15 = (local0\Field16 - local12\Field16)
                local16 = (((local13 * local13) + (local14 * local14)) + (local15 * local15))
                local17 = $01
                If (local0\Field47 <> Null) Then
                    If (local0\Field47\Field0 = $0E) Then
                        local17 = $00
                    EndIf
                EndIf
                local18 = $01
                If (local12\Field47 <> Null) Then
                    If (local12\Field47\Field0 = $0E) Then
                        local18 = $00
                    EndIf
                EndIf
                If (local17 = $01) Then
                    If ((((9.0 > local16) And (local18 = $01)) Or ((36.0 > local16) And (local18 = $00))) <> 0) Then
                        local19 = sqr(local16)
                        If (local18 = $01) Then
                            local13 = ((local13 / local19) * 0.1)
                            local14 = ((local14 / local19) * 0.1)
                            local15 = ((local15 / local19) * 0.1)
                        Else
                            local13 = ((local13 / local19) * 0.3)
                            local14 = ((local14 / local19) * 0.3)
                            local15 = ((local15 / local19) * 0.3)
                        EndIf
                        local0\Field23 = (local0\Field23 + local13)
                        local0\Field24 = (local0\Field24 + local14)
                        local0\Field25 = (local0\Field25 + local15)
                    EndIf
                EndIf
                If (169.0 > local16) Then
                    aligntovector(local0\Field10, local13, local14, local15, $03, 0.1)
                    rotateentity(local0\Field10, entitypitch(local0\Field10, $00), entityyaw(local0\Field10, $00), 0.0, $00)
                    local20 = entityyaw(local0\Field10, $00)
                    If (0.0 > local20) Then
                        local20 = (360.0 + local20)
                    EndIf
                    If (290.0 < local20) Then
                        rotateentity(local0\Field10, entitypitch(local0\Field10, $00), 290.0, 0.0, $00)
                    EndIf
                    If (70.0 > local20) Then
                        rotateentity(local0\Field10, entitypitch(local0\Field10, $00), 70.0, 0.0, $00)
                    EndIf
                    If (-20.0 > entitypitch(local0\Field10, $00)) Then
                        rotateentity(local0\Field10, -20.0, entityyaw(local0\Field10, $00), 0.0, $00)
                    EndIf
                    If (20.0 < entitypitch(local0\Field10, $00)) Then
                        rotateentity(local0\Field10, 20.0, entityyaw(local0\Field10, $00), 0.0, $00)
                    EndIf
                    local11 = $01
                EndIf
            EndIf
        Next
        If (local11 = $00) Then
            tformvector(0.0, 0.0, -1.0, local0\Field4, $00)
            aligntovector(local0\Field10, tformedx(), tformedy(), tformedz(), $03, 0.1)
            rotateentity(local0\Field10, entitypitch(local0\Field10, $00), entityyaw(local0\Field10, $00), 0.0, $00)
        EndIf
        local0\Field32 = trackfind(local0\Field14, local0\Field15, local0\Field16)
        If (entitycollided(local0\Field4, $01) = track) Then
            local0\Field41\Field8 = $00
            local0\Field34 = local0\Field32
        Else
            local0\Field41\Field8 = $01
        EndIf
        If (local0\Field32 <> Null) Then
            local0\Field36 = local0\Field32\Field8
            If (local0\Field32 <> local0\Field33) Then
                If (local0\Field33 <> Null) Then
                    If (((local0\Field33 = (Last trackpiece)) And (local0\Field32 = (First trackpiece))) <> 0) Then
                        local0\Field35 = (local0\Field35 + $01)
                        If (gamerace <> Null) Then
                            If (((local0\Field2 > $00) And (local0\Field35 <= gamerace\Field1)) <> 0) Then
                                If (menunumberplayers = $00) Then
                                    alphasettext("lap", ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                Else
                                    alphasettext(("lap" + (Str local0\Field2)), ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                EndIf
                            EndIf
                            If (local0\Field42 = $00) Then
                                If (local0\Field35 > gamerace\Field1) Then
                                    local0\Field42 = millisecs()
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                    If (((local0\Field32 = (Last trackpiece)) And (local0\Field33 = (First trackpiece))) <> 0) Then
                        local0\Field35 = (local0\Field35 - $01)
                        If (local0\Field2 > $00) Then
                            If (local0\Field35 > $00) Then
                                If (gamerace <> Null) Then
                                    If (menunumberplayers = $00) Then
                                        alphasettext("lap", ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                    Else
                                        alphasettext(("lap" + (Str local0\Field2)), ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                    EndIf
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
            local0\Field33 = local0\Field32
        EndIf
        If (-1.0 > local0\Field15) Then
            If (local0\Field34 <> Null) Then
                If (local0\Field34 <> (Last trackpiece)) Then
                    local0\Field14 = local0\Field34\Field0
                    local0\Field15 = (local0\Field34\Field1 + 5.0)
                    local0\Field16 = local0\Field34\Field2
                    rotateentity(local0\Field4, 0.0, local0\Field34\Field6, 0.0, $00)
                Else
                    local0\Field33 = (First trackpiece)
                    local0\Field34 = local0\Field33
                    local0\Field14 = local0\Field33\Field0
                    local0\Field15 = (local0\Field33\Field1 + 5.0)
                    local0\Field16 = local0\Field33\Field2
                    rotateentity(local0\Field4, 0.0, local0\Field33\Field6, 0.0, $00)
                EndIf
                entitytype(local0\Field4, $00, $00)
                positionentity(local0\Field4, local0\Field14, local0\Field15, local0\Field16, $00)
                entitytype(local0\Field4, $02, $00)
                local0\Field20 = 0.0
                local0\Field21 = 0.0
                local0\Field22 = 0.0
                local0\Field23 = 0.0
                local0\Field24 = 0.0
                local0\Field25 = 0.0
                If (local0\Field2 = $01) Then
                    tformpoint(0.0, 50.0, -70.0, local0\Field4, $00)
                    positionentity(gamecamera, tformedx(), tformedy(), tformedz(), $00)
                    tformpoint(0.0, 50.0, -40.0, local0\Field4, $00)
                    positionentity(gamecamerapivot, tformedx(), tformedy(), tformedz(), $00)
                ElseIf (local0\Field2 = $02) Then
                    tformpoint(0.0, 50.0, -70.0, local0\Field4, $00)
                    positionentity(gamecamera2, tformedx(), tformedy(), tformedz(), $00)
                    tformpoint(0.0, 50.0, -40.0, local0\Field4, $00)
                    positionentity(gamecamerapivot2, tformedx(), tformedy(), tformedz(), $00)
                EndIf
            EndIf
        EndIf
        If (local0\Field29 < $01) Then
            local21 = powerupcollide(local0\Field14, local0\Field15, local0\Field16, 4.0)
            If (local21 <> Null) Then
                local0\Field30 = local21\Field4
                local0\Field29 = $01
                If (local0\Field2 > $00) Then
                    If (poweruptexturegui(local21\Field4) <> $00) Then
                        entitytexture(gamepowerup((local0\Field2 - $01))\Field17[$00], poweruptexturegui(local21\Field4), $00, $00)
                    EndIf
                    showentity(gamepowerup((local0\Field2 - $01))\Field17[$00])
                    If (menunumberplayers = $00) Then
                        alphasettext("powerupname0", powerupname(local21\Field4), $FFFFFFFF)
                    Else
                        alphasettext(("powerupname" + (Str local0\Field2)), powerupname(local21\Field4), $FFFFFFFF)
                    EndIf
                EndIf
                local0\Field37 = (Int (rnd(4000.0, 0.0) + (Float millisecs())))
            EndIf
        EndIf
        If (gameevent >= $04) Then
            If (local0\Field2 > $00) Then
                If (local0\Field42 <= $00) Then
                    If (entitycollided(local0\Field4, $01) <> 0) Then
                        rotateentity(local0\Field5, entitypitch(local0\Field5, $01), entityyaw(local0\Field4, $01), entityroll(local0\Field5, $01), $00)
                        If (((keydown(playerkey((local0\Field2 - $01), $00)) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((joyydir(local0\Field3) = $FFFFFFFF) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                            tformvector(0.0, 0.0, 0.025, local0\Field5, $00)
                            local0\Field23 = (local0\Field23 + tformedx())
                            local0\Field24 = (local0\Field24 + tformedy())
                            local0\Field25 = (local0\Field25 + tformedz())
                        EndIf
                        If (((keydown(playerkey((local0\Field2 - $01), $02)) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((joyydir(local0\Field3) = $01) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                            tformvector(0.0, 0.0, -0.008, local0\Field5, $00)
                            local0\Field23 = (local0\Field23 + tformedx())
                            local0\Field24 = (local0\Field24 + tformedy())
                            local0\Field25 = (local0\Field25 + tformedz())
                        EndIf
                    EndIf
                    If (((keydown(playerkey((local0\Field2 - $01), ($03 - (local0\Field46 Shl $01)))) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((joyxdir(local0\Field3) = ((local0\Field46 Shl $01) + $FFFFFFFF)) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        turnentity(local0\Field4, 0.0, 2.0, 0.0, $00)
                    EndIf
                    If (((keydown(playerkey((local0\Field2 - $01), ((local0\Field46 Shl $01) + $01))) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((joyxdir(local0\Field3) = ($01 - (local0\Field46 Shl $01))) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        turnentity(local0\Field4, 0.0, -2.0, 0.0, $00)
                    EndIf
                    If (((keydown(playerkey((local0\Field2 - $01), $04)) And (playercontrol((local0\Field2 - $01)) = $00)) Or (joydown($01, local0\Field3) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        If (local0\Field29 > $00) Then
                            powerupuse(local0)
                            hideentity(gamepowerup((local0\Field2 - $01))\Field17[$00])
                            If (menunumberplayers = $00) Then
                                alphasettext("powerupname0", "", $FFFFFFFF)
                            Else
                                alphasettext(("powerupname" + (Str local0\Field2)), "", $FFFFFFFF)
                            EndIf
                        EndIf
                    EndIf
                EndIf
            Else
                If (local0\Field32 <> Null) Then
                    If (entitycollided(local0\Field4, $03) <> 0) Then
                        local22 = ((Int rnd(2.0, 0.0)) + $03)
                    Else
                        local22 = $03
                    EndIf
                    local23 = $00
                    Repeat
                        local0\Field32 = (After local0\Field32)
                        If (local0\Field32 = Null) Then
                            local0\Field32 = (First trackpiece)
                        EndIf
                        local23 = (local23 + $01)
                    Until (local23 > local22)
                    positionentity(playerpivot, local0\Field32\Field0, local0\Field32\Field1, local0\Field32\Field2, $00)
                    rotateentity(playerpivot, 0.0, local0\Field32\Field6, 0.0, $00)
                    tformpoint(0.0, 0.0, 0.0, playerpivot, $00)
                    If (-2.0 > local0\Field32\Field7) Then
                        local24 = ((- local0\Field32\Field7) / 13.0)
                        tformpoint(((trackwidth * local24) * local9), 0.0, -6.0, playerpivot, $00)
                    ElseIf (2.0 < local0\Field32\Field7) Then
                        local24 = (local0\Field32\Field7 / 13.0)
                        tformpoint((((- trackwidth) * local24) * local9), 0.0, -6.0, playerpivot, $00)
                    EndIf
                    local13 = (tformedx() - local0\Field14)
                    local14 = (tformedy() - local0\Field15)
                    local15 = (tformedz() - local0\Field16)
                    If (entitycollided(local0\Field4, $01) <> 0) Then
                        local25 = entitypitch(local0\Field4, $01)
                        local26 = entityroll(local0\Field4, $01)
                        aligntovector(local0\Field4, local13, local14, local15, $03, 0.25)
                        rotateentity(local0\Field4, local25, entityyaw(local0\Field4, $01), local26, $01)
                        local25 = entitypitch(local0\Field4, $01)
                        local26 = entityroll(local0\Field4, $01)
                        aligntovector(local0\Field5, local13, local14, local15, $03, 1.0)
                        rotateentity(local0\Field5, local25, entityyaw(local0\Field5, $01), local26, $01)
                        tformvector(0.0, 0.0, 0.026, local0\Field5, $00)
                        local0\Field23 = (local0\Field23 + tformedx())
                        local0\Field24 = (local0\Field24 + tformedy())
                        local0\Field25 = (local0\Field25 + tformedz())
                    EndIf
                EndIf
                If (millisecs() > local0\Field37) Then
                    powerupuse(local0)
                EndIf
            EndIf
            If (local0\Field31 <> $00) Then
                positionentity(local0\Field31, entityx(local0\Field4, $01), 0.1, entityz(local0\Field4, $01), $00)
            EndIf
        EndIf
    Next
    If (gameevent = $04) Then
        If (millisecs() > updatepositiontimer) Then
            updatepositiontimer = (millisecs() + $1F4)
            playersort()
            local22 = $00
            For local0 = Each player
                local0\Field38 = local22
                If (local0\Field2 > $00) Then
                    lightupdate(entityx(local0\Field4, $01), entityy(local0\Field4, $01), entityz(local0\Field4, $01))
                    If (menunumberplayers = $00) Then
                        Select local0\Field38
                            Case $00
                                alphasettext("position", "1st", $FFFFFFFF)
                            Case $01
                                alphasettext("position", "2nd", $FFFFFFFF)
                            Case $02
                                alphasettext("position", "3rd", $FFFFFFFF)
                            Default
                                alphasettext("position", ((Str (local0\Field38 + $01)) + "th"), $FFFFFFFF)
                        End Select
                    Else
                        Select local0\Field38
                            Case $00
                                alphasettext(("position" + (Str local0\Field2)), "1st", $FFFFFFFF)
                            Case $01
                                alphasettext(("position" + (Str local0\Field2)), "2nd", $FFFFFFFF)
                            Case $02
                                alphasettext(("position" + (Str local0\Field2)), "3rd", $FFFFFFFF)
                            Default
                                alphasettext(("position" + (Str local0\Field2)), ((Str (local0\Field38 + $01)) + "th"), $FFFFFFFF)
                        End Select
                    EndIf
                EndIf
                local22 = (local22 + $01)
            Next
        EndIf
    EndIf
    Return $00
End Function
